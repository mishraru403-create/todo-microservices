package com.rohan.controllers;

import com.rohan.events.TodoChangedEvent;
import com.rohan.monitors.TodoStoreEventChanges;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller to get the To do changes
 *
 * @author rohan
 */
@RequestMapping("/todo-changes")
@RestController
public class TodoChangesController {

    @Autowired
    TodoStoreEventChanges monitor;

    @GetMapping
    public List<TodoChangedEvent> expose() {
        return this.monitor.getRecentEvents();
    }

}

