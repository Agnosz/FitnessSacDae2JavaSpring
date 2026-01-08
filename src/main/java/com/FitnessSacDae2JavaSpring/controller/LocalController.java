package com.FitnessSacDae2JavaSpring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.FitnessSacDae2JavaSpring.entity.Local;
import com.FitnessSacDae2JavaSpring.repository.LocalRepository;

@Controller
@RequestMapping("/local")
public class LocalController {
	
	@Autowired
	LocalRepository localRepository;
	
	@RequestMapping("/buscar")
	public String buscar(@RequestParam("nombre")String nombre, Model model) {
		List<Local> listaLocales = localRepository.findByNombreContains(nombre);
		model.addAttribute("listaLocales",listaLocales);
		return "gestionLocal";
	}
	
	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		Local local = new Local();
		model.addAttribute("local", local);
		return "nuevoLocal";
	}
	
	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("local")Local local) {
		localRepository.save(local);
		 return "redirect:/local/listar";
	}
	
	@PostMapping("/actualizar")
	public String actualizar(@ModelAttribute("local")Local local) {
		localRepository.save(local);
		 return "redirect:/local/listar";
	}
	
	
	@GetMapping("/eliminar/{idLocal}")
	public String eliminar(@PathVariable("idLocal")int idLocal){
		localRepository.deleteById(idLocal);
		 return "redirect:/local/listar";
	}
	
	@GetMapping("/editar/{idLocal}")
	public String editar(@PathVariable("idLocal")int idLocal, Model model) {
		Local local = localRepository.findById(idLocal);
		model.addAttribute("local", local);
		return "editarLocal";
	}
	
	@GetMapping("/listar")
	public String listar(Model model) {
	    List<Local> listaLocales = localRepository.findAll();
	    model.addAttribute("listaLocales", listaLocales);
	    return "gestionLocal";
	}

}
