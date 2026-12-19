package model.DAO;

import java.util.List;

import model.entities.Planeta;

public interface PlanetaDao {
	void insert(Planeta obj);
	void update(Planeta obj);
	void deleteById(Planeta obj);
	Planeta findById(Integer id);
	List<Planeta> findAll();
}
