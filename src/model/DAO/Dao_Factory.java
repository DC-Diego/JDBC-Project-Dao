 package model.DAO;

import db.DB;
import model.DAO.impl.DepartamentoDaoJDBC;
import model.DAO.impl.NaveDaoJDBC;
import model.DAO.impl.PilotoDaoJDBC;
import model.DAO.impl.Piloto_NaveDaoJDBC;
import model.DAO.impl.PlanetaDaoJDBC;

public class Dao_Factory {

	public static DepartamentoDao createDepartamentoDao() {
		return new DepartamentoDaoJDBC(DB.getConnection());
	}
	
	public static NaveDao createNaveDao() {
		return new NaveDaoJDBC(DB.getConnection());
	}
	public static PilotoDao createPilotoDao() {
		return new PilotoDaoJDBC(DB.getConnection());
	}
	public static PlanetaDao createPlanetaDao() {
		return new PlanetaDaoJDBC(DB.getConnection());
	}
	public static Piloto_NaveDao createPiloto_NaveDao() {
		return new Piloto_NaveDaoJDBC(DB.getConnection());
	}
}
