package com.farmacia.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name ="Drogaria")
public class Drogaria {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@NotNull (message = "O campo não pode estar vazio!")
	@NotBlank
	private String nome;
	
	@NotNull (message = " O campo não pode estar vazio!")
	@Size(min = 14, max = 14, message = "O campo cnpj deve ter mínimo 14 digitos e no máximo 14 digitos!")
	private String cnpj;
	
	public Drogaria() {
		
	}
	public Drogaria (String nome, String cnpj) {
		this.nome = nome;
		this.cnpj = cnpj;
	}

	
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}
	
	
}
