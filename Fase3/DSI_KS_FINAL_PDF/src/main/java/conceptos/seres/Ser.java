package conceptos.seres;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

import conceptos.localizaciones.Localizacion;
import conceptos.objetos.Objeto;

public abstract class Ser {
	private final String nombre;
	private boolean muerto;
	private Localizacion hogar;
	
	public Ser(String nombre, Localizacion localizacion)
	{
		this.nombre = nombre;
		this.hogar = localizacion;
		muerto = false;
	}
	
	public Ser(String nombre)
	{
		this(nombre, new Localizacion("Hogar" + nombre));		
	}
		
	public Localizacion getHogar() {
		return hogar;
	}

	public void setHogar(Localizacion localizacion) {
		this.hogar = localizacion;
	}

	public boolean isMuerto() {
		return muerto;
	}

	public void setMuerto(boolean muerto) {
		this.muerto = muerto;
	}

	public String getNombre() {
		return nombre;
	}
	
	@Override
	public String toString() {
		return nombre;
	}

	@Override
	public int hashCode() {
		return Objects.hash(hogar, nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Ser other = (Ser) obj;
		return Objects.equals(hogar, other.hogar) && Objects.equals(nombre, other.nombre);
	}
		
}
