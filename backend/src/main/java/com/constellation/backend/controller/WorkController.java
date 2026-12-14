package com.constellation.backend.controller;

import com.constellation.backend.dto.WorkRequest;
import com.constellation.backend.dto.WorkResponse;
import com.constellation.backend.model.PersonalStatus;
import com.constellation.backend.service.WorkService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/works")
@RequiredArgsConstructor
public class WorkController {

    private final WorkService workService;

    @PostMapping
    public ResponseEntity<WorkResponse> create(@Valid @RequestBody WorkRequest request) {
        WorkResponse created = workService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<WorkResponse>> findAll() {
        return ResponseEntity.ok(workService.findAll());
    }

    // GET /api/works/user/1?status=IN_PROGRESS
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WorkResponse>> findByUser(
            @PathVariable Long userId,
            @RequestParam(required = false) PersonalStatus status) {
        if (status != null) {
            return ResponseEntity.ok(workService.findByUserIdAndStatus(userId, status));
        }
        return ResponseEntity.ok(workService.findByUserId(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody WorkRequest request) {
        return ResponseEntity.ok(workService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        workService.delete(id);
        return ResponseEntity.noContent().build();
    }
}