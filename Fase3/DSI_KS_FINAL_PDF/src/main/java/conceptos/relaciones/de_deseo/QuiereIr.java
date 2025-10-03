package conceptos.relaciones.de_deseo;

import conceptos.localizaciones.Localizacion;
import conceptos.seres.Ser;

public class QuiereIr extends Quiere {

	public QuiereIr(Ser ser, Localizacion localizacion)
	{
		super(ser, localizacion);
	}
	
	public QuiereIr(Ser ser, Object deseo, Quiere porque)
	{
		super(ser, deseo, porque);
	}
	
	public Localizacion getLugar()
	{
		return (Localizacion)super.getReceptor();
	}
	
	@Override
	public String toString() {
		return getSujeto().toString() + " QuiereIr " + getLugar().toString();
	}
	
	public String toLegible() {
		return getSujeto().toString() + " quiere ir a " + getLugar().toString();
	}
	
}
