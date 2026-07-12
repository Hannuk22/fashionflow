package com.hannuk.fashionflow.controller;

import com.hannuk.fashionflow.model.Collection;
import com.hannuk.fashionflow.service.CollectionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/collections")
@RequiredArgsConstructor
public class CollectionController {

    private final CollectionService collectionService;

    @GetMapping
    public ResponseEntity<List<Collection>> getAllCollections() {
        return ResponseEntity.ok(collectionService.getAllCollections());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Collection> getCollectionById(@PathVariable Long id) {
        return collectionService.getCollectionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/active")
    public ResponseEntity<List<Collection>> getActiveCollections() {
        return ResponseEntity.ok(collectionService.getActiveCollections());
    }

    @GetMapping("/season/{season}")
    public ResponseEntity<List<Collection>> getBySeason(@PathVariable String season) {
        return ResponseEntity.ok(collectionService.getCollectionsBySeason(season));
    }

    @PostMapping
    public ResponseEntity<Collection> createCollection(@Valid @RequestBody Collection collection) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(collectionService.createCollection(collection));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Collection> updateCollection(@PathVariable Long id,
                                                       @Valid @RequestBody Collection collection) {
        return collectionService.updateCollection(id, collection)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCollection(@PathVariable Long id) {
        if (collectionService.deleteCollection(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}