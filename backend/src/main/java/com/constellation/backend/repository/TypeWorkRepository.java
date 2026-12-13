package com.constellation.backend.repository;

import java.lang.foreign.Linker.Option;
import com.constellation.backend.model.TypeWork;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TypeWorkRepository extends JpaRepository<TypeWork, Long>{
    boolean existsByName(String name);
    Optional<TypeWork> findByName(String name);

    
    
}
