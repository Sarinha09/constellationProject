package com.constellation.backend.repository;

import com.constellation.backend.model.PersonalStatus;
import com.constellation.backend.model.Work;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;




public interface WorkRepository extends JpaRepository<Work, Long>{
    List<Work> findByUserId(Long userId);
    List<Work> findByUserIdAndStatus(Long userId, PersonalStatus status);
    List<Work> findByUserIdAndTitleContainingIgnoreCase(Long userId, String title);
    

    
}
