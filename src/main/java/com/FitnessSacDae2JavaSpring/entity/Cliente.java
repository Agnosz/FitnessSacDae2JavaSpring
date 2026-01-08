package com.FitnessSacDae2JavaSpring.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Clientes")
public class Cliente {

	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	 	private Integer idCliente;

	    private String nombre;
	    private String apellido;
	    private String email;
	    private String telefono;
	    private LocalDate fechaRegistro;
	    private String estado;

	    
	    @ManyToOne
	    @JoinColumn(name = "IdPlan")
	    private Plan plan;


		public Integer getIdCliente() {
			return idCliente;
		}


		public void setIdCliente(Integer idCliente) {
			this.idCliente = idCliente;
		}


		public String getNombre() {
			return nombre;
		}


		public void setNombre(String nombre) {
			this.nombre = nombre;
		}


		public String getApellido() {
			return apellido;
		}


		public void setApellido(String apellido) {
			this.apellido = apellido;
		}


		public String getEmail() {
			return email;
		}


		public void setEmail(String email) {
			this.email = email;
		}


		public String getTelefono() {
			return telefono;
		}


		public void setTelefono(String telefono) {
			this.telefono = telefono;
		}


		public LocalDate getFechaRegistro() {
			return fechaRegistro;
		}


		public void setFechaRegistro(LocalDate fechaRegistro) {
			this.fechaRegistro = fechaRegistro;
		}


		public String getEstado() {
			return estado;
		}


		public void setEstado(String estado) {
			this.estado = estado;
		}


		public Plan getPlan() {
			return plan;
		}


		public void setPlan(Plan plan) {
			this.plan = plan;
		}
	    
	    
	    
	    
	    
}
