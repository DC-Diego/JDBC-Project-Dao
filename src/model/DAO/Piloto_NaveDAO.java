package model.DAO;

import java.util.List;

import model.entities.Nave;
import model.entities.Piloto;
import model.entities.Piloto_Nave;

public interface Piloto_NaveDao {
	void insert(Piloto_Nave obj);
	void update(Piloto_Nave obj, Integer oldNave, Integer oldPiloto);
	void deleteById(Piloto_Nave obj);
	List<Piloto_Nave> findAll();
	
	List<Piloto_Nave> findByNave(Nave nave);
    List<Piloto_Nave> findByPiloto(Piloto piloto);

}
