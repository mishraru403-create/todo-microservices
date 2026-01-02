/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.rohan.eventsourcing.services;

import com.rohan.eventsourcing.aggregates.Aggregate;
import com.rohan.eventsourcing.eventstore.EventStream;
import com.rohan.infra.AppEvent;
import java.util.List;

/**
 *
 * @author rohan
 */
public interface EventSourcingService {
    
    Aggregate save(Aggregate aggregate) ;
    
    List<AppEvent> getRelatedEvents(String uuid);
    
    EventStream getAggregate(String uuid);
}

