package ej2;

import java.util.ArrayList;
import java.util.Scanner;

public class PrincipalArticulo {

	static ArrayList<Articulo> almacen = new ArrayList<>();
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		int opcion;
		do {
			System.out.println("\n--- GESTISIMAL: Gestión de Almacén ---");
			System.out.println("1. Listado\n2. Alta\n3. Baja\n4. Modificación");
			System.out.println("5. Entrada de mercancía\n6. Salida de mercancía\n7. Salir");
			System.out.print("Seleccione una opción: ");
			opcion = sc.nextInt();
			sc.nextLine(); // Limpiar buffer

			switch (opcion) {
			case 1 -> listado();
			case 2 -> alta();
			case 3 -> baja();
			case 4 -> modificacion();
			case 5 -> gestionStock(true); // Entrada
			case 6 -> gestionStock(false); // Salida
			}
		} while (opcion != 7);
	}

	// --- MÉTODOS DE GESTIÓN ---

	public static void listado() {
		if (almacen.isEmpty())
			System.out.println("Almacén vacío.");
		for (Articulo a : almacen)
			System.out.println(a);
	}

	public static void alta() {
		System.out.print("Código: ");
		String cod = sc.nextLine();
		System.out.print("Nombre: ");
		String nom = sc.nextLine();
		System.out.print("Precio Compra: ");
		double pc = sc.nextDouble();
		System.out.print("Precio Venta: ");
		double pv = sc.nextDouble();
		System.out.print("Stock inicial: ");
		int st = sc.nextInt();
		almacen.add(new Articulo(cod, nom, pc, pv, st));
	}

	public static void baja() {
		System.out.print("Código del artículo a borrar: ");
		String cod = sc.nextLine();
		almacen.removeIf(a -> a.getCodigo().equals(cod));
		System.out.println("Proceso finalizado.");
	}

	public static void modificacion() {
		System.out.print("Código del artículo a modificar: ");
		String cod = sc.nextLine();
		for (Articulo a : almacen) {
			if (a.getCodigo().equals(cod)) {
				System.out.print("Nuevo nombre (actual: " + a.getNombre() + "): ");
				a.setNombre(sc.nextLine());
				System.out.print("Nuevo Precio Venta: ");
				a.setPrecioVenta(sc.nextDouble());
				return;
			}
		}
		System.out.println("Artículo no encontrado.");
	}

	public static void gestionStock(boolean esEntrada) {
		System.out.print("Código del artículo: ");
		String cod = sc.nextLine();
		for (Articulo a : almacen) {
			if (a.getCodigo().equals(cod)) {
				System.out.print("Cantidad: ");
				int cant = sc.nextInt();
				if (esEntrada) {
					a.setStock(a.getStock() + cant);
				} else {
					if (a.getStock() >= cant)
						a.setStock(a.getStock() - cant);
					else
						System.out.println("Error: No hay suficiente stock.");
				}
				return;
			}
		}
		System.out.println("Artículo no encontrado.");
	}

}
