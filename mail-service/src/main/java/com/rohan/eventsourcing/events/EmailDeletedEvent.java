package com.rohan.eventsourcing.events;

import com.rohan.eventsourcing.commands.EmailDeleteCommand;
import com.rohan.eventsourcing.entities.Email;
import com.rohan.infra.AbstractDomainEvent;
import com.rohan.infra.AppEvent;
import java.time.Instant;

/**
 * Email deleted event
 *
 * @author rohan
 */
public class EmailDeletedEvent extends AbstractDomainEvent implements EmailEvent {

    private final String uuid;
    private final String type = "Deleted";
    private final Instant when = Instant.now();
    
    private Email email;

    /**
     *
     * @param uuid
     * @param email
     */
    public EmailDeletedEvent(String uuid, Email email) {
        this.uuid = uuid;
        this.email = email;
    }

    @Override
    public String uuid() {
        return uuid;
    }

    public String type() {
        return type;
    }

    @Override
    public Instant when() {
        return when;
    }

    public Email getEmail() {
        return email;
    }

}

