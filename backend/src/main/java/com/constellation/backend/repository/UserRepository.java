package com.constellation.backend.repository;

import com.constellation.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// JpaRepository<TipoDaEntity, TipoDoId>
public interface UserRepository extends JpaRepository<User, Long>{

    //cria o sql pelo metodo
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);

    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
    
}
