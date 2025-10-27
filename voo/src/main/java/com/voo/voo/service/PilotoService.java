package com.voo.voo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voo.voo.model.Piloto;
import com.voo.voo.model.Voo;
import com.voo.voo.repository.PilotoRepository;

@Service
public class PilotoService {
    @Autowired
    private PilotoRepository pilotoRepository;

    public List<Voo> listarPiloto() {
        return pilotoRepository.findAll();
    }
    public Piloto salvarPiloto(Piloto piloto) {
        return pilotoRepository.save(piloto);
    }
    public Voo buscarPiloto(Long id) {
        return pilotoRepository.findById(id).orElse(null);
    }
    public void deletarPiloto(Long id) {
        pilotoRepository.deleteById(id);
    }
}
