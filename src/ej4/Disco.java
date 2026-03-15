package ej4;

import java.util.Objects;

public class Disco {
    private String codigo;
    private String autor;
    private String titulo;
    private int duracion; // en segundos
    private String genero;

    // Constructor completo
    public Disco(String codigo, String autor, String titulo, int duracion, String genero) {
        setCodigo(codigo);
        setAutor(autor);
        setTitulo(titulo);
        setDuracion(duracion);
        setGenero(genero);
    }

    // Getters y Setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public int getDuracion() { return duracion; }
    public void setDuracion(int duracion) { this.duracion = duracion; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    @Override
    public String toString() {
        return String.format("| %-6s | %-15s | %-20s | %3d min | %-8s |", 
                codigo, autor, titulo, duracion, genero);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Disco disco = (Disco) o;
        return Objects.equals(codigo, disco.codigo);
    }
}