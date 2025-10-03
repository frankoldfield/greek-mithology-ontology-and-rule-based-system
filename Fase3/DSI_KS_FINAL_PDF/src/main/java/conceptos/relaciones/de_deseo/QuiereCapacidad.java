package conceptos.relaciones.de_deseo;

import conceptos.capacidades.Capacidad;
import conceptos.seres.Ser;

public class QuiereCapacidad extends Quiere {
	
	public QuiereCapacidad(Ser ser, Capacidad capacidad)
	{
		super(ser, capacidad);
	}
	
	public QuiereCapacidad(Ser ser, Object deseo, Quiere porque)
	{
		super(ser, deseo, porque);
	}
	
	public Capacidad getCapacidad()
	{
		return (Capacidad)super.getReceptor();
	}
	
	@Override
	public String toString() 
	{
		return getSujeto().toString() + " QuiereCapacidad " + getCapacidad().toString();
	}
	
	public String toLegible() 
	{
		return getSujeto().toString() + " quiere obtener la capacidad " + getCapacidad().toString();
	}
	
}
