package conceptos.relaciones;

import conceptos.seres.Ser;

public class Padre extends Personal {

	public Padre(Ser sujeto, Ser receptor)
	{
		super(sujeto, receptor);
	}
	
	@Override
	public String toString() {
		return getSujeto().toString() + " Padre " + getReceptor().toString();
	}
	
	public String toLegible() {
		return(getSujeto().toString() + " es un progenitor de " + getReceptor().toString());
	}
}
