package conceptos.seres;

import conceptos.localizaciones.Localizacion;

public class CriaturaMitologica extends Criatura {
	
	public CriaturaMitologica(String nombre, TipoCriatura tipo)
	{
		super(nombre, tipo);
	}
	
	public CriaturaMitologica(String nombre, TipoCriatura tipo, Localizacion localizacion)
	{
		super(nombre, tipo, localizacion);
	}
	
}
