package com.example.library.repositories.view;

import com.example.library.model.readers.RoleView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleViewRepository extends JpaRepository<RoleView, Long>, JpaSpecificationExecutor<RoleView> {
}
