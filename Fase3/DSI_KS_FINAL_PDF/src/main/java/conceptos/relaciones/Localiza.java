package conceptos.relaciones;

import conceptos.seres.Ser;

public class Localiza extends Accion {
	
	public Localiza(Ser sujeto, Ser receptor)
	{
		super(sujeto, receptor);
	}
	
	@Override
	public String toString() {
		return getSujeto() + " Localiza " + getReceptor();
	}
	
	public String toLegible() {
		return(getSujeto().toString() + " tiene localizado/a a " + getReceptor().toString());
	}
	
}
