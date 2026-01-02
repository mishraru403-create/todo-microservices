/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.rohan.eventsourcing.events;

import com.rohan.eventsourcing.entities.Email;
import com.rohan.infra.AppEvent;

/**
 *
 * @author rohan
 */
public interface EmailEvent extends AppEvent{
    
    Email getEmail();
    
}

