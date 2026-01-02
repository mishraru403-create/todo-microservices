package com.rohan.eventsourcing.aggregates;

/**
 * Email state
 *
 * @author rohan
 */
public enum EmailState implements ObjectState {
    CREATED,
    SENT,
    DELIVERED,
    READ,
    FAILED,
    REPLIED,
    DELETED
}

