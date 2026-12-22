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
import model.DAO.PilotoDao;
import model.entities.Departamento;
import model.entities.Piloto;
import model.entities.Planeta;

public class PilotoDaoJDBC implements PilotoDao{

	private Connection conn = null;
	
	public PilotoDaoJDBC(Connection conn) {
		this.conn = conn;
		
	}
	
	
	@Override
	public void insert(Piloto obj) {
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement("INSERT INTO Piloto(nome_piloto, planeta_origem, especie, id_dept, "
					+ "patente, horas_voo, Salario) VALUES(?,?,?,?,?,?,?);", Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, obj.getNome_piloto());
			ps.setInt(2, obj.getPlaneta_origem().getId_planeta());
			ps.setString(3, obj.getEspecie());
			ps.setInt(4, obj.getdepartamento().getId_dept());
			ps.setString(5, obj.getPatente());
			ps.setInt(6, obj.getHoras_voo());
			ps.setDouble(7, obj.getSalario());
			
			int r = ps.executeUpdate();
			if(r > 0) {
				ResultSet rs = ps.getGeneratedKeys();
				if(rs.next()) {
					obj.setId_piloto(rs.getInt(1));
				}
				DB.closeResultSet(rs);
			}else throw new DBException("Nothing inserted!");
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeStatement(ps);
		}
		
		
		
	}

	@Override
	public void update(Piloto obj) {
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement("UPDATE Piloto "
					+ "SET nome_piloto = ?, planeta_origem = ?, especie = ?, id_dept = ?, "
					+ "patente = ?, horas_voo = ?, Salario = ? "
					+ "WHERE id_piloto = ?;");
			ps.setString(1, obj.getNome_piloto());
			ps.setInt(2, obj.getPlaneta_origem().getId_planeta());
			ps.setString(3, obj.getEspecie());
			ps.setInt(4, obj.getdepartamento().getId_dept());
			ps.setString(5, obj.getPatente());
			ps.setInt(6, obj.getHoras_voo());
			ps.setDouble(7, obj.getSalario());
			
			ps.setInt(8, obj.getId_piloto());
			
			ps.executeUpdate();
			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeStatement(ps);
		}
		
	}

	@Override
	public void deleteById(Piloto obj) {
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement("DELETE FROM Piloto WHERE id_piloto = ?;");
			ps.setInt(1, obj.getId_piloto());
			
			ps.executeUpdate();
			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeStatement(ps);
		}
		
	}

	@Override
	public Piloto findById(Integer id) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(
					"SELECT P.*, "
					+"D.id_dept AS 'D_id', D.nome_dept AS 'D_name', D.especialidade AS 'D_esp', " 
					+"O.id_planeta AS 'O_id', O.nome_planeta AS 'O_name', O.tipo AS 'O_tipo', O.temperatura AS 'O_temp', O.sistema_origem AS 'O_syst', "
					+"L.id_planeta AS 'L_id', L.nome_planeta AS 'L_name', L.tipo AS 'L_tipo', L.temperatura AS 'L_temp', L.sistema_origem AS 'L_syst' "
					+"FROM Piloto AS P, DepartamentoDePilotos AS D, Planeta AS L, Planeta AS O "
					+"WHERE P.id_dept = D.id_dept AND P.planeta_origem = L.id_planeta AND D.localizacao = O.id_planeta "
					+"AND P.id_piloto = ?;");
			ps.setInt(1, id);
			rs = ps.executeQuery();
			if(rs.next()) {
				Planeta P_dept = instantiatePlanetaDepartamento(rs);
				Departamento dept = instantiateDepartamento(rs, P_dept);
				Planeta planeta_piloto = instantiatePlanetaPiloto(rs);
				
				Piloto piloto = instantiatePiloto(rs, dept, planeta_piloto);
				return piloto;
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

	public List<Piloto> findByPlaneta(Planeta pl){
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(
					"SELECT P.*, "
					+"D.id_dept AS 'D_id', D.nome_dept AS 'D_name', D.especialidade AS 'D_esp', " 
					+"O.id_planeta AS 'O_id', O.nome_planeta AS 'O_name', O.tipo AS 'O_tipo', O.temperatura AS 'O_temp', O.sistema_origem AS 'O_syst', "
					+"L.id_planeta AS 'L_id', L.nome_planeta AS 'L_name', L.tipo AS 'L_tipo', L.temperatura AS 'L_temp', L.sistema_origem AS 'L_syst' "
					+"FROM Piloto AS P, DepartamentoDePilotos AS D, Planeta AS L, Planeta AS O "
					+"WHERE P.id_dept = D.id_dept AND P.planeta_origem = L.id_planeta AND D.localizacao = O.id_planeta AND L.id_planeta = ? ORDER BY P.id_piloto;");
			ps.setInt(1, pl.getId_planeta());
			rs = ps.executeQuery();
			Map<Integer, Planeta> map = new HashMap<>();
			List<Piloto> list = new ArrayList<>();
			while(rs.next()) {
				Planeta planeta_piloto = map.get(rs.getInt("L_id"));
				if(planeta_piloto == null) {
					planeta_piloto = instantiatePlanetaPiloto(rs);
					map.put(rs.getInt("L_id"), planeta_piloto);
				}
				
				
				Planeta P_dept = instantiatePlanetaDepartamento(rs);
				Departamento dept = instantiateDepartamento(rs, P_dept);
				
				Piloto piloto = instantiatePiloto(rs, dept, planeta_piloto);
				list.add(piloto);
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
	
	

	public List<Piloto> findByDepartamento(Departamento dp) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(
					"SELECT P.*, "
					+"D.id_dept AS 'D_id', D.nome_dept AS 'D_name', D.especialidade AS 'D_esp', " 
					+"O.id_planeta AS 'O_id', O.nome_planeta AS 'O_name', O.tipo AS 'O_tipo', O.temperatura AS 'O_temp', O.sistema_origem AS 'O_syst', "
					+"L.id_planeta AS 'L_id', L.nome_planeta AS 'L_name', L.tipo AS 'L_tipo', L.temperatura AS 'L_temp', L.sistema_origem AS 'L_syst' "
					+"FROM Piloto AS P, DepartamentoDePilotos AS D, Planeta AS L, Planeta AS O "
					+"WHERE P.id_dept = D.id_dept AND P.planeta_origem = L.id_planeta AND D.localizacao = O.id_planeta AND D.id_dept = ? ORDER BY P.id_piloto;");
			ps.setInt(1, dp.getId_dept());
			rs = ps.executeQuery();
			Map<Integer, Departamento> map = new HashMap<>();
			List<Piloto> list = new ArrayList<>();
			while(rs.next()) {
				Departamento dept = map.get(rs.getInt("D_id"));
				if(dept == null) {				
					Planeta P_dept = instantiatePlanetaDepartamento(rs);
					dept = instantiateDepartamento(rs, P_dept);
					map.put(rs.getInt("D_id"), dept);
				}
				Planeta planeta_piloto = instantiatePlanetaPiloto(rs);
				
				Piloto piloto = instantiatePiloto(rs, dept, planeta_piloto);
				list.add(piloto);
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
	public List<Piloto> findAll() {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement(
					"SELECT P.*, "
					+"D.id_dept AS 'D_id', D.nome_dept AS 'D_name', D.especialidade AS 'D_esp', " 
					+"O.id_planeta AS 'O_id', O.nome_planeta AS 'O_name', O.tipo AS 'O_tipo', O.temperatura AS 'O_temp', O.sistema_origem AS 'O_syst', "
					+"L.id_planeta AS 'L_id', L.nome_planeta AS 'L_name', L.tipo AS 'L_tipo', L.temperatura AS 'L_temp', L.sistema_origem AS 'L_syst' "
					+"FROM Piloto AS P, DepartamentoDePilotos AS D, Planeta AS L, Planeta AS O "
					+"WHERE P.id_dept = D.id_dept AND P.planeta_origem = L.id_planeta AND D.localizacao = O.id_planeta ORDER BY P.id_piloto;");
			rs = ps.executeQuery();
			List<Piloto> list = new ArrayList<>();
			while(rs.next()) {
				Planeta P_dept = instantiatePlanetaDepartamento(rs);
				Departamento dept = instantiateDepartamento(rs, P_dept);
				Planeta planeta_piloto = instantiatePlanetaPiloto(rs);
				
				Piloto piloto = instantiatePiloto(rs, dept, planeta_piloto);
				list.add(piloto);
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
		dept.setId_dept(rs.getInt("D_id"));
		dept.setNome_dept(rs.getString("D_name"));
		dept.setEspecialidade(rs.getString("D_esp"));
		dept.setLocalizacao(planeta);
		return dept;
	}

	
	private Planeta instantiatePlanetaDepartamento(ResultSet rs) throws SQLException {
		Planeta planeta = new Planeta(); 
		planeta.setId_planeta(rs.getInt("L_id"));
		planeta.setNome_planeta(rs.getString("L_name"));
		planeta.setTemperatura(rs.getDouble("L_temp"));
		planeta.setTipo(rs.getString("L_tipo"));
		planeta.setSistema_origem(rs.getString("L_syst"));

		return planeta;
	}
	
	private Planeta instantiatePlanetaPiloto(ResultSet rs) throws SQLException {
		Planeta planeta = new Planeta();
		planeta.setId_planeta(rs.getInt("O_id"));
		planeta.setNome_planeta(rs.getString("O_name"));
		planeta.setTemperatura(rs.getDouble("O_temp"));
		planeta.setTipo(rs.getString("O_tipo"));
		planeta.setSistema_origem(rs.getString("O_syst"));

		return planeta;
	}
	
	private Piloto instantiatePiloto(ResultSet rs, Departamento dept, Planeta planeta_piloto) throws SQLException{
		Piloto piloto = new Piloto();
		piloto.setId_piloto(rs.getInt("id_piloto"));
		piloto.setNome_piloto(rs.getString("nome_piloto"));
		piloto.setPlaneta_origem(planeta_piloto);
		piloto.setEspecie(rs.getString("especie"));
		piloto.setdepartamento(dept);
		piloto.setPatente(rs.getString("patente"));
		piloto.setHoras_voo(rs.getInt("horas_voo"));
		piloto.setSalario(rs.getDouble("Salario"));

		
		return piloto;
	}

	

}
