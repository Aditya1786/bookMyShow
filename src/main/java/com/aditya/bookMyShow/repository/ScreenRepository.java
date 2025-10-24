package com.aditya.bookMyShow.repository;

import com.aditya.bookMyShow.model.screen.Screen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScreenRepository extends JpaRepository<Screen, String> {}
