package com.hannuk.fashionflow.service;

import com.hannuk.fashionflow.model.Collection;
import com.hannuk.fashionflow.repository.CollectionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CollectionService {

    private final CollectionRepository collectionRepository;

    public List<Collection> getAllCollections() {
        return collectionRepository.findAll();
    }

    public Optional<Collection> getCollectionById(Long id) {
        return collectionRepository.findById(id);
    }

    public List<Collection> getActiveCollections() {
        return collectionRepository.findByActiveTrue();
    }

    public List<Collection> getCollectionsBySeason(String season) {
        return collectionRepository.findBySeason(season);
    }

    public Collection createCollection(Collection collection) {
        if (collectionRepository.existsByName(collection.getName())) {
            throw new RuntimeException("Collection with this name already exists");
        }
        return collectionRepository.save(collection);
    }

    public Optional<Collection> updateCollection(Long id, Collection updated) {
        return collectionRepository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setDescription(updated.getDescription());
            existing.setSeason(updated.getSeason());
            existing.setImageUrl(updated.getImageUrl());
            existing.setActive(updated.getActive());
            return collectionRepository.save(existing);
        });
    }

    public boolean deleteCollection(Long id) {
        if (collectionRepository.existsById(id)) {
            collectionRepository.deleteById(id);
            return true;
        }
        return false;
    }
}