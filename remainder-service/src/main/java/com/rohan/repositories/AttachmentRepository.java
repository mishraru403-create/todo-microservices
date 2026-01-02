package com.rohan.repositories;


import com.rohan.entities.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author rohan
 */
@Repository
public interface AttachmentRepository  extends JpaRepository<Attachment, Long>  {
    
}

