package conceptos.relaciones.de_localizacion;

import conceptos.localizaciones.Localizacion;
import conceptos.seres.Ser;

public class Conoce extends RelacionLocalizacion {
	
	public Conoce(Ser ser, Localizacion lugar)
	{
		super(ser, lugar);
	}
		
	@Override
	public String toString() {
		return getSujeto().toString() + " Conoce " + getLugar().toString();
	}
	
	public String toLegible() {
		return getSujeto().toString() + " conoce el lugar " + getLugar().toString();
	}
	
}
