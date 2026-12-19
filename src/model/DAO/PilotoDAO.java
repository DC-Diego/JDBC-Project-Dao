package model.DAO;

import java.util.List;

import model.entities.Piloto;

public interface PilotoDAO {
	void insert(Piloto obj);
	void update(Piloto obj);
	void deleteById(Piloto obj);
	Piloto findById(Integer id);
	List<Piloto> findAll();
}
