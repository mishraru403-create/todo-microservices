package com.rohan.listeners;

import com.rohan.events.TodoServiceMethodInvokedEvent;
import com.rohan.monitors.TodoServiceMethodInvokedStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * TodoService method invoked listener
 * 
 * @author rohan
 */
@Component
public class TodoServiceMethodListener {
    
    @Autowired
    private TodoServiceMethodInvokedStore methodMonitor;
    
    @EventListener
    public void onMethodCalled(TodoServiceMethodInvokedEvent event){
        methodMonitor.addNewEvent(event);
    }
    
}

