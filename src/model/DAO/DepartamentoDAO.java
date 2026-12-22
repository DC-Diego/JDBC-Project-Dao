package model.DAO;

import java.util.List;

import model.entities.Departamento;
import model.entities.Planeta;

public interface DepartamentoDao {

	void insert(Departamento obj);
	void update(Departamento obj);
	void deleteById(Departamento obj);
	Departamento findById(Integer id);
	List<Departamento> findAll();

	List<Departamento> findByPlaneta(Planeta location);
	
	
}
