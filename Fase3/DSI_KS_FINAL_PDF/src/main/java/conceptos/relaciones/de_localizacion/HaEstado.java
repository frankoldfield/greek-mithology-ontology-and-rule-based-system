package conceptos.relaciones.de_localizacion;

import conceptos.localizaciones.Localizacion;
import conceptos.seres.Ser;

public class HaEstado extends RelacionLocalizacion {
	
	public HaEstado(Ser ser, Localizacion localizacion)
	{
		super(ser, localizacion);
	}
	
	@Override
	public String toString() 
	{
		return getSujeto().toString() + " HaEstadoEn " + getLugar().toString();
	}
	
	public String toLegible() 
	{
		return getSujeto().toString() + " ha estado previamente en " + getLugar().toString();
	}
	
}
