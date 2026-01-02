package com.rohan.eventsourcing.aggregates;

import com.rohan.infra.AppEvent;
import java.util.List;

/**
 * The aggregate interface
 *
 * @author rohan
 */
public interface Aggregate {

    String getUuid();

    List<AppEvent> getUncommittedChanges();

    Aggregate markChangesAsCommitted();


}

