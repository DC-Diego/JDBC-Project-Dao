package model.DAO.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import db.DB;
import model.DAO.PlanetaDao;
import model.entities.Planeta;

public class PlanetaDaoJDBC implements PlanetaDao{

	
	private Connection conn = null;
	
	public PlanetaDaoJDBC(Connection conn) {
		this.conn = conn;
	}
	
	
	
	@Override
	public void insert(Planeta obj) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void update(Planeta obj) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteById(Planeta obj) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Planeta findById(Integer id) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement("SELECT * FROM Planeta WHERE id_planeta = ?;");
			ps.setInt(1, id);
			rs = ps.executeQuery();
			
			if(rs.next()) {
				Planeta planeta = instantiatePlaneta(rs);
						
				return planeta;
				
			}
			return null;			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeResultSet(rs);
			DB.closeStatement(ps);
		}
		
		
		return null;
	}

	private Planeta instantiatePlaneta(ResultSet rs) throws SQLException {
		Planeta planeta = new Planeta();
		planeta.setId_planeta(rs.getInt("id_planeta"));
		planeta.setNome_planeta(rs.getString("nome_planeta"));
		planeta.setTemperatura(rs.getDouble("temperatura"));
		planeta.setTipo(rs.getString("tipo"));
		planeta.setSistema_origem(rs.getString("sistema_origem"));

		return planeta;
	}



	@Override
	public List<Planeta> findAll() {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement("SELECT * FROM Planeta;");

			rs = ps.executeQuery();
			List<Planeta> list = new ArrayList<>();
			while(rs.next()) {
				Planeta planeta = instantiatePlaneta(rs);
				list.add(planeta);
			}
			return list;			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeResultSet(rs);
			DB.closeStatement(ps);
		}
		
		
		return null;
	}

	
	
}
