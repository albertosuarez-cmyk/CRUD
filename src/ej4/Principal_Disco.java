package ej4;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal_Disco {
	
	public static void main(String[] args) {
		
		ArrayList<Disco> coleccion = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		
		int opcion;

		// Datos de prueba
		coleccion.add(new Disco("D01", "Pink Floyd", "The Wall", 80, "Rock"));

		do {
			System.out.println("\nCOLECCIÓN DE DISCOS");
			System.out.println("===================");
			System.out.println("1. Listado");
			System.out.println("2. Nuevo Disco");
			System.out.println("3. Borrar");
			System.out.println("4. Salir");
			System.out.print("Elija una opción: ");
			opcion = Integer.parseInt(sc.nextLine());

			switch (opcion) {
			case 1: // Listado
				System.out.println("\nLISTADO");
				for (Disco d : coleccion) {
					System.out.println(d);
				}
				break;

			case 2: // Nuevo Disco
				System.out.println("\nNUEVO DISCO");
				System.out.print("Código: ");
				String cod = sc.nextLine();
				System.out.print("Autor: ");
				String aut = sc.nextLine();
				System.out.print("Título: ");
				String tit = sc.nextLine();
				System.out.print("Duración (min): ");
				int dur = Integer.parseInt(sc.nextLine());
				System.out.print("Género (Rock, Pop, Jazz, Blues): ");
				String gen = sc.nextLine();

				coleccion.add(new Disco(cod, aut, tit, dur, gen));
				break;

			case 3: // Borrar
				System.out.print("\nIntroduzca el código del disco a borrar: ");
				String codigoBorrar = sc.nextLine();
				// Usamos removeIf con una lambda para simplificar
				if (coleccion.removeIf(d -> d.getCodigo().equals(codigoBorrar))) {
					System.out.println("Disco borrado correctamente.");
				} else {
					System.out.println("No se encontró el código.");
				}
				break;
			}
		} while (opcion != 4);

		System.out.println("¡Hasta luego!");
		sc.close();
	}
}