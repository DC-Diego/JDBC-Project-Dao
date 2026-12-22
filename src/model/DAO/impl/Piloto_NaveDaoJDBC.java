package model.DAO.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException; 
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import db.DB;
import db.DBException;
import model.DAO.Piloto_NaveDao;
import model.entities.Departamento;
import model.entities.Nave;
import model.entities.Piloto;
import model.entities.Piloto_Nave;
import model.entities.Planeta;

public class Piloto_NaveDaoJDBC implements Piloto_NaveDao{
	
	private Connection conn = null;
	
	public Piloto_NaveDaoJDBC(Connection conn) {
		this.conn = conn;
	}
	
	@Override
	public void insert(Piloto_Nave obj) {
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement("INSERT INTO Piloto_Nave(id_nave, id_piloto) VALUES (?,?);");
			ps.setInt(1, obj.getId_nave().getId_nave());
			ps.setInt(2, obj.getId_piloto().getId_piloto());
			int r = ps.executeUpdate();
			if(r <= 0) {
				throw new DBException("Nothing inserted!");	
			}
			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeStatement(ps);
		}
		
		
		
		
	}

	@Override
	public void update(Piloto_Nave obj, Integer oldNave, Integer oldPiloto) {
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement("UPDATE Piloto_Nave "
					+ "SET id_nave = ?, id_piloto = ? "
					+ "WHERE id_nave = ? AND id_piloto = ?;");
			ps.setInt(1, obj.getId_nave().getId_nave());
			ps.setInt(2, obj.getId_piloto().getId_piloto());
			ps.setInt(3, oldNave);
			ps.setInt(4, oldPiloto);
			ps.executeUpdate();
			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeStatement(ps);
		}
		
		
	}

	@Override
	public void deleteById(Piloto_Nave obj) {
		PreparedStatement ps = null;
		try {
			ps = conn.prepareStatement("DELETE FROM Piloto_Nave WHERE id_nave = ? AND id_piloto = ?;");
			ps.setInt(1, obj.getId_nave().getId_nave());
			ps.setInt(2, obj.getId_piloto().getId_piloto());
			ps.executeUpdate();
			
		}catch(SQLException err) {
			err.printStackTrace();
		}finally {
			DB.closeStatement(ps);
		}
		
		
	}
	
	
	@Override
	public List<Piloto_Nave> findAll() {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement("SELECT P.*, "
				    +"D.id_dept AS 'D_id', D.nome_dept AS 'D_name', D.especialidade AS 'D_esp', "
					+"O.id_planeta AS 'O_id', O.nome_planeta AS 'O_name', O.tipo AS 'O_tipo', O.temperatura AS 'O_temp', O.sistema_origem AS 'O_syst', "
					+"L.id_planeta AS 'L_id', L.nome_planeta AS 'L_name', L.tipo AS 'L_tipo', L.temperatura AS 'L_temp', L.sistema_origem AS 'L_syst', "
				    +"N.* "
					+"FROM Piloto_Nave PN "
				    +"INNER JOIN Piloto P ON PN.id_piloto = P.id_piloto "
				    +"INNER JOIN Nave N ON PN.id_nave = N.id_nave "
					+"INNER JOIN Planeta O ON P.planeta_origem = O.id_planeta "
					+"INNER JOIN DepartamentoDePilotos D ON P.id_dept = D.id_dept "
					+"INNER JOIN Planeta L ON D.localizacao = L.id_planeta;");
			
			
			rs = ps.executeQuery();
			List<Piloto_Nave> list = new ArrayList<>();
			
			Map<Integer, Nave> mapNave = new HashMap<>();
			Map<Integer, Piloto> mapPiloto = new HashMap<>();
			
			while(rs.next()) {
				Nave nav = mapNave.get(rs.getInt("id_nave"));
				if(nav == null) {
					nav = instantiateNave(rs);
					mapNave.put(rs.getInt("id_nave"), nav);
				}
				
				Piloto p = mapPiloto.get(rs.getInt("id_piloto"));
				if(p == null) {
					Planeta P_dept = instantiatePlanetaDepartamento(rs);
					Departamento dept = instantiateDepartamento(rs, P_dept);
					Planeta planeta_piloto = instantiatePlanetaPiloto(rs);
					p = instantiatePiloto(rs, dept, planeta_piloto);

					mapPiloto.put(rs.getInt("id_piloto"), p);
				}
				
				
				Piloto_Nave pn = new Piloto_Nave();				
				pn.setId_nave(nav);
				pn.setId_piloto(p);
				list.add(pn);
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
	public List<Piloto_Nave> findByNave(Nave nave) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement("SELECT P.*, N.*, " 
					  +"D.id_dept AS 'D_id', D.nome_dept AS 'D_name', D.especialidade AS 'D_esp', "
					  +"O.id_planeta AS 'O_id', O.nome_planeta AS 'O_name', O.tipo AS 'O_tipo', O.temperatura AS 'O_temp', O.sistema_origem AS 'O_syst', "
					  +"L.id_planeta AS 'L_id', L.nome_planeta AS 'L_name', L.tipo AS 'L_tipo', L.temperatura AS 'L_temp', L.sistema_origem AS 'L_syst' "
					  +"FROM Piloto AS P, DepartamentoDePilotos AS D, Planeta AS L, Planeta AS O, Nave AS N "
					  +"WHERE P.id_dept = D.id_dept AND P.planeta_origem = O.id_planeta AND D.localizacao = L.id_planeta "
					  +"AND P.id_piloto IN (SELECT id_piloto FROM Piloto_nave WHERE id_nave = ?) AND N.id_nave = ?;");
			
			
			ps.setInt(1, nave.getId_nave());
			ps.setInt(2, nave.getId_nave());
			rs = ps.executeQuery();
			List<Piloto_Nave> list = new ArrayList<>();
			
			Map<Integer, Nave> map = new HashMap<>();
			
			while(rs.next()) {
				Nave nav = map.get(rs.getInt("id_nave"));
				if(nav == null) {
					nav = instantiateNave(rs);
					map.put(rs.getInt("id_nave"), nav);
				}
				Piloto_Nave pn = new Piloto_Nave();				
				pn.setId_nave(nav);
				
				Planeta P_dept = instantiatePlanetaDepartamento(rs);
				Departamento dept = instantiateDepartamento(rs, P_dept);
				Planeta planeta_piloto = instantiatePlanetaPiloto(rs);
				Piloto piloto = instantiatePiloto(rs, dept, planeta_piloto);
				pn.setId_piloto(piloto);
				list.add(pn);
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
	public List<Piloto_Nave> findByPiloto(Piloto piloto) {
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			ps = conn.prepareStatement("SELECT P.*, N.*, "
					  +"D.id_dept AS 'D_id', D.nome_dept AS 'D_name', D.especialidade AS 'D_esp', "
					  +"O.id_planeta AS 'O_id', O.nome_planeta AS 'O_name', O.tipo AS 'O_tipo', O.temperatura AS 'O_temp', O.sistema_origem AS 'O_syst', "
					  +"L.id_planeta AS 'L_id', L.nome_planeta AS 'L_name', L.tipo AS 'L_tipo', L.temperatura AS 'L_temp', L.sistema_origem AS 'L_syst' "
					  +"FROM Piloto AS P, DepartamentoDePilotos AS D, Planeta AS L, Planeta AS O, Nave AS N "
					  +"WHERE P.id_dept = D.id_dept AND P.planeta_origem = O.id_planeta AND D.localizacao = L.id_planeta "
					  +"AND N.id_nave IN (SELECT id_nave FROM Piloto_nave WHERE id_piloto = ?) AND P.id_piloto = ?;");
			ps.setInt(1, piloto.getId_piloto());
			ps.setInt(2, piloto.getId_piloto());
			rs = ps.executeQuery();
			List<Piloto_Nave> list = new ArrayList<>();
			Map<Integer, Piloto> map = new HashMap<>();
			
			while(rs.next()) {
				Piloto p = map.get(rs.getInt("id_piloto"));
				if(p == null) {
					Planeta P_dept = instantiatePlanetaDepartamento(rs);
					Departamento dept = instantiateDepartamento(rs, P_dept);
					Planeta planeta_piloto = instantiatePlanetaPiloto(rs);
					p = instantiatePiloto(rs, dept, planeta_piloto);

					map.put(rs.getInt("id_piloto"), p);
				}
				Piloto_Nave pn = new Piloto_Nave();
				pn.setId_piloto(p);
				pn.setId_nave(instantiateNave(rs));
				list.add(pn);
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

	
	public static Nave instantiateNave(ResultSet rs) throws SQLException {
		Nave nave = new Nave();
		nave.setId_nave(rs.getInt("id_nave"));
		nave.setNome_nave(rs.getString("nome_nave"));
		nave.setTipo_nave(rs.getString("tipo_nave"));
		nave.setVelocidade_nave(rs.getDouble("velocidade_nave"));
		return nave;
		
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
