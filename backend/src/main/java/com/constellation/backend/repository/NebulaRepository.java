package com.constellation.backend.repository;

import com.constellation.backend.model.Nebula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NebulaRepository extends JpaRepository<Nebula, Long> {

    boolean existsByNameAndUserId(String name, Long userId);

    Optional<Nebula> findByNameAndUserId(String name, Long userId);

    // Para o dono do perfil
    List<Nebula> findByUserId(Long userId);

    // Para visitantes na Aba Biblioteca somente as publicas
    List<Nebula> findByUserIdAndIsPrivateFalse(Long userId);

    // Para visitantes na Aba Apresentação (públicas + marcadas para aparecer no perfil)
    List<Nebula> findByUserIdAndIsPrivateFalseAndShowOnProfileTrue(Long userId);
}