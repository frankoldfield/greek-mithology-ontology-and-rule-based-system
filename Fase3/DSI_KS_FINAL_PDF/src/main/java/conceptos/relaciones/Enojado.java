package conceptos.relaciones;

import conceptos.seres.Ser;

public class Enojado extends Personal {

	public Enojado(Ser sujeto, Ser receptor)
	{
		super(sujeto, receptor);
	}
	
	@Override
	public String toString() 
	{
		return(getSujeto().toString() + " Enojado " + getReceptor().toString());
	}
	
	public String toLegible() {
		return(getSujeto().toString() + " está enojado con " + getReceptor().toString());
	}
	
}
