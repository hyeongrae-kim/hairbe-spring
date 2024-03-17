package com.example.hairbackend.infrastructure.hair.repository;

import com.example.hairbackend.domain.hair.entity.HairBook;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaHairBookRepository extends JpaRepository<HairBook,Long> {
    @Override
    @Cacheable("hairBook")
    List<HairBook> findAll();
}
