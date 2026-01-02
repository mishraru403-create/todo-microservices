package com.rohan.eventsourcing.events;

import com.rohan.eventsourcing.entities.Email;
import com.rohan.infra.AbstractDomainEvent;

/**
 * Email sent event
 *
 * @author rohan
 */
public class EmailSentEvent extends AbstractDomainEvent implements EmailEvent {

    private final String type = "sent";
    
    private Email email;

    public EmailSentEvent(String uuid, Email email) {
        this.uuid = uuid;
        this.email = email;
    }

    @Override
    public Email getEmail() {
        return email;
    }

}

