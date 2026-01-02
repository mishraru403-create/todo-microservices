package com.rohan.infra;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

/**
 *
 * The project event publisher handler We are using distributed event with Kafka
 * and local event with Spring event publisher
 *
 * @author rohan
 */
@Component
public class EventPublisher {
    
    private final StreamBridge streamBridge;

    private final ApplicationEventPublisher publisher;

    /**
     *
     * @param streamBridge
     * @param publisher
     */
    @Autowired
    public EventPublisher(StreamBridge streamBridge, ApplicationEventPublisher publisher) {
        this.streamBridge = streamBridge;
        this.publisher = publisher;
    }

    public void publish(AppEvent event) {
        publisher.publishEvent(event);
    }

    public void stream(AppEvent event) {
        Message<AppEvent> msg = MessageBuilder.withPayload(event)
                .setHeader("type", event.getClass().getSimpleName())
                .build();
        streamBridge.send("todo-event-output", msg);
        System.out.println("published");
    }

}

