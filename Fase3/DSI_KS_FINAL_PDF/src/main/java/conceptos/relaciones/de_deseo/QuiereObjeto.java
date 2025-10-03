package conceptos.relaciones.de_deseo;

import conceptos.objetos.Objeto;
import conceptos.seres.Ser;

public class QuiereObjeto extends Quiere {

	public QuiereObjeto(Ser ser, Objeto objeto)
	{
		super(ser, objeto);
	}
	
	public QuiereObjeto(Ser ser, Object deseo, Quiere porque)
	{
		super(ser, deseo, porque);
	}
	
	public Objeto getObjeto()
	{
		return (Objeto)super.getReceptor();
	}
	
	@Override
	public String toString() {
		return getSujeto().toString() + " QuiereObjeto " + getObjeto().toString();
	}
	
	public String toLegible() {
		return getSujeto().toString() + " quiere obtener el objeto " + getObjeto().toString();
	}
	
}
