package model.entities;

import java.io.Serializable;
import java.util.Objects;

public class Piloto_Nave implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Nave id_nave;
	private Piloto id_piloto;
	
	
	public Piloto_Nave() {}
	
	public Piloto_Nave(Nave id_nave, Piloto id_piloto) {
		this.id_nave = id_nave;
		this.id_piloto = id_piloto;
	}

	public Nave getId_nave() {
		return id_nave;
	}

	public void setId_nave(Nave id_nave) {
		this.id_nave = id_nave;
	}

	public Piloto getId_piloto() {
		return id_piloto;
	}

	public void setId_piloto(Piloto id_piloto) {
		this.id_piloto = id_piloto;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(id_nave, id_piloto);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Piloto_Nave other = (Piloto_Nave) obj;
		return Objects.equals(id_nave, other.id_nave) && Objects.equals(id_piloto, other.id_piloto);
	}

	@Override
	public String toString() {
		return "Piloto_Nave Nave: " + id_nave + ", Piloto: " + id_piloto + "";
	}

	
	
}
