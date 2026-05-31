package com.webjava.eventos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.webjava.eventos.entity.Categoria;
import com.webjava.eventos.respository.CategoriaRepository;

import java.util.List;

@Controller 
@RequestMapping("/categorias") 
public class CategoriaController {
	
	@Autowired
    private CategoriaRepository repository;
	
	@GetMapping
    public String listarCategorias(Model model) {
        List<Categoria> categorias = repository.findAll();
       
        model.addAttribute("categorias", categorias);
        
        return "lista-categorias"; //Página HTML!
    }
	
	@GetMapping("/novo")
    public String formularioCadastrarCategoria(Model model) {
        model.addAttribute("categoria", new Categoria());
        
        return "cadastrar-categoria";
    }
	
	@PostMapping("/salvar")
    public String salvarCategoria(Categoria categoria) {
        repository.save(categoria);
        
        return "redirect:/eventos"; 
    }
}
