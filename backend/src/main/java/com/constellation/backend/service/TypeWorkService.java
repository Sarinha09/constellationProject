package com.constellation.backend.service;

import com.constellation.backend.dto.TypeWorkRequest;
import com.constellation.backend.dto.TypeWorkResponse;
import com.constellation.backend.model.TypeWork;
import com.constellation.backend.repository.TypeWorkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TypeWorkService {

    private final TypeWorkRepository typeWorkRepository;

    public List<TypeWorkResponse> findAll() {
        return typeWorkRepository.findAll()
                .stream()
                .map(TypeWorkResponse::from)
                .toList();
    }

    public TypeWorkResponse create(TypeWorkRequest request) {
        if (typeWorkRepository.existsByName(request.name())) {
            throw new IllegalArgumentException("Esse tipo de obra já existe.");
        }

        TypeWork typeWork = new TypeWork();
        typeWork.setName(request.name());

        TypeWork saved = typeWorkRepository.save(typeWork);
        return TypeWorkResponse.from(saved);
    }

    public void delete(Long id) {
        if (!typeWorkRepository.existsById(id)) {
            throw new IllegalArgumentException("Tipo de obra não encontrado.");
        }
        typeWorkRepository.deleteById(id);
    }
}