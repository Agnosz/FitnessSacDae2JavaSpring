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

import com.FitnessSacDae2JavaSpring.entity.Plan;
import com.FitnessSacDae2JavaSpring.repository.PlanRepository;


@Controller
@RequestMapping("/plan")
public class PlanController {
	
	@Autowired
	PlanRepository planRepository;
	
	
	@RequestMapping("/buscar")
	public String buscar(@RequestParam("nombre")String nombre, Model model) {
		List<Plan> listaPlanes = planRepository.findByNombreContains(nombre);
		model.addAttribute("listaPlanes",listaPlanes);
		return "gestionPlan";
	}
	
	@GetMapping("/nuevo")
	public String nuevo(Model model) {
		Plan plan = new Plan();
		model.addAttribute("plan", plan);
		return "nuevoPlan";
	}
	
	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("plan")Plan plan) {
		planRepository.save(plan);
		 return "redirect:/plan/listar";
	}
	
	@PostMapping("/actualizar")
	public String actualizar(@ModelAttribute("plan")Plan plan) {
		planRepository.save(plan);
		 return "redirect:/plan/listar";
	}
	
	
	@GetMapping("/eliminar/{idPlan}")
	public String eliminar(@PathVariable("idPlan")int idPlan){
		planRepository.deleteById(idPlan);
		 return "redirect:/plan/listar";
	}
	
	@GetMapping("/editar/{idPlan}")
	public String editar(@PathVariable("idPlan")int idPlan, Model model) {
		Plan plan = planRepository.findById(idPlan);
		model.addAttribute("plan", plan);
		return "editarPlan";
	}
	
	@GetMapping("/listar")
	public String listar(Model model) {
	    List<Plan> listaPlanes = planRepository.findAll();
	    model.addAttribute("listaPlanes", listaPlanes);
	    return "gestionPlan";
	}
	
	

}
