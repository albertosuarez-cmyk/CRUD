package ej5;

import java.util.ArrayList;
import java.util.Scanner;
import ej5.CuentaCorriente.nacionalidad;

public class Principal_CuentaCorriente {

	private static ArrayList<CuentaCorriente> listaCuentas = new ArrayList<>();
	private static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int opcion;

		do {
			mostrarMenu();
			opcion = sc.nextInt();
			sc.nextLine(); // Limpiar buffer

			switch (opcion) {
			case 1 -> crearCuenta();
			case 2 -> buscarCuenta();
			case 3 -> actualizarCuenta();
			case 4 -> eliminarCuenta();
			case 5 -> listarTodas();
			case 0 -> System.out.println("Saliendo del sistema...");
			default -> System.out.println("Opción no válida.");
			}
		} while (opcion != 0);
	}

	private static void mostrarMenu() {
		System.out.println("\n--- GESTIÓN DE CUENTAS CORRIENTES ---");
		System.out.println("1. Crear cuenta (Alta)");
		System.out.println("2. Buscar cuenta (Lectura)");
		System.out.println("3. Modificar saldo/nombre (Actualización)");
		System.out.println("4. Eliminar cuenta (Baja)");
		System.out.println("5. Listar todas las cuentas");
		System.out.println("0. Salir");
		System.out.print("Seleccione una opción: ");
	}

	// --- OPERACIONES CRUD ---

	private static void crearCuenta() {
		System.out.print("DNI: ");
		String dni = sc.nextLine();

		if (encontrarPorDni(dni) != null) {
			System.out.println("Error: Ya existe una cuenta con ese DNI.");
			return;
		}

		System.out.print("Nombre del titular: ");
		String nombre = sc.nextLine();
		System.out.print("Saldo inicial: ");
		double saldo = sc.nextDouble();
		System.out.print("¿Es extranjero? (s/n): ");
		char ext = sc.next().toLowerCase().charAt(0);
		nacionalidad nac = (ext == 's') ? nacionalidad.extranjero : nacionalidad.español;

		listaCuentas.add(new CuentaCorriente(nombre, dni, saldo, nac));
		System.out.println("Cuenta creada con éxito.");
	}

	private static void buscarCuenta() {
		System.out.print("DNI a buscar: ");
		String dni = sc.nextLine();
		CuentaCorriente cuenta = encontrarPorDni(dni);

		if (cuenta != null) {
			System.out.println("Datos encontrados: " + cuenta);
		} else {
			System.out.println("No se encontró ninguna cuenta con ese DNI.");
		}
	}

	private static void actualizarCuenta() {
		System.out.print("DNI de la cuenta a modificar: ");
		String dni = sc.nextLine();
		CuentaCorriente cuenta = encontrarPorDni(dni);

		if (cuenta != null) {
			System.out.println("1. Modificar Nombre | 2. Ingresar Saldo | 3. Retirar Saldo");
			int opt = sc.nextInt();
			sc.nextLine();

			if (opt == 1) {
				System.out.print("Nuevo nombre: ");
				cuenta.setNombre(sc.nextLine());
			} else if (opt == 2) {
				System.out.print("Cantidad a ingresar: ");
				cuenta.ingresar(sc.nextDouble());
			} else if (opt == 3) {
				System.out.print("Cantidad a retirar: ");
				cuenta.retirar(sc.nextDouble());
			}
			System.out.println("Cuenta actualizada.");
		} else {
			System.out.println("Cuenta no encontrada.");
		}
	}

	private static void eliminarCuenta() {
		System.out.print("DNI de la cuenta a eliminar: ");
		String dni = sc.nextLine();
		CuentaCorriente cuenta = encontrarPorDni(dni);

		if (cuenta != null) {
			listaCuentas.remove(cuenta);
			System.out.println("Cuenta eliminada correctamente.");
		} else {
			System.out.println("No se pudo eliminar: DNI no encontrado.");
		}
	}

	private static void listarTodas() {
		if (listaCuentas.isEmpty()) {
			System.out.println("No hay cuentas registradas.");
		} else {
			for (CuentaCorriente c : listaCuentas) {
				System.out.println(c);
			}
		}
	}

	// Método auxiliar de búsqueda
	private static CuentaCorriente encontrarPorDni(String dni) {
		for (CuentaCorriente c : listaCuentas) {
			if (c.getDNI() != null && c.getDNI().equalsIgnoreCase(dni)) {
				return c;
			}
		}
		return null;
	}
}