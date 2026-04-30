package com.farmacia.demo.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "Medicamento")
public class Medicamento {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotNull(message = "O campo não pode estar vazio!")
	@NotBlank
	private String nome;
	
	@NotNull
	@NotBlank
	@Size (min = 8,message= "Mínimo de 8 caracteres")
	private String bula;
	
	@NotNull(message = "A data de validade é obrigatória")
	@Future(message ="A data de validade deve ser no futuro")
	private LocalDate dataValidade;
	
	public Medicamento() {
		
	}
	public Medicamento(String nome, String bula, LocalDate dataValidade) {
		this.nome = nome;
		this.bula = bula;
		this.dataValidade = dataValidade;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getBula() {
		return bula;
	}

	public void setBula(String bula) {
		this.bula = bula;
	}

	public LocalDate getDataValidade() {
		return dataValidade;
	}

	public void setDataValidade(LocalDate dataValidade) {
		this.dataValidade = dataValidade;
	}


	
	
	
	
	
	
	

}
