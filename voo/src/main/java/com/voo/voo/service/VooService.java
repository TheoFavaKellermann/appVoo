package com.voo.voo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voo.voo.model.Voo;
import com.voo.voo.repository.VooRepository;

@Service
public class VooService {
    @Autowired
    private VooRepository vooRepository;
    
    public List<Voo> listarVoo() {
        return vooRepository.findAll();
    }
    public List<Voo> getVooByCompanhiaId(Long companhiaId) {
        return vooRepository.findByCompanhiaId(companhiaId);
    }
    public Voo salvarVoo(Voo voo) {
        return vooRepository.save(voo);
    }
    public Voo buscarVoo(Long id) {
        return vooRepository.findById(id).orElse(null);
    }
    public void deletarVoo(Long id) {
        vooRepository.deleteById(id);
    }
}
    