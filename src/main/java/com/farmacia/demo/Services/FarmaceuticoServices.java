package com.farmacia.demo.Services;

import org.springframework.stereotype.Service;

import com.farmacia.demo.Entity.Drogaria;
import com.farmacia.demo.Entity.Farmaceutico;
import com.farmacia.demo.Repository.FarmaceuticoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class FarmaceuticoServices {
	
	private final FarmaceuticoRepository farmaceuticoRepository;
	
	public FarmaceuticoServices (FarmaceuticoRepository farmaceuticoRepository) {
		this.farmaceuticoRepository = farmaceuticoRepository;
		
	}
	public Farmaceutico saveFarmaceutico (Farmaceutico farmaceutico) {
		return farmaceuticoRepository.save(farmaceutico);
		
	}
	public Farmaceutico getFarmaceuticoById(Long id) {
		return farmaceuticoRepository.findById(id).orElse(null);
	
	}
	public List<Farmaceutico> getAllFarmaceutico() {
		return farmaceuticoRepository.findAll();
		
	}
	public Farmaceutico alteraFarmaceutico(Long id, Farmaceutico alteraFarmaceutico) {
		Optional<Farmaceutico> existeFarmaceutico = farmaceuticoRepository.findById(id);
		if (existeFarmaceutico.isPresent()) {
			alteraFarmaceutico.setId(id);
			return farmaceuticoRepository.save(alteraFarmaceutico);
		} else {
			return null;
		}
	}

	public boolean deleteFarmaceutico(Long id) {
		Optional<Farmaceutico> existeFarmaceutico = farmaceuticoRepository.findById(id);
		if (existeFarmaceutico.isPresent()) {
			farmaceuticoRepository.deleteById(id);
			return true;
		} else {
			return false;
		}


	}
}
