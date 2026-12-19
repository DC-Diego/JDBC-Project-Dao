package application;

import java.util.List;

import model.DAO.Dao_Factory;
import model.DAO.PilotoDao;
import model.DAO.PlanetaDao;
import model.entities.Nave;
import model.entities.Piloto;
import model.entities.Piloto_Nave;
import model.entities.Planeta;

public class main {

	public static void main(String[] args) {

		
		
		PlanetaDao pdao = Dao_Factory.createPlanetaDao();
		Planeta planeta = pdao.findById(5);
		
		PilotoDao pilotoDao = Dao_Factory.createPilotoDao();
		Piloto piloto = pilotoDao.findById(7);
		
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
