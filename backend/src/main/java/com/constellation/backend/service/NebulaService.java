package com.constellation.backend.service;

import com.constellation.backend.dto.NebulaRequest;
import com.constellation.backend.dto.NebulaResponse;
import com.constellation.backend.dto.WorkResponse;
import com.constellation.backend.model.Nebula;
import com.constellation.backend.model.User;
import com.constellation.backend.model.Work;
import com.constellation.backend.repository.NebulaRepository;
import com.constellation.backend.repository.TypeWorkRepository;
import com.constellation.backend.repository.UserRepository;
import com.constellation.backend.repository.WorkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor

public class NebulaService {

    private final NebulaRepository nebulaRepository;
    private final UserRepository userRepository;
    private final WorkRepository workRepository;


    @Transactional
    public NebulaResponse create(NebulaRequest request) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));

        Nebula nebula = new Nebula();
        nebula.setUser(user);
        nebula.setName(request.name());
        nebula.setDescription(request.description());
        nebula.setColor(request.color());
        nebula.setCoverUrl(request.coverUrl());

        if(request.isPrivate() != null){
            nebula.setIsPrivate(request.isPrivate());
        }
        if (request.showOnProfile() != null){
            nebula.setShowOnProfile(request.showOnProfile());
        }

        if (request.workIds() != null && !request.workIds().isEmpty()){
            List<Work> works = workRepository.findAllById(request.workIds());
            for (Work work : works){
                if(!work.getUser().getId().equals(user.getId())){{
                    throw new IllegalArgumentException("Você só pode adicionar suas próprias obras.");
                }}
            }
        }

        Nebula saved = nebulaRepository.save(nebula);
        return NebulaResponse.from(saved);
    }

    //lista tudo privado ou publica
    @Transactional(readOnly = true)
    public List<NebulaResponse> findAllByUserId(Long userId){
        return nebulaRepository.findByUserId(userId)
        .stream()
        .map(NebulaResponse::from)
        .toList();

    }
    // para visitantes na biblioteca
    @Transactional(readOnly = true)
    public List<NebulaResponse> findPublicByUserId(Long userId){
        return nebulaRepository.findByUserIdAndIsPrivateFalse(userId)
            .stream()
            .map(NebulaResponse::from)
            .toList();
    }

    //visitante na apresentacao
    @Transactional(readOnly = true)
    public List<NebulaResponse> findProfileByUserId(Long userId){
        return nebulaRepository.findByUserIdAndIsPrivateFalseAndShowOnProfileTrue(userId)
            .stream()
            .map(NebulaResponse::from)
            .toList();
        
    }

    //nebulosa especifica e listar obras
    @Transactional(readOnly = true)
    public List<WorkResponse> findWorksByNebulaId(Long nebulaId, boolean onlyPublic){
        Nebula nebula = nebulaRepository.findById(nebulaId)
                .orElseThrow(() -> new IllegalArgumentException("Nebulosa não encontrada."));

        if (onlyPublic && Boolean.TRUE.equals(nebula.getIsPrivate())) {
            throw new IllegalArgumentException("Esta nebulosa é privada.");
        }

        return nebula.getWorks().stream()
        .filter(work -> !onlyPublic || !Boolean.TRUE.equals(work.getIsPrivate()))
        .map(WorkResponse::from)
        .toList();
    }


    @Transactional
    public NebulaResponse update(Long id, NebulaRequest request){
        Nebula nebula = nebulaRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Nebulosa não encontrada."));
        
        if (!nebula.getName().equals(request.name()) &&
                nebulaRepository.existsByNameAndUserId(request.name(), nebula.getUser().getId())) {
            throw new IllegalArgumentException("Você já possui uma nebulosa com esse nome.");
        }

        nebula.setName(request.name());
        nebula.setDescription(request.description());
        nebula.setColor(request.color());
        nebula.setCoverUrl(request.coverUrl());

        if (request.isPrivate() != null) {
            nebula.setIsPrivate(request.isPrivate());
        }
        if (request.showOnProfile() != null) {
            nebula.setShowOnProfile(request.showOnProfile());
        }

        Nebula updated = nebulaRepository.save(nebula);
        return NebulaResponse.from(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!nebulaRepository.existsById(id)) {
            throw new IllegalArgumentException("Nebulosa não encontrada.");
        }
        nebulaRepository.deleteById(id);
    }

    @Transactional
    public NebulaResponse addWork(Long nebulaId, Long workId) {
        Nebula nebula = nebulaRepository.findById(nebulaId)
                .orElseThrow(() -> new IllegalArgumentException("Nebulosa não encontrada."));

        Work work = workRepository.findById(workId)
                .orElseThrow(() -> new IllegalArgumentException("Obra não encontrada."));

        if (!work.getUser().getId().equals(nebula.getUser().getId())) {
            throw new IllegalArgumentException("Você só pode adicionar suas próprias obras.");
        }

        nebula.getWorks().add(work);
        Nebula saved = nebulaRepository.save(nebula);
        return NebulaResponse.from(saved);
    }

    @Transactional
    public NebulaResponse removeWork(Long nebulaId, Long workId) {
        Nebula nebula = nebulaRepository.findById(nebulaId)
                .orElseThrow(() -> new IllegalArgumentException("Nebulosa não encontrada."));

        Work work = workRepository.findById(workId)
                .orElseThrow(() -> new IllegalArgumentException("Obra não encontrada."));

        nebula.getWorks().remove(work);
        Nebula saved = nebulaRepository.save(nebula);
        return NebulaResponse.from(saved);
    }




    
}
