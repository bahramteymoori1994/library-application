package com.example.library.repositories;

import com.example.library.model.entities.AccessLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccessLevelRepository extends JpaRepository<AccessLevel, Long> {
    AccessLevel findAccessLevelByAccessLevelTitle(String accessLevelTitle);
}