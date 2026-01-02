package com.rohan.listeners;

import com.rohan.events.TodoChangedEvent;
import com.rohan.integrations.socket.TodoChangeSocketNotify;
import com.rohan.monitors.TodoStoreEventChanges;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * ToDo Changed listener.
 *
 * @author rohan
 */
@Component
public class TodoChangedListener {

    @Autowired
    TodoStoreEventChanges changesMonitor;

    @Autowired
    TodoChangeSocketNotify socketNotify;

    @EventListener
    public void onTodoChange(TodoChangedEvent event) {
        changesMonitor.addNewEvent(event);
        socketNotify.notify(event);
    }

}
