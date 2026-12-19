package model.DAO;

import java.util.List;

import model.entities.Piloto_Nave;

public interface Piloto_NaveDAO {
	void insert(Piloto_Nave obj);
	void update(Piloto_Nave obj);
	void deleteById(Piloto_Nave obj);
	Piloto_Nave findById(Integer id);
	List<Piloto_Nave> findAll();
}
