package ej5;

public class CuentaCorriente {

	public enum nacionalidad {español, extranjero}
	
	private nacionalidad nacionalida;
	private String dni;
	private String nombre;
	private double saldo;
	
	public CuentaCorriente(String nombre, String dni, double saldo, nacionalidad lugar) {
        setNombre(nombre);
        setDNI(dni);
        setSaldo(saldo);
        setNacionalidad(lugar);
	}
	
	public CuentaCorriente(String dni) {
	    setDNI(dni);
	}
	
	public CuentaCorriente(String dni, double saldo) {
		this.nacionalida = nacionalidad.extranjero;
		this.nombre = "";
		setDNI(dni);
		setSaldo(saldo);
	}
	
	public CuentaCorriente(String dni, String nombre, double saldo) {
		this.nacionalida = nacionalidad.extranjero;
		setDNI(dni);
		setNombre(nombre);
		setSaldo(saldo);
	}
	
	
	public void ingresar(double cantidad) {
        if (cantidad > 0) 
        	this.saldo += cantidad;
    }

    public void retirar(double cantidad) {
        if (cantidad <= saldo) {
        	this.saldo -= cantidad;
        } else {
        	System.out.println();
        }
    }
    
    public String getNombre() { return nombre; }
    
    public void setNombre(String nombre) {
    	if (nombre != null && !nombre.isEmpty()) {
    		this.nombre = nombre;
    	} else {
    		System.out.println("Nombre inválido");
    	}
    	
    }
    
    public double getSaldo() { return saldo; }
    
    public void setSaldo(double saldo) {
    	if (saldo >= 0) {
    		this.saldo = saldo;
    	} else {
    		System.out.println("Saldo inválido");
    	}
    }
    
    public String getDNI() {return dni;}
    
    public void setDNI(String dni) {
    	if (dni != null && !nombre.isEmpty() && dni.length() == 9) {
    		this.dni = dni;
    	} else {
    		System.out.println("DNI inválido");
    	}
    	
    }
    
    public nacionalidad getNacionalidad() { return nacionalida; }
    
    public void setNacionalidad(nacionalidad lugar) {
    	if (lugar != null) {
    		this.nacionalida = lugar;
    	} else {
    		System.out.println("Nacionalidad nula");
    	}
    }
    
    public String toString() {
        return "Titular: " + nombre + " | DNI: " + dni + " | Saldo: " + saldo + "€ | Nacionalidad: " + nacionalida;
    }
    
    public boolean similar(CuentaCorriente cuenta) {
    	boolean iguales = false;
    	if (dni.equals(cuenta.dni) ) {
    		iguales = true;
    	}
    	return iguales;
    }
    
}