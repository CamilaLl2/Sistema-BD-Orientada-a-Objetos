package modelo;

public class Cita {
	private String fecha;
	private String motivo;
	private Mascota mascota;
	
	public Cita(String fecha, String motivo, Mascota mascota) {
		super();
		this.fecha = fecha;
		this.motivo = motivo;
		this.mascota = mascota;
	}

	@Override
	public String toString() {
		return "Cita [fecha=" + fecha + ", motivo=" + motivo + ", mascota=" + mascota + "]";
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public void setMascota(Mascota mascota) {
		this.mascota = mascota;
	}
	
	
	
}
