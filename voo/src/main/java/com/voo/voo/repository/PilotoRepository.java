package com.voo.voo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voo.voo.model.Piloto;
import com.voo.voo.model.Voo;

public interface PilotoRepository extends JpaRepository<Voo, Long> {

    Piloto save(Piloto piloto);
}
