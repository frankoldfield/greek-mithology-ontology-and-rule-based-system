package conceptos.relaciones;

import java.util.Objects;

public abstract class Relacion {
	
	private Object sujeto;
	private Object receptor;

	public Relacion(Object sujeto, Object receptor)
	{
		this.sujeto = sujeto;
		this.receptor = receptor;
	}

	protected Object getSujeto() {
		return sujeto;
	}

	public void setSujeto(Object sujeto) {
		this.sujeto = sujeto;
	}

	protected Object getReceptor() 
	{
		return receptor;
	}

	public void setReceptor(Object receptor) {
		this.receptor = receptor;
	}

	@Override
	public int hashCode() {
		return Objects.hash(receptor, sujeto);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Relacion other = (Relacion) obj;
		return Objects.equals(receptor, other.receptor) && Objects.equals(sujeto, other.sujeto);
	}
		
}
