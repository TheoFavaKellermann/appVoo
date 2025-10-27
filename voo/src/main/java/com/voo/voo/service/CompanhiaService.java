package com.voo.voo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voo.voo.model.Companhia;
import com.voo.voo.model.Voo;
import com.voo.voo.repository.CompanhiaRepository;

@Service
public class CompanhiaService {
    @Autowired
    private CompanhiaRepository companhiaRepository;

    public List<Voo> listarCompanhia(){
        return companhiaRepository.findAll();
    }
    public Companhia salvarCompanhia(Companhia companhia) {
        return companhiaRepository.save(companhia);
    }
    public Voo buscarcompanhia(Long id) {
        return companhiaRepository.findById(id).orElse(null);
    }
    public void deletarCompanhia(Long id) {
        companhiaRepository.deleteById(id);
    }
    public List<Voo> getVooByCompanhiaId(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getVooByCompanhiaId'");
    }
    public Companhia buscarCompanhia(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarCompanhia'");
    }
}
