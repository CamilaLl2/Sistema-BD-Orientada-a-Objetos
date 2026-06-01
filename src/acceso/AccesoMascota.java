package acceso;

import java.util.Map;
import java.util.TreeMap;
import org.neodatis.odb.ODB;
import org.neodatis.odb.ODBFactory;
import org.neodatis.odb.ODBRuntimeException;
import org.neodatis.odb.OID;
import org.neodatis.odb.Objects;
import org.neodatis.odb.core.oid.OIDFactory;

import modelo.Duenyo;
import modelo.Mascota;

public class AccesoMascota {

	private final static String BD = "data\\veterinaria.db";

	public static Map<String, Mascota> consultarTodasMascotas()throws ODBRuntimeException {
		ODB odb = null;
		OID oid = null;

		try {
			odb = ODBFactory.open(BD);
			Map<String, Mascota> mapaMascotas = new TreeMap<String, Mascota>();
			Objects<Mascota> coleccionMascotas = odb.getObjects(Mascota.class);
			while (coleccionMascotas.hasNext()) {
				Mascota mascota = coleccionMascotas.next();
				oid = odb.getObjectId(mascota);
				String codigo = oid.toString();
				mapaMascotas.put(codigo, mascota);
			}
			return mapaMascotas;
		}
		finally {
			if (odb != null) {
				odb.close();
			}
		}
	}

	public static boolean insertarMascota(String nombreMascota, String especie, int codigoDueno) throws ODBRuntimeException {
		ODB odb = null;
		boolean mascotaInsertada = false;
		try {
			odb = ODBFactory.open(BD); 
			OID oidDueno= OIDFactory.buildObjectOID(codigoDueno);
			Duenyo dueno = (Duenyo) odb.getObjectFromId(oidDueno);
			if (dueno != null) {
				Mascota mascota = new Mascota(nombreMascota, especie, dueno);
				odb.store(mascota);
				mascotaInsertada = true;
			} 

		}finally {
			if (odb != null) {
				odb.close();
			}
		}
		return mascotaInsertada;
	}


	public static boolean modificarMascota(int idMascota, String nuevoNombre, String nuevaEspecie, int idDueno) throws ODBRuntimeException {
		ODB odb = null;
		boolean mascotaModificada = false;
		try {
			odb = ODBFactory.open(BD);
			OID oidMascota = OIDFactory.buildObjectOID(idMascota);
			Mascota mascota = (Mascota) odb.getObjectFromId(oidMascota);
			if(mascota != null) {
				OID oidDueno = OIDFactory.buildObjectOID(idDueno);
				Duenyo duenyo = (Duenyo) odb.getObjectFromId(oidDueno);
				mascota.setNombreMascota(nuevoNombre);
				mascota.setEspecie(nuevaEspecie);
				mascota.setDuenyo(duenyo);
				odb.store(mascota);
				mascotaModificada = true;
			}
			return mascotaModificada;
		}finally {
			if (odb != null) {
				odb.close();
			}
		}
	}

	public static void eliminarMascota(int idMascota) throws ODBRuntimeException {
		ODB odb = null;
		try {
			odb = ODBFactory.open(BD);
			OID oidMascota = OIDFactory.buildObjectOID(idMascota);
			Mascota mascota = (Mascota) odb.getObjectFromId(oidMascota);
			odb.delete(mascota);
		} finally {
			if (odb != null) odb.close();
		}
	}

}
