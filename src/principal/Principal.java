package principal;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.neodatis.odb.ODB;
import org.neodatis.odb.ODBFactory;
import org.neodatis.odb.ODBRuntimeException;
import org.neodatis.odb.OID;
import acceso.AccesoCita;
import acceso.AccesoDuenyo;
import acceso.AccesoMascota;
import entrada.Teclado;
import modelo.Cita;
import modelo.Duenyo;
import modelo.Mascota;


public class Principal {

	public static void escribirMenu() {
		System.out.println("0. Salir del programa. ");
		System.out.println("1. Crear base de datos. ");
		System.out.println("2. Consultar todas las mascotas de la base de datos. ");
		System.out.println("3. Insertar mascota en la base de datos. ");
		System.out.println("4. Modificar mascota, por OID, en la base de datos. ");
		System.out.println("5. Eliminar mascota, por OID, de la base de datos. ");
		System.out.println("6. Consultar todos los dueños de la base de datos. ");
		System.out.println("7. Insertar un dueño en la base de datos. ");
		System.out.println("8. Modificar un dueño, por OID, en la base de datos. ");
		System.out.println("9. Eliminar un dueño, por OID, de la base de datos. ");
		System.out.println("10. Consultar todas las citas de la base de datos. ");
		System.out.println("11. Insertar una cita en la base de datos. ");
		System.out.println("12. Modificar una cita, por OID, en la base de datos. ");
		System.out.println("13. Eliminar una cita, por OID, de la base de datos. ");
		System.out.println("14. Consultar citas, por fecha, de la base de datos. ");
		System.out.println("15. Consultar dueños, por nombres en orden alfabético, de la base de datos. ");
	}

