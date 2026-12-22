package model.DAO;

import java.util.List;

import model.entities.Departamento;
import model.entities.Piloto;
import model.entities.Planeta;

public interface PilotoDao {
	void insert(Piloto obj);
	void update(Piloto obj);
	void deleteById(Piloto obj);
	Piloto findById(Integer id);
	List<Piloto> findAll();
	
	List<Piloto> findByPlaneta(Planeta pl);
	List<Piloto> findByDepartamento(Departamento dp);
}
