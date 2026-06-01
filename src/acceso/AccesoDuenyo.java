package acceso;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.neodatis.odb.ODB;
import org.neodatis.odb.ODBFactory;
import org.neodatis.odb.ODBRuntimeException;
import org.neodatis.odb.OID;
import org.neodatis.odb.Objects;
import org.neodatis.odb.core.oid.OIDFactory;
import org.neodatis.odb.core.query.IQuery;
import org.neodatis.odb.impl.core.query.criteria.CriteriaQuery;

import modelo.Duenyo;


public class AccesoDuenyo {
	private final static String BD = "data\\veterinaria.db";

	public static Map<String, Duenyo> consultarTodosDuenyos()throws ODBRuntimeException {
		ODB odb = null;
		OID oid = null;

		try {
			odb = ODBFactory.open(BD);
			Map<String, Duenyo> mapaDuenyo = new TreeMap<String, Duenyo>();
			Objects<Duenyo> coleccionDuenyo = odb.getObjects(Duenyo.class);
			while (coleccionDuenyo.hasNext()) {
				Duenyo duenyo = coleccionDuenyo.next();
				oid = odb.getObjectId(duenyo);
				String codigo = oid.toString();
				mapaDuenyo.put(codigo, duenyo);
			}
			return mapaDuenyo;
		}
		finally {
			if (odb != null) {
				odb.close();
			}
		}
	}

	public static void insertarDuenyo(String nombreDuenyo, String telefono) throws ODBRuntimeException {
		ODB odb = null;
		try {
			odb = ODBFactory.open(BD);
			Duenyo duenyo = new Duenyo(nombreDuenyo, telefono);
			odb.store(duenyo);
		} finally {
			if (odb != null) {
				odb.close();
			}
		}

	}


	public static boolean modificarDuenyo(int idDuenyo, String nombreDuenyo, String telefono) throws ODBRuntimeException {
		ODB odb = null;
		boolean mascotaModificada = false;
		try {
			odb = ODBFactory.open(BD);
			OID oidDuenyo = OIDFactory.buildObjectOID(idDuenyo);
			Duenyo duenyo = (Duenyo) odb.getObjectFromId(oidDuenyo);
			if(duenyo != null) {
				duenyo.setNombre(nombreDuenyo);
				duenyo.setTelefono(telefono);
				odb.store(duenyo);
				mascotaModificada = true;
			}
			return mascotaModificada;
		}finally {
			if (odb != null) {
				odb.close();
			}
		}
	}

	public static void eliminarDuenyo(int idDuenyo) throws ODBRuntimeException {
		ODB odb = null;
		try {
			odb = ODBFactory.open(BD);
			OID oidDuenyo = OIDFactory.buildObjectOID(idDuenyo);
			Duenyo duenyo = (Duenyo) odb.getObjectFromId(oidDuenyo);
			odb.delete(duenyo);
		} finally {
			if (odb != null) odb.close();
		}
	}
	
	public static List<Duenyo> consultarDuenyosOrdenadosAsc() throws ODBRuntimeException {
		ODB odb = null;
		try {
			odb = ODBFactory.open(BD);
			List<Duenyo> listaDuenyos = new ArrayList<Duenyo>();
			IQuery consulta = new CriteriaQuery(Duenyo.class);
			consulta.orderByAsc("nombre");
			Objects<Duenyo> coleccionDuenyos = odb.getObjects(consulta);
			while (coleccionDuenyos.hasNext()) {
				Duenyo duenyo = coleccionDuenyos.next();
				listaDuenyos.add(duenyo); 
			}
			
			return listaDuenyos;
		}
		finally {
			if (odb != null) {
				odb.close();
			}
		}
	}
}
