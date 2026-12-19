package model.DAO.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import db.DB;
import model.DAO.Piloto_NaveDao;
import model.entities.Piloto_Nave;

public class Piloto_NaveDaoJDBC implements Piloto_NaveDao{
	
	private Connection conn = null;
	
	public Piloto_NaveDaoJDBC(Connection conn) {
		this.conn = conn;
	}
	
	@Override
	public void insert(Piloto_Nave obj) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void update(Piloto_Nave obj) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteById(Piloto_Nave obj) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Piloto_Nave findById(Integer id) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement("");
			ps.setInt(1, id);
			rs = ps.executeQuery();
			
			
			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeResultSet(rs);
			DB.closeStatement(ps);
		}
		
		
		
		return null;
	}

	@Override
	public List<Piloto_Nave> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

	
}
