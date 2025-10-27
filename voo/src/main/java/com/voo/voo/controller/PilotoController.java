package com.voo.voo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.voo.voo.model.Piloto;
import com.voo.voo.model.Voo;
import com.voo.voo.service.PilotoService;

@Controller
@RequestMapping("/pilotos")
public class PilotoController {

    @Autowired
    private PilotoService pilotoService;

    @GetMapping
    public String listarPiloto(Model model) {
        List<Voo> piloto = pilotoService.listarPiloto();
        model.addAttribute("piloto", piloto);
        return "lista_pilotos";
    }

    @GetMapping("/novo")
    public String novoPiloto(Model model) {
        model.addAttribute("piloto", new Piloto());
        return "form_piloto";
    }

    @PostMapping
    public String salvarPiloto(@ModelAttribute Piloto piloto) {
    pilotoService.salvarPiloto(piloto);
    return "redirect:/pilotos";
    }

    @GetMapping("/{id}/editar")
    public String editarPiloto(@PathVariable Long id, Model model) {
        Voo piloto = pilotoService.buscarPiloto(id);
        model.addAttribute("piloto", piloto);
        return "form_piloto";
    }

    @GetMapping("/{id}/deletar")
    public String deletarPiloto(@PathVariable Long id) {
        pilotoService.deletarPiloto(id);
        return "redirect:/pilotos";
    }
}