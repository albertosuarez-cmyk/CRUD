package ej1;

public class Alumno {
	
	private String nombre;
	private double nota;

	public Alumno(String nombre, double nota) {
		setNombre(nombre);
		setNota(nota);
	}

	//GETS SETS
	public void setNombre(String nombre) {
		if (nombre != null & nombre != "") {
			this.nombre = nombre;
		}
	}

	public void setNota(double nota) {
		if (nota >= 0 && nota <= 10) {
			this.nota = nota;
		}
	}

	public String getNombre() {
		return nombre;
	}

	public double getNota() {
		return nota;
	}

	@Override
	public String toString() {
		return "Nombre: " + nombre + " | Nota: " + nota;
	}
}