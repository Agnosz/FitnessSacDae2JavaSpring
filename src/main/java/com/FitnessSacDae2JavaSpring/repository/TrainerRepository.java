package com.FitnessSacDae2JavaSpring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.FitnessSacDae2JavaSpring.entity.Trainer;

import jakarta.transaction.Transactional;

@Repository
public interface TrainerRepository extends JpaRepository<Trainer,Integer> {
	List<Trainer> findAll();
	List<Trainer> findByNombreContains(String nombre);
	Trainer findById(int id); 
	@Transactional
	void deleteById(int idTrainer);
}
