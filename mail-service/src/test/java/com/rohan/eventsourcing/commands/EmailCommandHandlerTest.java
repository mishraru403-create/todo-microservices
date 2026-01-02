package com.rohan.eventsourcing.commands;

import com.rohan.eventsourcing.aggregates.Aggregate;
import com.rohan.eventsourcing.aggregates.EmailAggregate;
import com.rohan.eventsourcing.aggregates.EmailState;
import com.rohan.eventsourcing.entities.Email;
import com.rohan.eventsourcing.eventstore.EventStream;
import com.rohan.eventsourcing.services.EventSourcingService;
import com.rohan.infra.EventPublisher;
import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.mockito.Mockito.verify;

public class EmailCommandHandlerTest {

    private EventSourcingService eventSourcingService;

    private EventPublisher eventPublisher;

    private EmailCommandHandler commandHandler;

    @BeforeEach
    public void setUp() {
        eventSourcingService = Mockito.mock(EventSourcingService.class);
        eventPublisher = Mockito.mock(EventPublisher.class);
        commandHandler = new EmailCommandHandler(eventSourcingService, eventPublisher);
    }

    @Test
    public void create() throws Exception {
        String uuid = UUID.randomUUID().toString();
        EmailCreateCommand command = new EmailCreateCommand(
                uuid,
                new Email("Alexsandro", "rohan22@gmail.com", EmailState.CREATED));
        commandHandler.create(command);
        verify(eventPublisher, Mockito.times(1)).publish(Mockito.any());
        verify(eventPublisher, Mockito.times(1)).stream(Mockito.any());
    }

    @Test
    public void send() throws Exception {
        String uuid = UUID.randomUUID().toString();
        EmailSendCommand command = new EmailSendCommand(uuid, Instant.now());
        commandHandler.send(command);
        verify(eventSourcingService, Mockito.times(1)).save(Mockito.any(Aggregate.class));
        verify(eventPublisher, Mockito.times(1)).stream(Mockito.any());
    }

    @Test
    public void getByUUID() {
        String uuid = "123";
        Mockito.when(eventSourcingService.getAggregate(Mockito.anyString()))
                .thenReturn(new EventStream());
        EmailAggregate byUUID = commandHandler.getByUUID(uuid);
        Assertions.assertTrue(byUUID.getState().getEmail() == null);
    }
}
