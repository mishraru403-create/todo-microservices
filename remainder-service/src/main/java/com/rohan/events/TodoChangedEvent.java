package com.rohan.events;

import com.rohan.entities.ToDo;
import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * Interface To Do changed event
 *
 * @author rohan
 */
public interface TodoChangedEvent {

    @JsonIgnore
    int getPriority();

    ToDo getTodo();

}

