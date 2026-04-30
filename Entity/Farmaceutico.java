package com.farmaciaProjeto.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table (name = "usuario")
public class Farmaceutico {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotNull (message = "O campo nome não pode estar vazio!")
	private String nome;
	
	@NotNull (message = "O campo endereco não pode estar vazio!")
	private String endereco;
	
	@NotNull (message = "O campo telefone não pode estar vazio!")
	private String telefone;
	
	@NotNull (message = "O campo cpf não pode estar vazio!")
	private String cpf;
	
	@NotNull (message = "O campo rg não pode estar vazio!")
	private String rg;
	
	@NotNull (message = "O campo salario não pode estar vazio!")
	private double salario;
	
	@NotNull (message = "O campo crf não pode estar vazio!")
	private String crf;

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

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}

	public String getCrf() {
		return crf;
	}

	public void setCrf(String crf) {
		this.crf = crf;
	}
	
	public Farmaceutico() {
		
	}
}
