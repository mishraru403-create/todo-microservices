package com.rohan.mailservice.repository;

import com.rohan.eventsourcing.entities.Email;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rohan
 */
@Repository
public interface EmailRepository extends JpaRepository<Email, Long>{
    
}