	public static void main(String[] args) {

		int opcion;
		String nombre, especie,telefono, fecha, motivo;
		int idDuenyo, idMascota, idCita;
		do {
			escribirMenu();
			opcion = Teclado.leerEntero("Seleccione una opción: ");
			try {
				switch (opcion) {
				case 0:
					System.out.println("FIN DEL PROGRAMA.");
					break;

				case 1:
					CrearBaseDatos();
					break;

				case 2:
					Map<String, Mascota> mapaMascotas = AccesoMascota.consultarTodasMascotas();
					if (mapaMascotas.isEmpty()) {
						System.out.println("No hay mascotas en la base de datos.");
					}
					else {
						for (Entry<String, Mascota> entrada : mapaMascotas.entrySet()) {
							String oid = entrada.getKey();   
							Mascota mascota = entrada.getValue(); 
							System.out.println("OID: " + oid.toString() + " " + mascota.toString());
						}
					}
					
					System.out.println("Se han consultado " + mapaMascotas.size() + " mascotas de la base de datos.");
					break;

				case 3:
					nombre = Teclado.leerCadena("Nombre Mascota: ");
					especie = Teclado.leerCadena("Especie Mascota: ");
					idDuenyo = Teclado.leerEntero("OID del dueño: ");
					boolean mascotaInsertada = AccesoMascota.insertarMascota(nombre,especie,idDuenyo);
					if(mascotaInsertada) {
						System.out.println("Mascota insertada correctamente.");
					}
					else {
						System.out.println("El dueño no se ha encontrado en la base de datos");
					}
					break;
				case 4:
					idMascota = Teclado.leerEntero("¿OID de la mascota a modificar? ");
					nombre = Teclado.leerCadena("¿Nuevo nombre de la mascota? ");
					especie = Teclado.leerCadena("¿Nueva especie? ");
					idDuenyo = Teclado.leerEntero("¿OID del dueño? ");
					boolean mascotaActualizada = AccesoMascota.modificarMascota(idMascota, nombre, especie, idDuenyo);
					if(mascotaActualizada) {
						System.out.println("Se ha actualizado una mascota con OID " + idMascota + " de la base de datos.");
					}
					else {
						System.out.println("El OID de la mascota no es correcto");
					}
					break;

				case 5:
					idMascota = Teclado.leerEntero("¿OID de la mascota? ");
					AccesoMascota.eliminarMascota(idMascota);
					System.out.println("Se ha eliminado una mascota con OID " + idMascota + " de la base de datos.");
					break;
					
				case 6:
					Map<String, Duenyo> mapaDuenyo = AccesoDuenyo.consultarTodosDuenyos();
					if (mapaDuenyo.isEmpty()) {
						System.out.println("No hay dueños en la base de datos.");
					}
					else {
						for (Entry<String, Duenyo> entrada : mapaDuenyo.entrySet()) {
							String oid = entrada.getKey();   
							Duenyo duenyo = entrada.getValue(); 
							System.out.println("OID: " + oid.toString() + " " + duenyo.toString());
						}
						System.out.println("Se han consultado " + mapaDuenyo.size() + " dueños en la base de datos.");
						break;
					}
					
				case 7:
					nombre = Teclado.leerCadena("Nombre dueño: ");
					telefono = Teclado.leerCadena("Teléfono: ");
					AccesoDuenyo.insertarDuenyo(nombre, telefono);
					System.out.println("Dueño insertado correctamente.");
					break;
					
				case 8:
					idDuenyo = Teclado.leerEntero("¿OID del dueño a modificar?: ");
					nombre = Teclado.leerCadena("¿Nuevo nombre del dueño?: ");
					telefono = Teclado.leerCadena("¿Nuevo teléfono?: ");
					
					boolean duenyoActualizado = AccesoDuenyo.modificarDuenyo(idDuenyo, nombre, telefono);
					if(duenyoActualizado) {
						System.out.println("Se ha actualizado un dueño con OID " + idDuenyo + " de la base de datos.");
					}
					else {
						System.out.println("El OID del dueño no es correcto");
					}
					break;
					
				case 9:
					idDuenyo = Teclado.leerEntero("¿OID del dueño a eliminar?: ");
					AccesoDuenyo.eliminarDuenyo(idDuenyo);
					System.out.println("Se ha eliminado un dueño con OID " + idDuenyo + " de la base de datos.");
					break;
					
				case 10:
					Map<String, Cita> mapaCitas = AccesoCita.consultarTodasCitas();
					if (mapaCitas.isEmpty()) {
						System.out.println("No hay citas en la base de datos.");
					}
					else {
						for (Entry<String, Cita> entrada : mapaCitas.entrySet()) {
							String oid = entrada.getKey();   
							Cita cita = entrada.getValue(); 
							System.out.println("OID: " + oid.toString() + " " + cita.toString());
						}
					}
					
					System.out.println("Se han consultado " + mapaCitas.size() + " citas de la base de datos.");
					break;
					
				case 11:
					 fecha = Teclado.leerCadena("Fecha de la cita: ");
					 motivo = Teclado.leerCadena("Motivo de la cita: ");
					idMascota = Teclado.leerEntero("OID de la mascota: ");
					boolean citaInsertada = AccesoCita.insertarCita(fecha, motivo, idMascota);
					if(citaInsertada) {
						System.out.println("Cita insertada correctamente.");
					}
					else {
						System.out.println("La mascota no se ha encontrado en la base de datos");
					}
					break;
					
				case 12:
					idCita = Teclado.leerEntero("¿OID de la cita a modificar?: ");
					fecha = Teclado.leerCadena("¿Nueva fecha de la cita?: ");
					motivo = Teclado.leerCadena("¿Nuevo motivo?: ");
					idMascota = Teclado.leerEntero("¿OID de la mascota?: ");
					boolean citaActualizada = AccesoCita.modificarCita(idCita, fecha, motivo, idMascota);
					if(citaActualizada) {
						System.out.println("Se ha actualizado la cita con OID " + idMascota + " de la base de datos.");
					}
					else {
						System.out.println("El OID de la cita no es correcto");
					}
					break;

				case 13:
					idCita = Teclado.leerEntero("¿OID de la cita a eliminar? ");
					AccesoCita.eliminarCita(idCita);
					System.out.println("Se ha eliminado la cita con OID " + idCita + " de la base de datos.");
					break;
					
				case 14:
					 fecha = Teclado.leerCadena("¿Fecha?: ");
					 System.out.println("Citas para el día "+fecha);
					 Map<String, Cita> mapaCitasFecha = AccesoCita.consultarCitasPorDia(fecha);
					 for (Entry<String, Cita> entrada : mapaCitasFecha.entrySet()) {
							String oid = entrada.getKey();   
							Cita cita = entrada.getValue(); 
							System.out.println("OID: " + oid.toString() + " " + cita.toString());
						}
					break;
					
				case 15:
					List<Duenyo> listaDuenyosDesc = new ArrayList<Duenyo>();
					listaDuenyosDesc = AccesoDuenyo.consultarDuenyosOrdenadosAsc();
					for(Duenyo duenyo: listaDuenyosDesc) {
						System.out.println(duenyo.toString());
					}
					break;
					
				default:
					System.out.println("La opción debe estar comprendida entre: 0 y 14.");

				}
			} catch (ODBRuntimeException e) {
				System.out.println("[ERROR Base de Datos]: " + e.getMessage());
			}catch (ClassCastException e) {
				System.out.println("[ERROR]: El OID existe, pero NO es del tipo correcto.");
			}
		} while (opcion != 0);
	}

