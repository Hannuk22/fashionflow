package com.hannuk.fashionflow.repository;

import com.hannuk.fashionflow.model.Collection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CollectionRepository extends JpaRepository<Collection, Long> {

    List<Collection> findByActiveTrue();

    List<Collection> findBySeason(String season);

    boolean existsByName(String name);
}