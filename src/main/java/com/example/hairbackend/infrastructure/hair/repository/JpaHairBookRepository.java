package com.example.hairbackend.infrastructure.hair.repository;

import com.example.hairbackend.domain.hair.entity.HairBook;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaHairBookRepository extends JpaRepository<HairBook,Long> {
}
