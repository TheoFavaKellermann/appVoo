package com.voo.voo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voo.voo.model.Voo;

public interface VooRepository extends JpaRepository<Voo, Long>{
    List<Voo> findByCompanhiaId(Long companhiaId);
    List<Voo> findByPilotoId(Long pilotoID);
}