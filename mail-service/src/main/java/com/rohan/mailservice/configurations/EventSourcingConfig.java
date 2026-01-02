package com.rohan.mailservice.configurations;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Event sourcing module configuration
 *
 * @author rohan
 */
@ComponentScan({"com.rohan.eventsourcing"})
@Configuration
public class EventSourcingConfig {

}

