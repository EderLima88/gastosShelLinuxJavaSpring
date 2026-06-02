package com.controlefinanceiro.controle;

import com.controlefinanceiro.modelo.Gasto;
import com.controlefinanceiro.repositorio.GastoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class GastoController {

    @Autowired
    private GastoRepository repository;

    @GetMapping
    public String paginaInicial(Model model) {
        model.addAttribute("gastos", repository.findAll());
        model.addAttribute("novoGasto", new Gasto()); 
        return "index"; 
    }

    @PostMapping("/salvar")
    public String salvarGasto(@ModelAttribute("novoGasto") Gasto gasto) {
        repository.save(gasto);
        return "redirect:/"; 
    }
    
    @GetMapping("/excluir/{id}")
    public String excluirGasto(@PathVariable("id") Long id) {
        repository.deleteById(id); // Deleta do banco H2 usando o ID recebido
        return "redirect:/"; // Recarrega a página atualizada
    }
    
    
}
