package conceptos.relaciones.de_deseo;

import conceptos.seres.Ser;

public class QuiereMatar extends Quiere {

	public QuiereMatar(Ser ser1, Ser ser2)
	{
		super(ser1, ser2);
	}
	
	public QuiereMatar(Ser ser, Object deseo, Quiere porque)
	{
		super(ser, deseo, porque);
	}
	
	@Override
	public Ser getReceptor() {
		return (Ser)super.getReceptor();
	}
	
	@Override
	public String toString() {
		return getSujeto().toString() + " QuiereMatar " + getReceptor().toString();
	}
	
	public String toLegible() {
		return getSujeto().toString() + " quiere matar a " + getReceptor().toString();
	}
	
}
