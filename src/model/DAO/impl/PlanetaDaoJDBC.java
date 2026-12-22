package model.DAO.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.DB;
import db.DBException;
import model.DAO.PlanetaDao;
import model.entities.Planeta;

public class PlanetaDaoJDBC implements PlanetaDao{

	
	private Connection conn = null;
	
	public PlanetaDaoJDBC(Connection conn) {
		this.conn = conn;
	}
	
	
	
	@Override
	public void insert(Planeta obj) {
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement("INSERT INTO Planeta (nome_planeta, tipo, temperatura, sistema_origem) "
					+ "VALUES(?,?,?,?);", Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, obj.getNome_planeta());
			ps.setString(2, obj.getTipo());
			ps.setDouble(3, obj.getTemperatura());
			ps.setString(4, obj.getSistema_origem());
			
			int r = ps.executeUpdate();
			if(r > 0) {
				ResultSet rs = ps.getGeneratedKeys();
				if(rs.next()) {
					obj.setId_planeta(rs.getInt(1));
				}
				DB.closeResultSet(rs);
			}else throw new DBException("Nothing inserted");
			
			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeStatement(ps);
		}
		
	}

	@Override
	public void update(Planeta obj) {
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement("UPDATE Planeta "
					+ "SET nome_planeta =?, tipo = ?, temperatura = ? , sistema_origem = ? "
					+ "WHERE id_planeta = ?;");
			ps.setString(1, obj.getNome_planeta());
			ps.setString(2, obj.getTipo());
			ps.setDouble(3, obj.getTemperatura());
			ps.setString(4, obj.getSistema_origem());
			
			ps.setInt(5, obj.getId_planeta());
			ps.executeUpdate();
			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeStatement(ps);
		}
		
		
	}

	@Override
	public void deleteById(Planeta obj) {
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement("DELETE FROM Planeta WHERE id_planeta = ?;");
			
			ps.setInt(1, obj.getId_planeta());
			ps.executeUpdate();
			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeStatement(ps);
		}
		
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
