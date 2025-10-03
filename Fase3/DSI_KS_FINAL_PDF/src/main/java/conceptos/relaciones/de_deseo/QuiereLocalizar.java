package conceptos.relaciones.de_deseo;

import conceptos.seres.Ser;

public class QuiereLocalizar extends Quiere {
	
	public QuiereLocalizar(Ser ser1, Ser ser2)
	{
		super(ser1, ser2);
	}
	
	public QuiereLocalizar(Ser ser, Object deseo, Quiere porque)
	{
		super(ser, deseo, porque);
	}
	
	@Override
	public Ser getReceptor() {
		return (Ser)super.getReceptor();
	}
	
	@Override
	public String toString() {
		return getSujeto().toString() + " QuiereLocalizar " + getReceptor().toString();
	}
	
	public String toLegible() {
		return getSujeto().toString() + " quiere localizar a " + getReceptor().toString();
	}
	
}
