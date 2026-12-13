package com.constellation.backend.controller;

import com.constellation.backend.dto.TypeWorkRequest;
import com.constellation.backend.dto.TypeWorkResponse;
import com.constellation.backend.service.TypeWorkService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/type-works")
@RequiredArgsConstructor
public class TypeWorkController {

    private final TypeWorkService typeWorkService;

    @GetMapping
    public ResponseEntity<List<TypeWorkResponse>> findAll() {
        return ResponseEntity.ok(typeWorkService.findAll());
    }

    @PostMapping
    public ResponseEntity<TypeWorkResponse> create(@Valid @RequestBody TypeWorkRequest request) {
        TypeWorkResponse created = typeWorkService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        typeWorkService.delete(id);
        return ResponseEntity.noContent().build();
    }
}