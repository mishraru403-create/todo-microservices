package com.rohan.monitors;

import com.rohan.entities.ToDo;
import com.rohan.events.TodoCreatedEvent;
import com.rohan.events.TodoUpdatedEvent;
import com.rohan.helpers.AutowireHelper;
import com.rohan.infra.EventPublisher;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PostUpdate;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * ToDo's entity listener
 *
 * @author rohan
 */
public class ToDoEntityListener {

    @Autowired
    private EventPublisher publisher;

    @PostPersist
    public void onPersist(ToDo todo) {
        //ToDoPersistenceMonitor is not a spring managed been, so we need to inject 
        //  publisher using this simple helper
        AutowireHelper.autowire(this, this.publisher);
        this.publisher.publish(new TodoCreatedEvent(todo));
    }

    @PostUpdate
    public void onUpdate(ToDo todo) {
        AutowireHelper.autowire(this, this.publisher);
        this.publisher.publish(new TodoUpdatedEvent(todo));
    }

}

