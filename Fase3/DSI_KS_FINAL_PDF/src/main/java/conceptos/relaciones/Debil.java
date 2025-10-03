package conceptos.relaciones;

import conceptos.capacidades.Capacidad;
import conceptos.seres.Criatura;
import conceptos.seres.Ser;

public class Debil extends Posesion {
	
	public Debil(Criatura sujeto, Capacidad receptor)
	{
		super(sujeto, receptor);
	}
	
	@Override
	public Ser getSujeto() 
	{
		return (Criatura)super.getSujeto();
	}
	
	public Capacidad getCapacidad()
	{
		return (Capacidad)getReceptor();
	}
	
	@Override
	public String toString() {
		return getSujeto().toString() + " Debil " + getReceptor().toString();
	}
	
	public String toLegible() {
		return(getSujeto().toString() + " es débil a la capacidad " + getCapacidad().toString());
	}
	
}
