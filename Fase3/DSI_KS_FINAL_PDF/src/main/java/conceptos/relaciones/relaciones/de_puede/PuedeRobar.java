package conceptos.relaciones.relaciones.de_puede;

import conceptos.seres.Ser;

public class PuedeRobar extends Puede {

	public PuedeRobar(Ser sujeto, Ser receptor)
	{
		super(sujeto, receptor);
	}
	
	@Override
	public Ser getReceptor() {
		// TODO Auto-generated method stub
		return (Ser)super.getReceptor();
	}
	
	@Override
	public String toString() {
		return getSujeto().toString() + " PuedeRobar " + getReceptor().toString();
	}
	
	public String toLegible() {
		return getSujeto().toString() + " puede robarle a " + getReceptor().toString();
	}
	
}
