package com.FitnessSacDae2JavaSpring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.FitnessSacDae2JavaSpring.entity.Cliente;
import com.FitnessSacDae2JavaSpring.entity.Local;
import com.FitnessSacDae2JavaSpring.entity.Plan;
import com.FitnessSacDae2JavaSpring.entity.Trainer;
import com.FitnessSacDae2JavaSpring.repository.ClienteRepository;
import com.FitnessSacDae2JavaSpring.repository.LocalRepository;
import com.FitnessSacDae2JavaSpring.repository.PlanRepository;
import com.FitnessSacDae2JavaSpring.repository.TrainerRepository;

@Controller
@RequestMapping("/home")
public class HomeController {
	@Autowired
	TrainerRepository trainerRepository;
	
	@Autowired
	LocalRepository localRepository;
	
	@Autowired
	PlanRepository planRepository;
	
	@Autowired
	ClienteRepository clienteRepository;
	
	 @GetMapping("/principal")
	    public String mostrarPrincipal() {
	        return "principal";
	    }
	
	@GetMapping("/gestionTrainer")
	public String mostrarGestionTrainer(Model model) {
		List<Trainer> listaTrainers = trainerRepository.findAll();
		model.addAttribute("listaTrainers" ,listaTrainers);
		return "gestionTrainer";
	}
	
	@GetMapping("/gestionLocal")
	public String mostrarGestionLocal(Model model) {
		List<Local> listaLocales = localRepository.findAll();
		model.addAttribute("listaLocales" ,listaLocales);
		return "gestionLocal";
	}
	
	@GetMapping("/gestionPlan")
	public String mostrarGestionPlan(Model model) {
		List<Plan> listaPlanes = planRepository.findAll();
		model.addAttribute("listaPlanes" ,listaPlanes);
		return "gestionPlan";
	}
	
	@GetMapping("/gestionCliente")
	public String mostrarGestionCliente(Model model) {
	    List<Cliente> listaClientes = clienteRepository.findAll();
	    model.addAttribute("listaClientes", listaClientes);
	    return "gestionCliente"; 
	}
	
	
	
	
	
}
