package conceptos.relaciones;

import conceptos.seres.Dios;
import conceptos.seres.Mortal;

public class Favorece extends Personal {

	public Favorece(Dios sujeto, Mortal receptor)
	{
		super(sujeto, receptor);
	}
	
	@Override
	public String toString() 
	{
		return(getSujeto().toString() + " Favorece " + getReceptor().toString());
	}
	
	public String toLegible() {
		return(getSujeto().toString() + " le otorga su favor a " + getReceptor().toString());
	}
}
