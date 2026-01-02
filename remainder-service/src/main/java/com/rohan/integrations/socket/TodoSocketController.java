package com.rohan.integrations.socket;

import com.rohan.pojos.SocketOutputMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

/**
 * A socket endpoint controller
 *
 * @author rohan
 */
@Controller
public class TodoSocketController {

    @MessageMapping("/socket-todos")
    @SendTo("/topic/todos")
    public SocketOutputMessage send(SocketOutputMessage message) throws Exception {
        return message;
    }
}

