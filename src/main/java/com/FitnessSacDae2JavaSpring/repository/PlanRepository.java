package com.FitnessSacDae2JavaSpring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.FitnessSacDae2JavaSpring.entity.Plan;

import jakarta.transaction.Transactional;

@Repository
public interface PlanRepository extends JpaRepository<Plan,Integer> {
	List<Plan> findAll();
	List<Plan> findByNombreContains(String nombre);
	Plan findById(int id); 
	@Transactional
	void deleteById(int idPlan);
}
