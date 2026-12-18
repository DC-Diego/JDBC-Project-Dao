package model.entities;

import java.io.Serializable;
import java.util.Objects;

public class Nave implements Serializable{

	private static final long serialVersionUID =  1L;
	
	private Integer id_nave;
	private String nome_nave;
	private String tipo_nave;
	private Double velocidade_nave;

	public Nave() {}
	
	
	
	public Nave(Integer id_nave, String nome_nave, String tipo_nave, Double velocidade_nave) {
		this.id_nave = id_nave;
		this.nome_nave = nome_nave;
		this.tipo_nave = tipo_nave;
		this.velocidade_nave = velocidade_nave;
	}



	public Integer getId_nave() {
		return id_nave;
	}



	public void setId_nave(Integer id_nave) {
		this.id_nave = id_nave;
	}



	public String getNome_nave() {
		return nome_nave;
	}



	public void setNome_nave(String nome_nave) {
		this.nome_nave = nome_nave;
	}



	public String getTipo_nave() {
		return tipo_nave;
	}



	public void setTipo_nave(String tipo_nave) {
		this.tipo_nave = tipo_nave;
	}



	public Double getVelocidade_nave() {
		return velocidade_nave;
	}



	public void setVelocidade_nave(Double velocidade_nave) {
		this.velocidade_nave = velocidade_nave;
	}

	

	@Override
	public int hashCode() {
		return Objects.hash(id_nave);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Nave other = (Nave) obj;
		return Objects.equals(id_nave, other.id_nave);
	}



	@Override
	public String toString() {
		return "Nave id_nave: " + id_nave + ", nome_nave: " + nome_nave + ", tipo_nave: " + tipo_nave
				+ ", velocidade_nave: " + velocidade_nave + "";
	}
	
	
	
	
	
	
}
