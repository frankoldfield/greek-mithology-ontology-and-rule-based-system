package conceptos.relaciones;

import java.util.Objects;

import conceptos.seres.Ser;

public class Libera extends Accion {
	
	public Libera(Ser sujeto, Ser receptor)
	{
		super(sujeto, receptor);
	}

	@Override
	public String toString() 
	{
		return(getSujeto().toString() + " Libera " + getReceptor().toString());
	}
	
	public String toLegible() {
		return(getSujeto().toString() + " ha liberado a " + getReceptor().toString());
	}
}
