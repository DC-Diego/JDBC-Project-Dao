package application;

import model.DAO.Dao_Factory;
import model.DAO.PlanetaDao;
import model.entities.Planeta;

public class main {

	public static void main(String[] args) {

		
		
		PlanetaDao pdao = Dao_Factory.createPlanetaDao();
		Planeta planeta = pdao.findById(5);
		
		System.out.println(planeta);
		
		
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
