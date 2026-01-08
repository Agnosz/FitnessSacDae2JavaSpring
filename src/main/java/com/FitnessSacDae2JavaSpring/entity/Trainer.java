package com.FitnessSacDae2JavaSpring.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Trainers")
public class Trainer {
	  	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer idTrainer;
	    private String nombre;
	    private String especialidad;
	    private String telefono;
	    private String email;
	    private String estado;
	    
	    
		public Integer getIdTrainer() {
			return idTrainer;
		}
		public void setIdTrainer(Integer idTrainer) {
			this.idTrainer = idTrainer;
		}
		public String getNombre() {
			return nombre;
		}
		public void setNombre(String nombre) {
			this.nombre = nombre;
		}
		public String getEspecialidad() {
			return especialidad;
		}
		public void setEspecialidad(String especialidad) {
			this.especialidad = especialidad;
		}
		public String getTelefono() {
			return telefono;
		}
		public void setTelefono(String telefono) {
			this.telefono = telefono;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getEstado() {
			return estado;
		}
		public void setEstado(String estado) {
			this.estado = estado;
		}

	    
	    
}
