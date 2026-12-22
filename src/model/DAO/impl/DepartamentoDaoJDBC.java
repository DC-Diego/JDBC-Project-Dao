package model.DAO.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import db.DB;
import db.DBException;
import model.DAO.DepartamentoDao;
import model.entities.Departamento;
import model.entities.Planeta;

public class DepartamentoDaoJDBC implements DepartamentoDao{


	
	private Connection conn = null;
	
	public DepartamentoDaoJDBC(Connection conn) {
		this.conn = conn;
		
	}
	
	
	@Override
	public void insert(Departamento obj) {
		PreparedStatement ps = null;
		try{
			ps = conn.prepareStatement("INSERT INTO DepartamentoDePilotos(nome_dept, localizacao, especialidade) "
					+ "VALUES (?,?,?);", Statement.RETURN_GENERATED_KEYS);
			
			ps.setString(1, obj.getNome_dept());
			ps.setInt(2, obj.getLocalizacao().getId_planeta());
			ps.setString(3, obj.getEspecialidade());
			
			int r = ps.executeUpdate();
			if(r > 0) {
				ResultSet rs = ps.getGeneratedKeys();
				if(rs.next()) {
					obj.setId_dept(rs.getInt(1));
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
	public void update(Departamento obj) {
		PreparedStatement ps = null;
		try{
			ps = conn.prepareStatement("UPDATE DepartamentoDePilotos "
					+ "SET nome_dept = ?, localizacao = ?, especialidade = ? "
					+ "WHERE id_dept = ?;");
			
			ps.setString(1, obj.getNome_dept());
			ps.setInt(2, obj.getLocalizacao().getId_planeta());
			ps.setString(3, obj.getEspecialidade());
			ps.setInt(4, obj.getId_dept());
			
			ps.executeUpdate();
			
			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeStatement(ps);
		}
		
	}

	@Override
	public void deleteById(Departamento obj) {
		PreparedStatement ps = null;
		try{
			ps = conn.prepareStatement("DELETE FROM DepartamentoDePilotos WHERE id_dept = ?;");
			
			ps.setInt(1, obj.getId_dept());
			
			ps.executeUpdate();
			
			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeStatement(ps);
		}
		
	}

	@Override
	public Departamento findById(Integer id) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement("SELECT * FROM DepartamentoDePilotos, Planeta "
					+"WHERE id_dept = ? AND localizacao = id_planeta;");
			
			ps.setInt(1, id);
			rs = ps.executeQuery();
			if(rs.next()) {
				Planeta planeta = instantiatePlaneta(rs);								
				Departamento dept = instantiateDepartamento(rs, planeta);
				
				return dept;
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
	public List<Departamento> findByPlaneta(Planeta location){
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement("SELECT * FROM DepartamentoDePilotos, Planeta WHERE localizacao = ? AND id_planeta = ?;");
			ps.setInt(1,location.getId_planeta());
			ps.setInt(2,location.getId_planeta());
			rs = ps.executeQuery();
			
			List<Departamento> list = new ArrayList<>();
			Map<Integer, Planeta> map = new HashMap<>();
			while(rs.next()) {
				Planeta pl = map.get(rs.getInt("id_planeta"));
				if(pl == null) {
					pl = instantiatePlaneta(rs);
					map.put(rs.getInt("id_planeta"), pl);
				}
				Departamento dp = instantiateDepartamento(rs,pl);
				list.add(dp);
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


	@Override
	public List<Departamento> findAll() {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement("SELECT * FROM DepartamentoDePilotos, Planeta "
					+"WHERE localizacao = id_planeta;");
			
			rs = ps.executeQuery();
			List<Departamento> list = new ArrayList<>();
			while(rs.next()) {
				Planeta planeta = instantiatePlaneta(rs);								
				Departamento dept = instantiateDepartamento(rs, planeta);
				list.add(dept);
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
	
	private Departamento instantiateDepartamento(ResultSet rs, Planeta planeta) throws SQLException {
		Departamento dept = new Departamento();
		dept.setId_dept(rs.getInt("id_dept"));
		dept.setNome_dept(rs.getString("nome_dept"));
		dept.setEspecialidade(rs.getString("especialidade"));
		dept.setLocalizacao(planeta);
		return dept;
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

	
}
