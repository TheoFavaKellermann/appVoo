package com.voo.voo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voo.voo.model.Companhia;
import com.voo.voo.model.Voo;

public interface CompanhiaRepository extends JpaRepository<Voo, Long> {

    Companhia save(Companhia companhia);
}
