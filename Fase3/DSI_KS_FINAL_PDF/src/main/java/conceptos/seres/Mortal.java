package conceptos.seres;

import conceptos.localizaciones.Localizacion;

public abstract class Mortal extends Ser {

	public Mortal(String nombre)
	{
		super(nombre);
	}	
	
	public Mortal(String nombre, Localizacion localizacion)
	{
		super(nombre, localizacion);
	}
}
