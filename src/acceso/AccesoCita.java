package acceso;

import java.util.Map;
import java.util.TreeMap;

import org.neodatis.odb.ODB;
import org.neodatis.odb.ODBFactory;
import org.neodatis.odb.ODBRuntimeException;
import org.neodatis.odb.OID;
import org.neodatis.odb.Objects;
import org.neodatis.odb.core.oid.OIDFactory;
import org.neodatis.odb.core.query.criteria.ICriterion;
import org.neodatis.odb.core.query.criteria.Where;
import org.neodatis.odb.impl.core.query.criteria.CriteriaQuery;
import org.neodatis.odb.core.query.IQuery;

import modelo.Cita;
import modelo.Mascota;

public class AccesoCita {
	private final static String BD = "data\\veterinaria.db";

	public static Map<String, Cita> consultarTodasCitas()throws ODBRuntimeException {
		ODB odb = null;
		OID oid = null;

		try {
			odb = ODBFactory.open(BD);
			Map<String, Cita> mapaCitas = new TreeMap<String, Cita>();
			Objects<Cita> coleccionCitas = odb.getObjects(Cita.class);
			while (coleccionCitas.hasNext()) {
				Cita cita = coleccionCitas.next();
				oid = odb.getObjectId(cita);
				String codigo = oid.toString();
				mapaCitas.put(codigo, cita);
			}
			return mapaCitas;
		}
		finally {
			if (odb != null) {
				odb.close();
			}
		}
	}

	public static boolean insertarCita(String fecha, String motivo, int codigoMascota) throws ODBRuntimeException {
		ODB odb = null;
		boolean citaInsertada = false;
		try {
			odb = ODBFactory.open(BD); 
			OID oidMascota= OIDFactory.buildObjectOID(codigoMascota);
			Mascota mascota = (Mascota) odb.getObjectFromId(oidMascota);
			if (mascota != null) {
				Cita cita = new Cita(fecha, motivo, mascota);
				odb.store(cita);
				citaInsertada = true;
			} 

		}finally {
			if (odb != null) {
				odb.close();
			}
		}
		return citaInsertada;
	}


	public static boolean modificarCita(int idCita, String nuevoFecha, String motivo, int idMascota) throws ODBRuntimeException {
		ODB odb = null;
		boolean citaModificada = false;
		try {
			odb = ODBFactory.open(BD);
			OID oidCita = OIDFactory.buildObjectOID(idCita);
			Cita cita = (Cita) odb.getObjectFromId(oidCita);
			if(cita != null) {
				OID oidMascota = OIDFactory.buildObjectOID(idMascota);
				Mascota mascota = (Mascota) odb.getObjectFromId(oidMascota);
				cita.setFecha(nuevoFecha);
				cita.setMotivo(motivo);
				cita.setMascota(mascota);
				odb.store(cita);
				citaModificada = true;
			}
			return citaModificada;
		}finally {
			if (odb != null) {
				odb.close();
			}
		}
	}

	public static void eliminarCita(int idCita) throws ODBRuntimeException {
		ODB odb = null;
		try {
			odb = ODBFactory.open(BD);
			OID oidCita = OIDFactory.buildObjectOID(idCita);
			Cita cita = (Cita) odb.getObjectFromId(oidCita);
			odb.delete(cita);
		} finally {
			if (odb != null) odb.close();
		}
	}

	public static Map<String, Cita> consultarCitasPorDia(String fechaBuscada) throws ODBRuntimeException {
		ODB odb = null;
		OID oid = null;

		try {
			odb = ODBFactory.open(BD);
			Map<String, Cita> mapaCitas = new TreeMap<String, Cita>();
			ICriterion criterio = Where.equal("fecha", fechaBuscada);
			IQuery consulta = new CriteriaQuery(Cita.class, criterio);
			Objects<Cita> coleccionCitas = odb.getObjects(consulta);

			while (coleccionCitas.hasNext()) {
				Cita cita = coleccionCitas.next();
				oid = odb.getObjectId(cita);
				String codigo = oid.toString();
				mapaCitas.put(codigo, cita);
			}
			return mapaCitas;
		}
		finally {
			if (odb != null) {
				odb.close();
			}
		}
	}
}
