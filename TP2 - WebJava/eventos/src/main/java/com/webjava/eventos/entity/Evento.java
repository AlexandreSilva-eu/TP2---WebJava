package com.webjava.eventos.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Evento {
	
	
	@Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String nome = new String();
	private String descricao = new String();
	private String data = new String();
	private String local = new String();
	
    private Categoria categoria;

    public Evento() {
    }
	
	public Evento(String nome, String descricao, String data, String local, Categoria categoria) {
		this.nome = nome;
		this.descricao = descricao;
		this.data = data;
		this.local = local;
		this.categoria = categoria;
	}

	public String getNome() {return nome;}
	public void setNome(String nome) {this.nome = nome;	}

	public String getDescricao() {return descricao;}
	public void setDescricao(String descricao) {this.descricao = descricao;}

	public String getData() {return data;}
	public void setData(String data) {this.data = data;}

	public String getLocal() {return local;}
	public void setLocal(String local) {this.local = local;}

	public Categoria getCategoria() {return categoria;}
	public void setCategoria(Categoria categoria) {this.categoria = categoria;}
	
	
	
	

}
