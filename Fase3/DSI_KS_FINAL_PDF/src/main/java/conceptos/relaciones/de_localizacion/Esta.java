package conceptos.relaciones.de_localizacion;

import conceptos.localizaciones.Localizacion;
import conceptos.seres.Ser;

public class Esta extends RelacionLocalizacion {

	public Esta(Ser ser, Localizacion localizacion)
	{
		super(ser, localizacion);
	}
	
	@Override
	public String toString() 
	{
		return getSujeto().toString() + " Esta " + getLugar().toString();
	}
	
	public String toLegible() 
	{
		return getSujeto().toString() + " está en " + getLugar().toString();
	}
	
}
