package conceptos.relaciones.relaciones.de_puede;

import conceptos.relaciones.Relacion;
import conceptos.seres.Ser;

public abstract class Puede extends Relacion {

	public Puede(Ser ser, Object otro)
	{
		super(ser, otro);
	}
	
	@Override
	public Ser getSujeto() {
		// TODO Auto-generated method stub
		return (Ser)super.getSujeto();
	}
	
}
