package model.DAO;

import java.util.List;

import model.entities.Nave;

public interface NaveDao {
	void insert(Nave obj);
	void update(Nave obj);
	void deleteById(Nave obj);
	Nave findById(Integer id);
	List<Nave> findAll();
}
