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

import com.voo.voo.model.Voo;
import com.voo.voo.service.CompanhiaService;
import com.voo.voo.service.PilotoService;
import com.voo.voo.service.VooService;

@Controller
@RequestMapping("/voos")
public class VooController {

    @Autowired
    private VooService vooService;

    @Autowired
    private CompanhiaService companhiaService;

    @Autowired
    private PilotoService pilotoService;

    @GetMapping 
    public String listarVoo(Model model) {
        List<Voo> voo = vooService.listarVoo();
        model.addAttribute("voo", voo);
        return "lista_voos";
    }

    @GetMapping("/novo")
    public String novaVoo(Model model) {
        model.addAttribute("voo", new Voo());
        model.addAttribute("companhia", companhiaService.listarCompanhia());
        model.addAttribute("piloto", pilotoService.listarPiloto());
        return "form_voo";
    }

    @PostMapping 
    public String salvarVoo(@ModelAttribute Voo voo) {
        vooService.salvarVoo(voo);
        return "redirect:/voos";
    }

    @GetMapping("/{id}/editar")
    public String editarVoo(@PathVariable Long id, Model model) {
        Voo voo = vooService.buscarVoo(id);
        model.addAttribute("voo", voo);
        model.addAttribute("companhia", companhiaService.listarCompanhia());
        model.addAttribute("piloto", pilotoService.listarPiloto());
        return "form_voo";
    }

    @GetMapping("/{id}/deletar")
    public String deletarConsulta(@PathVariable Long id){
        vooService.deletarVoo(id);
        return "redirect:/voos";
    }
}