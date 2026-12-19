package model.DAO.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import db.DB;
import model.DAO.NaveDao;
import model.entities.Nave;

public class NaveDaoJDBC implements NaveDao{
	
	private Connection conn = null;
	
	public NaveDaoJDBC(Connection conn) {
		this.conn = conn;
		
	}
	@Override
	public void insert(Nave obj) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void update(Nave obj) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteById(Nave obj) {
		// TODO Auto-generated method stub
		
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
