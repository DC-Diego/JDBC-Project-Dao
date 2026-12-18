package model.entities;

import java.io.Serializable;
import java.util.Objects;

public class Planeta implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Integer id_planeta;
	private String nome_planeta;
	private String tipo;
	private Double temperatura; 
	private String sistema_origem;
	
	
	public Planeta() {};
	
	public Planeta(Integer id_planeta, String nome_planeta, String tipo, Double temperatura, String sistema_origem) {
		this.id_planeta = id_planeta;
		this.nome_planeta = nome_planeta;
		this.tipo = tipo;
		this.temperatura = temperatura;
		this.sistema_origem = sistema_origem;
	}
	

	public Integer getId_planeta() {
		return id_planeta;
	}
	public void setId_planeta(Integer id_planeta) {
		this.id_planeta = id_planeta;
	}
	public String getNome_planeta() {
		return nome_planeta;
	}
	public void setNome_planeta(String nome_planeta) {
		this.nome_planeta = nome_planeta;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public Double getTemperatura() {
		return temperatura;
	}
	public void setTemperatura(Double temperatura) {
		this.temperatura = temperatura;
	}
	public String getSistema_origem() {
		return sistema_origem;
	}
	public void setSistema_origem(String sistema_origem) {
		this.sistema_origem = sistema_origem;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id_planeta);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Planeta other = (Planeta) obj;
		return Objects.equals(id_planeta, other.id_planeta);
	}

	@Override
	public String toString() {
		return "Planeta id_planeta: " + id_planeta + ", nome_planeta: " + nome_planeta + ", tipo: " + tipo
				+ ", temperatura: " + temperatura + ", sistema_origem: " + sistema_origem ;
	}	

	
	
}
