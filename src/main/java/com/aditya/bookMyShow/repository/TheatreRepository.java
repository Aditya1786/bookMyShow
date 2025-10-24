package com.aditya.bookMyShow.repository;

import com.aditya.bookMyShow.model.theatre.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TheatreRepository extends JpaRepository<Theatre, String> {}
