
// Enhanced FAQRepository.java
package com.caligolddrive.caligolddrive.repository;

import com.caligolddrive.caligolddrive.entity.FAQ;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FAQRepository extends JpaRepository<FAQ, Long> {
    List<FAQ> findByIsActiveTrueOrderByDisplayOrderAsc();
    List<FAQ> findByCategoryAndIsActiveTrueOrderByDisplayOrderAsc(String category);
}