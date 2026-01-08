package com.FitnessSacDae2JavaSpring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.FitnessSacDae2JavaSpring.entity.Usuario;
import com.FitnessSacDae2JavaSpring.repository.UsuarioRepository;

@Controller
@RequestMapping("/login")
public class LoginController {
	
	@Autowired 
	UsuarioRepository usuarioRepository;
	@RequestMapping(value="/validarUsuario", method=RequestMethod.POST)
	public String validarUsuario(@RequestParam(name="username")String username, @RequestParam(name="clave")String clave) {
		Usuario usuario = usuarioRepository.findByUsernameAndClave(username, clave);
		if (usuario==null) {
			return "index";
		}
		else {
			return "principal";			
		}
	}
	

}
