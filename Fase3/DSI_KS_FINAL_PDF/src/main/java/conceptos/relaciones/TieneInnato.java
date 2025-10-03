package conceptos.relaciones;

import conceptos.capacidades.Capacidad;
import conceptos.objetos.Objeto;
import conceptos.seres.Ser;

public class TieneInnato extends Posesion {
	
	public TieneInnato(Ser sujeto, Capacidad receptor)
	{
		super(sujeto, receptor);
	}
	
	@Override
	public Ser getSujeto() 
	{
		Object sujeto = super.getSujeto();
		if(!(sujeto instanceof Ser)) return null;
		return (Ser) sujeto;
	}
	
	public Capacidad getCapacidad()
	{
		return (Capacidad)super.getReceptor();
	}
	
	@Override
	public String toString() 
	{
		return getSujeto().toString() + " Innato " + getReceptor().toString(); 
	}
	
	public String toLegible() {
		return getSujeto().toString() + " tiene la capacidad innata " + getReceptor().toString();
	}
	
}
