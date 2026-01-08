package com.FitnessSacDae2JavaSpring.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Planes")
public class Plan {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer idPlan;
	private String nombre;
	private Integer duracionMeses;
	private Integer entrenamientosMes;
	private String categoria;
	private BigDecimal precio;
	
	
	public Integer getIdPlan() {
		return idPlan;
	}
	public void setIdPlan(Integer idPlan) {
		this.idPlan = idPlan;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Integer getDuracionMeses() {
		return duracionMeses;
	}
	public void setDuracionMeses(Integer duracionMeses) {
		this.duracionMeses = duracionMeses;
	}
	public Integer getEntrenamientosMes() {
		return entrenamientosMes;
	}
	public void setEntrenamientosMes(Integer entrenamientosMes) {
		this.entrenamientosMes = entrenamientosMes;
	}
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	public BigDecimal getPrecio() {
		return precio;
	}
	public void setPrecio(BigDecimal precio) {
		this.precio = precio;
	}

	
	
	
	
	
	
	
	

}
