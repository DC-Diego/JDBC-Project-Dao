package model.entities;

import java.io.Serializable;
import java.util.Objects;

public class Departamento implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Integer id_dept;
	private String nome_dept;
	private Planeta localizacao;
	private String especialidade;
	
	public Departamento() {}

	
	
	
	public Departamento(Integer id_dept, String nome_dept, Planeta localizacao, String especialidade) {
		this.id_dept = id_dept;
		this.nome_dept = nome_dept;
		this.localizacao = localizacao;
		this.especialidade = especialidade;
	}




	public Integer getId_dept() {
		return id_dept;
	}

	public void setId_dept(Integer id_dept) {
		this.id_dept = id_dept;
	}




	public String getNome_dept() {
		return nome_dept;
	}




	public void setNome_dept(String nome_dept) {
		this.nome_dept = nome_dept;
	}




	public Planeta getLocalizacao() {
		return localizacao;
	}




	public void setLocalizacao(Planeta localizacao) {
		this.localizacao = localizacao;
	}




	public String getEspecialidade() {
		return especialidade;
	}




	public void setEspecialidade(String especialidade) {
		this.especialidade = especialidade;
	}




	@Override
	public int hashCode() {
		return Objects.hash(id_dept);
	}




	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Departamento other = (Departamento) obj;
		return Objects.equals(id_dept, other.id_dept);
	}




	@Override
	public String toString() {
		return "Departamento id_dept: " + id_dept + ", nome_dept: " + nome_dept + ", localizacao:" + localizacao
				+ ", especialidade: " + especialidade ;
	}
	
	
	
	
	

}
