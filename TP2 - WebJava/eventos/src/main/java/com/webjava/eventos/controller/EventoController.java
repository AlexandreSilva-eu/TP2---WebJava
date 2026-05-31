package com.webjava.eventos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.webjava.eventos.entity.Categoria;
import com.webjava.eventos.entity.Evento;
import com.webjava.eventos.repository.CategoriaRepository;
import com.webjava.eventos.repository.EventoRepository;

import java.util.List;

@Controller 
@RequestMapping("/eventos") 
public class EventoController {
	
	@Autowired
    private EventoRepository repository;
	
	@Autowired
	private CategoriaRepository categoriaRepository;
	
	@GetMapping
    public String listarEventos(Model model) {
        List<Evento> eventos = repository.findAll();
       
        model.addAttribute("eventos", eventos);
        
        return "lista-eventos"; //Página HTML!
    }
	
	@GetMapping("/novo")
    public String formularioCadastrarEvento(Model model) {
        model.addAttribute("evento", new Evento());
        
        List<Categoria> listaDeCategorias = categoriaRepository.findAll();
        model.addAttribute("categorias", listaDeCategorias);
        
        return "cadastrar-evento";
    }
	
	@PostMapping("/salvar")
    public String salvarEvento(Evento evento) {
        repository.save(evento);
        
        return "redirect:/eventos"; 
    }
}
