package conceptos.relaciones.de_deseo;

import java.util.Objects;

import conceptos.relaciones.Relacion;
import conceptos.seres.Ser;

public abstract class Quiere extends Relacion {
	
	private Quiere porque;
	
	public Quiere(Ser ser, Object deseo)
	{
		this(ser, deseo, null);
	}
	
	public Quiere(Ser ser, Object deseo, Quiere porque)
	{
		super(ser, deseo);
		this.porque = porque;
	}
	
	public Quiere getPorque() {
		return porque;
	}

	public void setPorque(Quiere porque) {
		this.porque = porque;
	}

	@Override
	public Ser getSujeto() 
	{
		return (Ser)super.getSujeto();
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(porque);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		Quiere other = (Quiere) obj;
		return Objects.equals(porque, other.porque);
	}
	
	public String toLegible() {
		return getSujeto().toString() + " quiere " + getReceptor().toString()+" por "+getPorque().toString();
	}
	
	
	
}
