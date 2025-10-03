package conceptos.seres;

import conceptos.localizaciones.Localizacion;

public class Heroe extends Mortal {
	
	public Heroe(String nombre)
	{
		super(nombre);
	}
	
	public Heroe(String nombre, Localizacion localizacion)
	{
		super(nombre, localizacion);
	}
}
