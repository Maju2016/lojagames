package com.generation.lojagames.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_produtos")
public class Produto {

	@Id //PRIMARY KEY (id)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(length = 1000)
	@NotBlank(message = "O atributo imagem e obrigatorio")
	private String foto;
	
	@Column(length = 200)
	@NotBlank(message = "O atributo titulo e obrigatorio")
	@Size(min = 3, max = 200, message = "O atributo titulo deve conter no minimo 03 e no maximo 200 caracteres")
	private String titulo;
	
	@Column(length = 1000)
	@NotBlank(message = "O atributo descricao e obrigatorio")
	@Size(min = 10, max = 1000, message = "O atributo descricao deve conter no minimo 10 e no maximo 1000 caracteres")
	private String descricao;
	
	@Column
	@NotBlank(message = "O atributo valor e obrigatorio")
	private float valor;
	
	@ManyToOne
	@JsonIgnoreProperties("produto")
	private Categoria categoria;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}
	
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public float getValor() {
		return valor;
	}

	public void setValor(float valor) {
		this.valor = valor;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	
}

