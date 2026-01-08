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

import com.FitnessSacDae2JavaSpring.entity.Trainer;
import com.FitnessSacDae2JavaSpring.repository.TrainerRepository;



@Controller
@RequestMapping("/trainer")
public class TrainerController {
	
	@Autowired
	TrainerRepository trainerRepository;
	
	@RequestMapping("/buscar")
	public String buscar(@RequestParam("nombre")String nombre, Model model) {
		List<Trainer> listaTrainers = trainerRepository.findByNombreContains(nombre);
		model.addAttribute("listaTrainers",listaTrainers);
		return "gestionTrainer";
	}
	
	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		Trainer trainer = new Trainer();
		model.addAttribute("trainer", trainer);
		return "nuevoTrainer";
	}
	
	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("trainer")Trainer trainer) {
		trainerRepository.save(trainer);
		 return "redirect:/trainer/listar";
	}
	
	@PostMapping("/actualizar")
	public String actualizar(@ModelAttribute("trainer")Trainer trainer) {
		trainerRepository.save(trainer);
		 return "redirect:/trainer/listar";
	}
	
	
	@GetMapping("/eliminar/{idTrainer}")
	public String eliminar(@PathVariable("idTrainer")int idTrainer){
		trainerRepository.deleteById(idTrainer);
		 return "redirect:/trainer/listar";
	}
	
	@GetMapping("/editar/{idTrainer}")
	public String editar(@PathVariable("idTrainer")int idTrainer, Model model) {
		Trainer trainer = trainerRepository.findById(idTrainer);
		model.addAttribute("trainer", trainer);
		return "editarTrainer";
	}
	
	@GetMapping("/listar")
	public String listar(Model model) {
	    List<Trainer> listaTrainers = trainerRepository.findAll();
	    model.addAttribute("listaTrainers", listaTrainers);
	    return "gestionTrainer";
	}
	
}
