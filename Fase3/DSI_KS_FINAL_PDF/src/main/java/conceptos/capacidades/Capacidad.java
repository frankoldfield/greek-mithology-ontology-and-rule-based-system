package conceptos.capacidades;

import java.util.Objects;

public class Capacidad {
	String nombre;
	
	public Capacidad(String nombre)
	{
		this.nombre = nombre;
	}
		
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	@Override
	public String toString() 
	{
		return nombre;
	}

	@Override
	public int hashCode() {
		return Objects.hash(nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Capacidad other = (Capacidad) obj;
		return Objects.equals(nombre, other.nombre);
	}
	
	
}