	private static void CrearBaseDatos() {
		ODB odb = null;
		try {
			odb = ODBFactory.open("data\\veterinaria.db");

			// ===== DUEÑOS =====
			Duenyo duenyo1 = new Duenyo("Carlos Pérez", "600000001");
			Duenyo duenyo2 = new Duenyo("Ana López", "600000002");
			Duenyo duenyo3 = new Duenyo("Lucía Gómez", "600000003");
			Duenyo duenyo4 = new Duenyo("Mario Ruiz", "600000004");
			Duenyo duenyo5 = new Duenyo("Elena Martín", "600000005");
			Duenyo duenyo6 = new Duenyo("Sergio Navarro", "600000006");
			Duenyo duenyo7 = new Duenyo("Paula Torres", "600000007");
			Duenyo duenyo8 = new Duenyo("Javier Gil", "600000008");
			Duenyo duenyo9 = new Duenyo("Cristina Vega", "600000009");
			Duenyo duenyo10 = new Duenyo("David Castro", "600000010");
			Duenyo duenyo11 = new Duenyo("Raúl Moreno", "600000011");
			Duenyo duenyo12 = new Duenyo("Sandra León", "600000012");
			Duenyo duenyo13 = new Duenyo("Iván Romero", "600000013");
			Duenyo duenyo14 = new Duenyo("Laura Ortega", "600000014");
			Duenyo duenyo15 = new Duenyo("Pedro Santos", "600000015");
			Duenyo duenyo16 = new Duenyo("Nuria Díaz", "600000016");
			Duenyo duenyo17 = new Duenyo("Hugo Molina", "600000017");
			Duenyo duenyo18 = new Duenyo("Claudia Rey", "600000018");
			Duenyo duenyo19 = new Duenyo("Alberto Peña", "600000019");
			Duenyo duenyo20 = new Duenyo("Marta Ibáñez", "600000020");

			// ===== MASCOTAS =====
			Mascota mascota1 = new Mascota("Rocky", "Perro", duenyo1);
			Mascota mascota2 = new Mascota("Misu", "Gato", duenyo2);
			Mascota mascota3 = new Mascota("Toby", "Conejo", duenyo3);
			Mascota mascota4 = new Mascota("Luna", "Perro", duenyo4);
			Mascota mascota5 = new Mascota("Simba", "Gato", duenyo5);
			Mascota mascota6 = new Mascota("Nala", "Perro", duenyo6);
			Mascota mascota7 = new Mascota("Kira", "Hamster", duenyo7);
			Mascota mascota8 = new Mascota("Thor", "Perro", duenyo8);
			Mascota mascota9 = new Mascota("Coco", "Loro", duenyo9);
			Mascota mascota10 = new Mascota("Max", "Perro", duenyo10);
			Mascota mascota11 = new Mascota("Bella", "Gato", duenyo11);
			Mascota mascota12 = new Mascota("Rex", "Perro", duenyo12);
			Mascota mascota13 = new Mascota("Kiwi", "Pájaro", duenyo13);
			Mascota mascota14 = new Mascota("Duna", "Conejo", duenyo14);
			Mascota mascota15 = new Mascota("Leo", "Gato", duenyo15);
			Mascota mascota16 = new Mascota("Tina", "Perro", duenyo16);
			Mascota mascota17 = new Mascota("Yuki", "Hurón", duenyo17);
			Mascota mascota18 = new Mascota("Bruno", "Perro", duenyo18);
			Mascota mascota19 = new Mascota("Milo", "Gato", duenyo19);
			Mascota mascota20 = new Mascota("Lola", "Tortuga", duenyo20);

			// ===== CITAS =====
			Cita cita1 = new Cita("2026-05-20", "Vacunación", mascota1);
			Cita cita2 = new Cita("2026-05-21", "Revisión general", mascota2);
			Cita cita3 = new Cita("2026-05-22", "Desparasitación", mascota3);
			Cita cita4 = new Cita("2026-05-23", "Cirugía menor", mascota4);
			Cita cita5 = new Cita("2026-05-24", "Vacunación", mascota5);
			Cita cita6 = new Cita("2026-05-25", "Limpieza dental", mascota6);
			Cita cita7 = new Cita("2026-05-26", "Control de peso", mascota7);
			Cita cita8 = new Cita("2026-05-27", "Radiografía", mascota8);
			Cita cita9 = new Cita("2026-05-28", "Vacunación", mascota9);
			Cita cita10 = new Cita("2026-05-29", "Revisión general", mascota10);
			Cita cita11 = new Cita("2026-05-30", "Desparasitación", mascota11);
			Cita cita12 = new Cita("2026-05-31", "Análisis de sangre", mascota12);
			Cita cita13 = new Cita("2026-06-01", "Vacunación", mascota13);
			Cita cita14 = new Cita("2026-06-02", "Ecografía", mascota14);
			Cita cita15 = new Cita("2026-06-03", "Revisión general", mascota15);
			Cita cita16 = new Cita("2026-06-04", "Desparasitación", mascota16);
			Cita cita17 = new Cita("2026-06-05", "Vacunación", mascota17);
			Cita cita18 = new Cita("2026-06-06", "Control postoperatorio", mascota18);
			Cita cita19 = new Cita("2026-06-07", "Limpieza dental", mascota19);
			Cita cita20 = new Cita("2026-06-08", "Revisión general", mascota20);

			// ===== GUARDAR CITAS =====
			odb.store(cita1);
			odb.store(cita2);
			odb.store(cita3);
			odb.store(cita4);
			odb.store(cita5);
			odb.store(cita6);
			odb.store(cita7);
			odb.store(cita8);
			odb.store(cita9);
			odb.store(cita10);
			odb.store(cita11);
			odb.store(cita12);
			odb.store(cita13);
			odb.store(cita14);
			odb.store(cita15);
			odb.store(cita16);
			odb.store(cita17);
			odb.store(cita18);
			odb.store(cita19);
			odb.store(cita20);

			System.out.println("DATOS INSERTADOS CORRECTAMENTE.");
		} catch (ODBRuntimeException odbre) {
			System.out.println("Error de NeoDatis: " + odbre.getMessage());
		} finally {
			if (odb != null) {
				odb.close();
			}
		}
	}
}
