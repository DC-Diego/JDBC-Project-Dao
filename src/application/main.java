package application;

import java.util.List;

import model.DAO.Dao_Factory;
import model.DAO.DepartamentoDao;
import model.DAO.NaveDao;
import model.DAO.PilotoDao;
import model.DAO.Piloto_NaveDao;
import model.DAO.PlanetaDao;
import model.entities.Departamento;
import model.entities.Nave;
import model.entities.Piloto;
import model.entities.Piloto_Nave;
import model.entities.Planeta;

public class main {

	public static void main(String[] args) {

		
		
		PlanetaDao planetaDao = Dao_Factory.createPlanetaDao();
		Planeta planeta = planetaDao.findById(5);
		
		PilotoDao pilotoDao = Dao_Factory.createPilotoDao();
		Piloto piloto = pilotoDao.findById(7);
		
		NaveDao naveDao = Dao_Factory.createNaveDao();
		
		DepartamentoDao departamentoDao = Dao_Factory.createDepartamentoDao();

		Piloto_NaveDao piloto_naveDao = Dao_Factory.createPiloto_NaveDao();

	
		
		System.out.println(planeta);
		System.out.println(piloto);
		
		System.out.println();
		List<Piloto_Nave> list = Dao_Factory.createPiloto_NaveDao().findByPiloto(new Piloto(7, null, null, null, null, null, null, null));
		for(Piloto_Nave p : list) {
			System.out.println(p.getId_nave().getNome_nave()+" "+p.getId_piloto().getNome_piloto());
			
		}
		
		System.out.println();
		List<Piloto_Nave> list2 = Dao_Factory.createPiloto_NaveDao().findByNave(new Nave(14, null, null, null));
		for(Piloto_Nave p : list2) {
			System.out.println(p.getId_piloto().getNome_piloto()+" "+p.getId_nave().getNome_nave());
			
		}
		
		
		System.out.println();
		
		for(Planeta p : planetaDao.findAll()) {
			System.out.println(p);
			
		}
		

		System.out.println();
		
		for(Nave p : naveDao.findAll()) {
			System.out.println(p);
			
		}
		
		System.out.println();
		
		for(Departamento p : departamentoDao.findAll()) {
			System.out.println(p);
			
		}
		System.out.println();
		
		for(Piloto p : pilotoDao.findAll()) {
			System.out.println(p);
			
		}
		
		System.out.println();
		
		for(Piloto_Nave p : piloto_naveDao.findAll()) {
			System.out.println(p);
			
		}
		
		System.out.println();
		
		for(Piloto p : pilotoDao.findByDepartamento(new Departamento(4, null, null, null))) {
			System.out.println(p);
			
		}
		
		
	//	planetaDao.deleteById(planetaDao.findById(17));
		
		
		
		//Planeta pl = new Planeta(null, "Venus", "Rochoso", 9999.99, "Solar");
//		Planeta pl = new Planeta(null, "Mercurio", "Rochoso", 999.99, "Solar");
	/*	Planeta pl = new Planeta(null, "Teste", "Gasoso", 99.99, "Solar");
		planetaDao.insert(pl);
		System.out.println("\n\nPlaneta inserido:\n"+pl);
		
		
		
		System.out.println("\nPlanetas: \n");
		for(Planeta p :  planetaDao.findAll()) {
			System.out.println(p);
			
		}*/
		
		//departamentoDao.insert(new Departamento(null, "Volcanic Express", planetaDao.findById(14), "Mineração de cristais vulcanicos"));

	
		//pilotoDao.insert(new Piloto(null, "NUGGET VULCANICO", planetaDao.findById(14), "Pomba", departamentoDao.findById(5), "Mestre", 1200, 17500.00));
		
		/*Piloto pn = pilotoDao.findById(14);
		pn.setNome_piloto("Nugget vulcanico");
		pilotoDao.update(pn);*/
		
		
		/*
		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		try {
			conn = DB.getConnection();
			st = conn.createStatement();
			rs = st.executeQuery("SELECT * FROM Planeta");
			
			System.out.println("|"+
					Utils.columnFormat("id_planeta", 5, 3)+" | "+
					Utils.columnFormat("nome_planeta", 30, 20)+" | "+
					Utils.columnFormat("tipo", 30, 20)+" | "+
					Utils.columnFormat("temperatura", 11, 7)+" | "+	
					Utils.columnFormat("sistema_origem", 30, 20)+" |"	
			);
			System.out.println("|"+
					Utils.columnFormat("", 10, 7)+" | "+
					Utils.columnFormat("", 30, 20)+" | "+
					Utils.columnFormat("", 30, 20)+" | "+
					Utils.columnFormat("", 11, 7)+" | "+	
					Utils.columnFormat("", 30, 20)+" |"	 
			);
			while(rs.next()) {
				System.out.println("|"+
						Utils.columnFormat(rs.getString("id_planeta"), 10, 7)+" | "+
						Utils.columnFormat(rs.getString("nome_planeta"), 30, 20)+" | "+
						Utils.columnFormat(rs.getString("tipo"), 30, 20)+" | "+
						Utils.columnFormat(rs.getString("temperatura"), 11, 7)+" | "+	
						Utils.columnFormat(rs.getString("sistema_origem"), 30, 20)+" |"	
				);	
				
				
				
				
				
			}
			
			
		}catch(SQLException err) {
			err.printStackTrace();			
			
		}finally {
			DB.closeResultSet(rs);
			DB.closeStatement(st);
			DB.closeConnection();
		}*/
		
	}

}
