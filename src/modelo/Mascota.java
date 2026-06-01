package modelo;

public class Mascota {
	
	private String nombreMascota;
	private String especie;
	private Duenyo duenyo;
	
	public Mascota(String nombreMascota, String especie, Duenyo duenyo) {
		super();
		this.nombreMascota = nombreMascota;
		this.especie = especie;
		this.duenyo = duenyo;
	}

	@Override
	public String toString() {
		return "Mascota [nombreMascota=" + nombreMascota + ", especie=" + especie + ", duenyo=" + duenyo + "]";
	}

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public Duenyo getDuenyo() {
		return duenyo;
	}

	public void setDuenyo(Duenyo duenyo) {
		this.duenyo = duenyo;
	}

	public String getNombreMascota() {
		return nombreMascota;
	}

	public void setNombreMascota(String nombreMascota) {
		this.nombreMascota = nombreMascota;
	}
	
	
	
}
