package com.student.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface professorRepo extends JpaRepository<professorRepo, Integer> {
}
