package com.constellation.backend.service;

import com.constellation.backend.dto.WorkRequest;
import com.constellation.backend.dto.WorkResponse;
import com.constellation.backend.model.PersonalStatus;
import com.constellation.backend.model.TypeWork;
import com.constellation.backend.model.User;
import com.constellation.backend.model.Work;
import com.constellation.backend.repository.TypeWorkRepository;
import com.constellation.backend.repository.UserRepository;
import com.constellation.backend.repository.WorkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkService {

    private final WorkRepository workRepository;
    private final UserRepository userRepository;
    private final TypeWorkRepository typeWorkRepository;

    public WorkResponse create(WorkRequest request) {
        //Busca o User e o TypeWork no banco pelos IDs
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));

        TypeWork typeWork = typeWorkRepository.findById(request.typeWorkId())
                .orElseThrow(() -> new IllegalArgumentException("Tipo de obra não encontrado."));

        //entidade Work
        Work work = new Work();
        work.setUser(user);
        work.setTypeWork(typeWork);
        work.setTitle(request.title());
        work.setDescription(request.description());
        work.setCoverUrl(request.coverUrl());
        work.setNote(request.note());
        work.setTotalProgress(request.totalProgress());
        work.setWorkStatus(request.workStatus());
        work.setRating(request.rating());
        work.setStartedAt(request.startedAt());
        work.setFinishedAt(request.finishedAt());

        if (request.currentProgress() != null) work.setCurrentProgress(request.currentProgress());
        if (request.status() != null) work.setStatus(request.status());
        if (request.favorite() != null) work.setFavorite(request.favorite());
        if (request.isPrivate() != null) work.setIsPrivate(request.isPrivate());

        Work workSaved = workRepository.save(work);
        return WorkResponse.from(workSaved);
    }

    public List<WorkResponse> findAll() {
        return workRepository.findAll()
                .stream()
                .map(WorkResponse::from)
                .toList();
    }

    public List<WorkResponse> findByUserIdAndStatus(Long userId, PersonalStatus status) {
        return workRepository.findByUserIdAndStatus(userId, status)
                .stream()
                .map(WorkResponse::from)
                .toList();
    }

    public WorkResponse update(Long id, WorkRequest request) {
        Work work = workRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Obra não encontrada."));
        TypeWork typeWork = typeWorkRepository.findById(request.typeWorkId())
                .orElseThrow(() -> new IllegalArgumentException("Tipo de obra não encontrado."));

        work.setTypeWork(typeWork);
        work.setTitle(request.title());
        work.setDescription(request.description());
        work.setCoverUrl(request.coverUrl());
        work.setNote(request.note());
        work.setTotalProgress(request.totalProgress());
        work.setWorkStatus(request.workStatus());
        work.setRating(request.rating());
        work.setStartedAt(request.startedAt());
        work.setFinishedAt(request.finishedAt());

        if (request.currentProgress() != null) work.setCurrentProgress(request.currentProgress());
        if (request.status() != null) work.setStatus(request.status());
        if (request.favorite() != null) work.setFavorite(request.favorite());
        if (request.isPrivate() != null) work.setIsPrivate(request.isPrivate());

        Work updatedWork = workRepository.save(work);
        return WorkResponse.from(updatedWork);
    }

    public void delete(Long id) {
        if (!workRepository.existsById(id)) {
            throw new IllegalArgumentException("Obra não encontrada.");
        }
        workRepository.deleteById(id);
    }

    public List<WorkResponse> findByUserId(Long userId) {
        return workRepository.findByUserId(userId)
                .stream()
                .map(WorkResponse::from)
                .toList();
    }
}