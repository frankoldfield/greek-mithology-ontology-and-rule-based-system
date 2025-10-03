package conceptos.relaciones;

import conceptos.capacidades.Capacidad;
import conceptos.localizaciones.Localizacion;

public class NecesarioParaIr extends Posesion {
	
	public NecesarioParaIr(Localizacion lugar, Capacidad capacidad)
	{
		super(lugar, capacidad);
	}

	public Localizacion getLugar() {
		return (Localizacion)super.getSujeto(); 
	}

	public Capacidad getCapacidad() {
		return (Capacidad)super.getReceptor();
	}
	
	@Override
	public String toString()
	{
		return "Para ir a " + getLugar().toString() + " NecesarioParaIr " + getCapacidad().toString();
	}
	
	public String toLegible()
	{
		return "Para ir a " + getLugar().toString() + " es necesaria la capacidad " + getCapacidad().toString();
	}
	
}
