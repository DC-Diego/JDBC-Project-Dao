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
import model.DAO.NaveDao;
import model.entities.Nave;

public class NaveDaoJDBC implements NaveDao{
	
	private Connection conn = null;
	
	public NaveDaoJDBC(Connection conn) {
		this.conn = conn;
		
	}
	@Override
	public void insert(Nave obj) {
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement("INSERT INTO Nave(nome_nave, tipo_nave, velocidade_nave) VALUES (?,?,?);", Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, obj.getNome_nave());
			ps.setString(2, obj.getTipo_nave());
			ps.setDouble(3, obj.getVelocidade_nave());
			
			int r = ps.executeUpdate();
			if(r > 0) {
				ResultSet rs = ps.getGeneratedKeys();
				if(rs.next()) {
					obj.setId_nave(rs.getInt(1));
					DB.closeResultSet(rs);
				}
				
			}else throw new DBException("Nothing inserted");
			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeStatement(ps);
		}
		
		
		
		
	}

	@Override
	public void update(Nave obj) {
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement("UPDATE Nave "
					+ "SET nome_nave = ?, tipo_nave = ?, velocidade_nave = ? "
					+ "WHERE id_nave = ?;");
			ps.setString(1, obj.getNome_nave());
			ps.setString(2, obj.getTipo_nave());
			ps.setDouble(3, obj.getVelocidade_nave());
			ps.setInt(4, obj.getId_nave());
			
			ps.executeUpdate();
			
			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeStatement(ps);
		}
		
		
	}

	@Override
	public void deleteById(Nave obj) {
		PreparedStatement ps = null;
		try{
			ps = conn.prepareStatement("DELETE FROM Nave WHERE id_nave = ?;");
			
			ps.setInt(1, obj.getId_nave());
			
			ps.executeUpdate();
			
			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeStatement(ps);
		}
		
	}

	@Override
	public Nave findById(Integer id) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement("SELECT * FROM Nave WHERE id_nave = ?;");
			ps.setInt(1,  id);
			rs = ps.executeQuery();
			
			if(rs.next()) {
				Nave nave = instantiateNave(rs);
				return nave;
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
	

	@Override
	public List<Nave> findAll() {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement("SELECT * FROM Nave;");
			rs = ps.executeQuery();
			
			List<Nave> list = new ArrayList<>();
			while(rs.next()) {
				Nave nave = instantiateNave(rs);
				list.add(nave);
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

	
	public Nave instantiateNave(ResultSet rs) throws SQLException{
		Nave nave = new Nave();
		nave.setId_nave(rs.getInt("id_nave"));
		nave.setNome_nave(rs.getString("nome_nave"));
		nave.setTipo_nave(rs.getString("tipo_nave"));
		nave.setVelocidade_nave(rs.getDouble("velocidade_nave"));
		
		return nave;
		
	}
	
	
}
