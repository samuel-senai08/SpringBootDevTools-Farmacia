package com.farmacia.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.farmacia.demo.Entity.Medicamento;
import com.farmacia.demo.Services.MedicamentoServices;

@RestController
@RequestMapping("/medicamento")
public class MedicamentoController {
	
	private final MedicamentoServices medicamentoService;
	
	public MedicamentoController (MedicamentoServices medicamentoService) {
		this.medicamentoService = medicamentoService;
		
	}
	@GetMapping("/")
	public ResponseEntity<List<Medicamento>> getAllMedicamento() {
		List<Medicamento> medicamento = medicamentoService.getAllMedicamento();
		return ResponseEntity.ok(medicamento);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Medicamento> getMedicamentoById(@PathVariable Long id) {
		Medicamento medicamento = medicamentoService.getMedicamentoById(id);
		if (medicamento !=null) {
			return ResponseEntity.ok(medicamento);
		}else {
			return ResponseEntity.notFound().build();
			
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Medicamento> criarMedicamento(@RequestBody Medicamento medicamento) {
		Medicamento criarMedicamento = medicamentoService.saveMedicamento(medicamento);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarMedicamento);
		
	}
	@PutMapping("/{id}")
	public ResponseEntity<Medicamento> alteraMedicamento(@PathVariable Long id,
			@RequestBody Medicamento medicamento) {
		Medicamento alteraMedicamento = medicamentoService.alteraMedicamento(id, medicamento);
		if(alteraMedicamento !=null) {
			return ResponseEntity.ok(alteraMedicamento);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteMedicamento (@PathVariable Long id) {
		boolean deleted = medicamentoService.deleteMedicamento(id);
		if(deleted) {
			return ResponseEntity.ok().body("Usuário apagado com Sucesso!");
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
}



	


