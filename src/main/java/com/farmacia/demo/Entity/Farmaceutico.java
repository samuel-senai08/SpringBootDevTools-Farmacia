package com.farmacia.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "Farmaceutico")
public class Farmaceutico {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotNull(message = "O campo não pode estar vazio!")
	@NotBlank
	private String nome;
	
	@NotBlank(message = "O endereço não pode estar vazio")
	@Size(min = 5, max = 255, message = "O endereço deve ter entre 5 e 255 caracteres ")
	private String endereco;
	
	@NotBlank(message = "O telefone não pode estar em branco")
	@Size (min = 10, max = 15, message = "O telefone deve ter entre 10 e 15 dígitos")
	private String telefone;
	
	@NotNull(message = "O campo não pode estar vazio")
	@NotBlank(message = "O CPF não pode estar em branco")
	private String cpf;
	
	@NotBlank(message = "O RG é obrigatório")
	@Size(min = 5, max = 15, message = "O RG deve ter entre 5 e 15 caracteres")
	private String rg;
	
	@NotNull(message = "O salário é obrigatório")
	@Min (value = 0, message = "Mínimo de 0 reais")
	private int salario;
	
	@NotBlank(message = "O CRF é obrigatório")
    @Size(min = 4, max = 20, message = "O CRF deve ter entre 4 e 20 caracteres")
    private String crf;
	
	public Farmaceutico() {
		
	}
	
	public Farmaceutico(String nome, String endereco, String telefone, String cpf, String rg, int salario, String crf) {
	this.nome = nome;
	this.endereco = endereco;
	this.cpf = cpf;
	this.telefone = telefone;
	this.rg = rg;
	this.salario = salario;
	this.crf = crf;
	
	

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

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getRg() {
		return rg;
	}

	public void setRg(String rg) {
		this.rg = rg;
	}

	public int getSalario() {
		return salario;
	}

	public void setSalario(int salario) {
		this.salario = salario;
	}

	public String getCrf() {
		return crf;
	}

	public void setCrf(String crf) {
		this.crf = crf;
	}
}
