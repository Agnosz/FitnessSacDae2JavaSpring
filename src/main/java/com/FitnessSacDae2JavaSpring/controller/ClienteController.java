package com.FitnessSacDae2JavaSpring.controller;

import java.time.LocalDate;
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

import com.FitnessSacDae2JavaSpring.entity.Cliente;
import com.FitnessSacDae2JavaSpring.entity.Plan;
import com.FitnessSacDae2JavaSpring.repository.ClienteRepository;
import com.FitnessSacDae2JavaSpring.repository.PlanRepository;


@Controller
@RequestMapping ("/cliente")
public class ClienteController {
	
	@Autowired
	ClienteRepository clienteRepository;
	
	@Autowired
	PlanRepository planRepository;
	
	@RequestMapping("/buscar")
	public String buscar(@RequestParam("nombre")String nombre, Model model) {
		List<Cliente> listaClientes = clienteRepository.findByNombreContains(nombre);
		model.addAttribute("listaClientes",listaClientes);
		return "gestionCliente";
	}
	
	@GetMapping("/eliminar/{idCliente}")
	public String eliminar(@PathVariable("idCliente") int idCliente, Model model) {
	    clienteRepository.deleteById(idCliente);
	    List<Plan> listaPlanes = planRepository.findAll();
	    model.addAttribute("listaPlanes", listaPlanes);
	    return "redirect:/cliente/listar";
	}

	 @GetMapping("/editar/{idCliente}")
	    public String editarCliente(@PathVariable("idCliente") int idCliente, Model model) {
	        Cliente cliente = clienteRepository.findById(idCliente).orElse(null);
	        model.addAttribute("cliente", cliente);
	        List<Plan> listaPlanes = planRepository.findAll();
	        model.addAttribute("listaPlanes", listaPlanes);
	        return "editarCliente";
	    }
	
	 @GetMapping("/nuevo")
	    public String nuevo(Model model) {
	        Cliente cliente = new Cliente();
	        model.addAttribute("cliente", cliente);
	        List<Plan> listaPlanes = planRepository.findAll();
	        model.addAttribute("listaPlanes", listaPlanes);
	        return "nuevoCliente";
	    }
	
	@PostMapping("/registrar")
	public String registrar(@ModelAttribute("cliente")Cliente cliente) {
		cliente.setFechaRegistro(LocalDate.now());
		clienteRepository.save(cliente);
		 return "redirect:/cliente/listar";
	}
	
	@PostMapping("/actualizar")
	public String actualizar(@ModelAttribute("cliente")Cliente cliente) {
		 cliente.setFechaRegistro(LocalDate.now());
		clienteRepository.save(cliente);
		 return "redirect:/cliente/listar";
	}
	
	@GetMapping("/listar")
	public String listar(Model model) {
	    List<Cliente> listaClientes = clienteRepository.findAll();
	    model.addAttribute("listaClientes", listaClientes);
	    return "gestionCliente";
	}
	

}
