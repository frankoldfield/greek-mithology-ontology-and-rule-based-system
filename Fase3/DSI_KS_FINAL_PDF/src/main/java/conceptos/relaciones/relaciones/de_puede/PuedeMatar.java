package conceptos.relaciones.relaciones.de_puede;

import conceptos.seres.Ser;

public class PuedeMatar extends Puede {

	public PuedeMatar(Ser sujeto, Ser receptor)
	{
		super(sujeto, receptor);
	}
	
	@Override
	public Ser getReceptor() {
		// TODO Auto-generated method stub
		return (Ser)super.getReceptor();
	}
	
	@Override
	public String toString() 
	{
		return getSujeto().toString() + " PuedeMatar " + getReceptor().toString();
	}
	
	public String toLegible() 
	{
		return getSujeto().toString() + " puede matar a " + getReceptor().toString();
	}
	
}
