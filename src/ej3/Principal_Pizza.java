package ej3;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal_Pizza {

	private static ArrayList<Pizza> listaPizzas = new ArrayList<>();
	private static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		
		int opcion;

		do {
			System.out.println("\n--- GESTIÓN DE PIZZERÍA ---");
			System.out.println("1. Listado de pizzas");
			System.out.println("2. Nuevo pedido");
			System.out.println("3. Pizza servida");
			System.out.println("4. Salir");
			System.out.print("Seleccione una opción: ");
			opcion = sc.nextInt();

			switch (opcion) {
			case 1:
				listarPizzas();
				break;
			case 2:
				nuevoPedido();
				break;
			case 3:
				servirPizza();
				break;
			case 4:
				System.out.println("Cerrando caja... ¡Buen día!");
				break;
			default:
				System.out.println("Opción no válida.");
			}
		} while (opcion != 4);
	}

	// --- MÉTODOS DEL CRUD ---

	private static void listarPizzas() {
		if (listaPizzas.isEmpty()) {
			System.out.println("No hay pedidos registrados hoy.");
		} else {
			System.out.println("\n--- LISTA DE PEDIDOS ---");
			for (Pizza p : listaPizzas) {
				System.out.println(p.toString());
			}
		}
	}

	private static void nuevoPedido() {
		System.out.print("Introduce el código de la pizza: ");
		int cod = sc.nextInt();

		System.out.println("Tamaño: 1. Mediana | 2. Familiar");
		int tamOpcion = sc.nextInt();
		Pizza.Tamaño tam = (tamOpcion == 2) ? Pizza.Tamaño.Familiar : Pizza.Tamaño.Mediana;

		System.out.println("Tipo: 1. Margarita | 2. Cuatro Quesos | 3. Funghi");
		int tipoOpcion = sc.nextInt();
		Pizza.Tipo tipo;
		switch (tipoOpcion) {
		case 2:
			tipo = Pizza.Tipo.CuatroQuesos;
			break;
		case 3:
			tipo = Pizza.Tipo.Funghi;
			break;
		default:
			tipo = Pizza.Tipo.Margarita;
		}

		Pizza nuevaPizza = new Pizza(cod, tam, tipo);
		// Ajustamos a 'Pedida' ya que el constructor original la ponía como 'Servida'
		nuevaPizza.setEstado(Pizza.Estado.Pedida);

		listaPizzas.add(nuevaPizza);
		System.out.println("Pedido registrado con éxito.");
	}

	private static void servirPizza() {
		System.out.print("Introduce el código de la pizza a servir: ");
		int cod = sc.nextInt();
		boolean encontrada = false;

		for (Pizza p : listaPizzas) {
			if (p.getCodigo() == cod) {
				if (p.getEstado() == Pizza.Estado.Pedida) {
					p.setEstado(Pizza.Estado.Servida);
					System.out.println("¡Pizza " + cod + " servida!");
				} else {
					System.out.println("Esta pizza ya estaba servida.");
				}
				encontrada = true;
				break;
			}
		}

		if (!encontrada) {
			System.out.println("No se encontró ninguna pizza con ese código.");
		}
	}

}
