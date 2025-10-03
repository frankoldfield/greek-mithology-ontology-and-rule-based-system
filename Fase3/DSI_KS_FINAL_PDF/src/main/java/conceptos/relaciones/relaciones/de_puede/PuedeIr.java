package conceptos.relaciones.relaciones.de_puede;

import conceptos.localizaciones.Localizacion;
import conceptos.relaciones.de_localizacion.RelacionLocalizacion;
import conceptos.seres.Ser;

public class PuedeIr extends Puede {
	
	public PuedeIr(Ser ser, Localizacion localizacion)
	{
		super(ser, localizacion);
	}
	
	public Localizacion getLugar()
	{
		return (Localizacion)super.getReceptor();
	}
	
	@Override
	public String toString() 
	{
		return getSujeto().toString() + " PuedeIr " + getLugar().toString();
	}	
	
	public String toLegible() 
	{
		return getSujeto().toString() + " puede ir a " + getLugar().toString();
	}
	
}
