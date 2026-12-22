package model.entities;

import java.io.Serializable;
import java.util.Objects;

public class Piloto implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Integer id_piloto;
	private String nome_piloto;
	private String especie; 
	private String patente; 
	private Integer horas_voo; 
	private Double Salario;
	
	private Planeta planeta_origem;  
	private Departamento departamento; 
	
	public Piloto() {}
	
	public Piloto(Integer id_piloto, String nome_piloto, Planeta planeta_origem, String especie, Departamento departamento,
			String patente, Integer horas_voo, Double salario) {
		
		this.id_piloto = id_piloto;
		this.nome_piloto = nome_piloto;
		this.planeta_origem = planeta_origem;
		this.especie = especie;
		this.departamento = departamento;
		this.patente = patente;
		this.horas_voo = horas_voo;
		Salario = salario;
	}



	public Integer getId_piloto() {
		return id_piloto;
	}



	public void setId_piloto(Integer id_piloto) {
		this.id_piloto = id_piloto;
	}



	public String getNome_piloto() {
		return nome_piloto;
	}



	public void setNome_piloto(String nome_piloto) {
		this.nome_piloto = nome_piloto;
	}



	public Planeta getPlaneta_origem() {
		return planeta_origem;
	}



	public void setPlaneta_origem(Planeta planeta_origem) {
		this.planeta_origem = planeta_origem;
	}



	public String getEspecie() {
		return especie;
	}



	public void setEspecie(String especie) {
		this.especie = especie;
	}



	public Departamento getdepartamento() {
		return departamento;
	}



	public void setdepartamento(Departamento departamento) {
		this.departamento = departamento;
	}



	public String getPatente() {
		return patente;
	}



	public void setPatente(String patente) {
		this.patente = patente;
	}



	public Integer getHoras_voo() {
		return horas_voo;
	}



	public void setHoras_voo(Integer horas_voo) {
		this.horas_voo = horas_voo;
	}



	public Double getSalario() {
		return Salario;
	}



	public void setSalario(Double salario) {
		Salario = salario;
	}



	@Override
	public int hashCode() {
		return Objects.hash(id_piloto);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Piloto other = (Piloto) obj;
		return Objects.equals(id_piloto, other.id_piloto);
	}



	@Override
	public String toString() {
		return "Piloto id_piloto: " + id_piloto + ", nome_piloto: " + nome_piloto + ", planeta_origem: " + planeta_origem
				+ ", especie: " + especie + ", departamento: " + departamento + ", patente: " + patente + ", horas_voo: " + horas_voo
				+ ", Salario: " + Salario ;
	}

	
	

}
