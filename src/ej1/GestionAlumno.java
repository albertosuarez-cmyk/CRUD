package ej1;

import java.util.ArrayList;

public class GestionAlumno {
	
	private ArrayList<Alumno> listaAlumnos;
	
	public GestionAlumno() {
        this.listaAlumnos = new ArrayList<>();
    }
	
	public void listarAlumnos() {
        if (listaAlumnos.isEmpty()) {
            System.out.println("No hay alumnos registrados.");
        } else {
            for (Alumno a : listaAlumnos) {
                System.out.println(a);
            }
        }
    }
	
	public void añadirAlumno(Alumno a) {
        listaAlumnos.add(a);
    }
	
	public boolean modificarNota(String nombre, double nuevaNota) {
        for (Alumno a : listaAlumnos) {
            if (a.getNombre().equalsIgnoreCase(nombre)) {
                a.setNota(nuevaNota);
                return true;
            }
        }
        return false;
    }
	
	public boolean borrarAlumno(String nombre) {
        return listaAlumnos.removeIf(a -> a.getNombre().equalsIgnoreCase(nombre));
    }
	
}
