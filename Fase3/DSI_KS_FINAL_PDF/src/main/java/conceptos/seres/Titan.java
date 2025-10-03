package conceptos.seres;

import conceptos.localizaciones.Localizacion;

public class Titan extends Dios {
	
	public Titan(String nombre) {
		super(nombre);
	}
	
	public Titan(String nombre, Localizacion localizacion)
	{
		super(nombre, localizacion);
	}
	
	public String toString() {
		return "Titan "+this.getNombre();
	}
	
}
