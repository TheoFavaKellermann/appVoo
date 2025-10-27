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

import com.voo.voo.model.Companhia;
import com.voo.voo.model.Voo;
import com.voo.voo.service.CompanhiaService;
import com.voo.voo.service.VooService;

@Controller
@RequestMapping("/companhia")
public class CompanhiaController {
   
    @Autowired
    private CompanhiaService companhiaService;
    @Autowired
    private VooService vooService;

    @GetMapping  
    public String listarCompanhias(Model model) {
        List<Voo> companhias = companhiaService.listarCompanhia(); // Listar todas as Companhias
        for (Voo companhia : companhias) {
            // Carregar os voos para cada companhia
            List<Voo> voos = companhiaService.getVooByCompanhiaId(companhia.getId());
            companhia.setVoo(voos); // Associar a lista de voos à companhia
        }
        model.addAttribute("companhias", companhias); // Passar as companhias e seus voos para o template
        return "lista_companhias"; // Retorna para o template de listar-companhias
    }
    @GetMapping("/nova")
    public String novaCompanhia(Model model){
        model.addAttribute("companhia", new Companhia());
        return "form_companhia";
    }

    @PostMapping
    public String salvarCompanhia(@ModelAttribute Companhia companhia){
        companhiaService.salvarCompanhia(companhia);
        return "redirect:/companhias";
    }
     @GetMapping("/{id}/editar")
    public String editarCompanhia(@PathVariable Long id, Model model) {
        Companhia companhia = companhiaService.buscarCompanhia(id);
        model.addAttribute("companhia", companhia);
        return "form_companhia";
    }
    @GetMapping("/{id}/deletar")
    public String deletarCompanhia(@PathVariable Long id) {
        companhiaService.deletarCompanhia(id);
        return "redirect:/companhias";
    } 
}
