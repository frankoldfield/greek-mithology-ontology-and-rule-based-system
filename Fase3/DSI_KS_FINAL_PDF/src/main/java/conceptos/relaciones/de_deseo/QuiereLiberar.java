package conceptos.relaciones.de_deseo;

import conceptos.seres.Ser;

public class QuiereLiberar extends Quiere {

	public QuiereLiberar(Ser ser, Ser otro)
	{
		super(ser, otro);
	}
	
	public QuiereLiberar(Ser ser, Object deseo, Quiere porque)
	{
		super(ser, deseo, porque);
	}
	
	@Override
	public Ser getReceptor() {
		return (Ser)super.getReceptor();
	}
	
	@Override
	public String toString() 
	{
		return getSujeto().toString() + " QuiereLiberar " + getReceptor().toString();
	}
	
	public String toLegible() 
	{
		return getSujeto().toString() + " quiere liberar a " + getReceptor().toString();
	}
}
