package conceptos.seres;

import conceptos.localizaciones.Localizacion;

public class CriaturaNormal extends Criatura {
	
	public CriaturaNormal(String nombre, TipoCriatura tipo)
	{
		super(nombre, tipo);
	}
	
	public CriaturaNormal(String nombre, TipoCriatura tipo, Localizacion localizacion)
	{
		super(nombre, tipo, localizacion);
	}
	
}
