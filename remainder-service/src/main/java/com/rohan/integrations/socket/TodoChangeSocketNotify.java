package com.rohan.integrations.socket;

import com.rohan.annotations.ChangeEvent;
import com.rohan.entities.ToDo;
import com.rohan.events.TodoChangedEvent;
import com.rohan.pojos.SocketOutputMessage;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

/**
 * Component responsible to notify socket clients.
 *
 * @author rohan
 */
@Component
public class TodoChangeSocketNotify {

    @Autowired
    private SimpMessagingTemplate template;

    public void notify(TodoChangedEvent e) {
        ToDo todo = e.getTodo();
        String time = new SimpleDateFormat("HH:mm").format(new Date());
        Class<? extends TodoChangedEvent> aClass = e.getClass();

        ChangeEvent annotation = aClass.getAnnotation(ChangeEvent.class);
        ChangeEvent.Type value = annotation.value();
        SocketOutputMessage socketOutputMessage = new SocketOutputMessage(todo, value.toString(), time);
        template.convertAndSend("/topic/todos", socketOutputMessage);
    }

}
