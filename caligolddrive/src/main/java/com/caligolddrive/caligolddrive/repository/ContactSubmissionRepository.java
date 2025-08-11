
// Enhanced ContactSubmissionRepository.java
package com.caligolddrive.caligolddrive.repository;

import com.caligolddrive.caligolddrive.entity.ContactSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactSubmissionRepository extends JpaRepository<ContactSubmission, Long> {
    @Query("SELECT COUNT(c) FROM ContactSubmission c WHERE c.status = :status")
    long countByStatus(ContactSubmission.Status status);
}