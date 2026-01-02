package com.rohan.eventsourcing.commands;

/**
 * Email delete command
 *
 * @author rohan
 */
public class EmailDeleteCommand {

    private String uuid;

    public EmailDeleteCommand(String id) {
        this.uuid = id;
    }

    public String getUuid() {
        return uuid;
    }

}

