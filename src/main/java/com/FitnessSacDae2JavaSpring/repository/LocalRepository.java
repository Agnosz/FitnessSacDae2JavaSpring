package com.FitnessSacDae2JavaSpring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.FitnessSacDae2JavaSpring.entity.Local;

import jakarta.transaction.Transactional;

@Repository
public interface LocalRepository extends JpaRepository<Local,Integer>{
	
	List<Local> findAll();
	List<Local> findByNombreContains(String nombre);
	Local findById(int id); 
	@Transactional
	void deleteById(int idLocal);
}
