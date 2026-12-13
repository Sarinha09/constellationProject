package com.constellation.backend.controller;

import com.constellation.backend.dto.NebulaRequest;
import com.constellation.backend.dto.NebulaResponse;
import com.constellation.backend.dto.WorkResponse;
import com.constellation.backend.service.NebulaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityReturnValueHandler;

import java.util.List;



@RestController
@RequestMapping("/api/nebulas")
@RequiredArgsConstructor


public class NebulaController {
    private final NebulaService nebulaService;

    @PostMapping
    public ResponseEntity<NebulaResponse> create(@RequestBody @Valid NebulaRequest request) {
        NebulaResponse response = nebulaService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    //todas nebulosas
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<NebulaResponse>> findAllByUser(@PathVariable Long userId){
        return ResponseEntity.ok(nebulaService.findAllByUserId(userId));
    }

    //biblioteca visitante
    @GetMapping("/user/{userId}/public")
    public ResponseEntity<List<NebulaResponse>> findPublicByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(nebulaService.findPublicByUserId(userId));
    }

    //visitante apresentacao
    @GetMapping("/user/{userId}/profile")
    public ResponseEntity<List<NebulaResponse>> findProfileByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(nebulaService.findProfileByUserId(userId));
    }

    //listar obras de nebula
    @GetMapping("/{id}/works")
    public ResponseEntity<List<WorkResponse>> findWorksByNebula(
        @PathVariable Long id,
        @RequestParam(defaultValue = "false") boolean onlyPublic
    ){
    return ResponseEntity.ok(nebulaService.findWorksByNebulaId(id, onlyPublic));    }
    
    // Adicionar uma obra na nebulosa
    @PostMapping("/{nebulaId}/works/{workId}")
    public ResponseEntity<NebulaResponse> addWork(
            @PathVariable Long nebulaId,
            @PathVariable Long workId
    ) {
        return ResponseEntity.ok(nebulaService.addWork(nebulaId, workId));
    }

    // Remover uma obra da nebulosa
    @DeleteMapping("/{nebulaId}/works/{workId}")
    public ResponseEntity<NebulaResponse> removeWork(
            @PathVariable Long nebulaId,
            @PathVariable Long workId
    ) {
        return ResponseEntity.ok(nebulaService.removeWork(nebulaId, workId));
    }

    

    
}
