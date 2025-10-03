package conceptos.relaciones.de_localizacion;

import conceptos.localizaciones.Localizacion;
import conceptos.relaciones.Relacion;
import conceptos.seres.Ser;

public abstract class RelacionLocalizacion extends Relacion {
	
	public RelacionLocalizacion(Ser ser, Localizacion localizacion)
	{
		super(ser, localizacion);
	}

	public Localizacion getLugar() {
		return (Localizacion)super.getReceptor();
	}
	
	@Override
	public Ser getSujeto() {
		return (Ser)super.getSujeto();
	}
}
