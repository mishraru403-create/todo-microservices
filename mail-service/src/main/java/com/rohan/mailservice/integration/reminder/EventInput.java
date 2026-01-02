package com.rohan.mailservice.integration.reminder;

import com.rohan.eventsourcing.commands.EmailCommandHandler;
import com.rohan.eventsourcing.commands.EmailCreateCommand;
import com.rohan.eventsourcing.aggregates.EmailState;
import com.rohan.eventsourcing.entities.Email;
import java.time.Instant;
import java.util.UUID;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;

/**
 *
 * The Stream Kafka event input
 *
 * @author rohan
 */
@Configuration
public class EventInput {

    Logger LOG = LoggerFactory.getLogger(EventInput.class);

    private final EmailCommandHandler commanderHandler;

    public EventInput(EmailCommandHandler commander) {
        this.commanderHandler = commander;
    }

    @Bean
    public Consumer<Message<TodoCreatedEvent>> todoCreated() {
        return eventMsg -> {
            // Basic condition check loosely replacing the header condition
            // In functional stream, we typically route by topic.
            // Assuming this topic only receives TodoCreatedEvent or compatible.
            TodoCreatedEvent event = eventMsg.getPayload();

            try {
                LOG.info("Todo created");
                LOG.info("when = " + event.when());
                LOG.info("todo = " + event.getTodo().toString());

                String uuid = UUID.randomUUID().toString();
                Email email = new Email("Alexsandro", "test" + Instant.now().getEpochSecond() + "@gmail.com",
                        EmailState.CREATED);
                EmailCreateCommand command = new EmailCreateCommand(uuid, email);
                commanderHandler.create(command);
            } catch (Exception e) {
                LOG.error("Error processing event", e);
            }
        };
    }

}
