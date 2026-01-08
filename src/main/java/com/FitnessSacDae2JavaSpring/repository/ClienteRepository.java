package com.FitnessSacDae2JavaSpring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.FitnessSacDae2JavaSpring.entity.Cliente;

import jakarta.transaction.Transactional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente,Integer>{
	List<Cliente> findAll();
	List<Cliente> findByNombreContains(String nombre);
	
	
	@Transactional
	void deleteById(int idCliente);
	

}
