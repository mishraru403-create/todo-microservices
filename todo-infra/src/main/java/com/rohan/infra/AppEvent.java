package com.rohan.infra;

import java.time.Instant;

/**
 *
 * The application event
 *
 * @author rohan
 */
public interface AppEvent {

    String uuid();

    Instant when();

}

