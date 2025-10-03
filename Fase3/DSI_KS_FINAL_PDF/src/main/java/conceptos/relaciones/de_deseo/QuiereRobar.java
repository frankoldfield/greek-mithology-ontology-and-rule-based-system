package conceptos.relaciones.de_deseo;

import conceptos.seres.Ser;

public class QuiereRobar extends Quiere {

	public QuiereRobar(Ser ser, Ser robado)
	{
		super(ser, robado);
	}
	
	public QuiereRobar(Ser ser, Object deseo, Quiere porque)
	{
		super(ser, deseo, porque);
	}
	
	public Ser getReceptor()
	{
		return (Ser)super.getReceptor();
	}
	
	@Override
	public String toString() 
	{
		return getSujeto().toString() + " QuiereRobar " + getReceptor().toString();
	}
	
	public String toLegible() 
	{
		return getSujeto().toString() + " quiere robarle a " + getReceptor().toString();
	}
	
}
