package com.grownited.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.grownited.entity.ProjectEntity;

@Repository //stereotype annotation
public interface ProjectRepository extends JpaRepository<ProjectEntity, Integer>{

}
