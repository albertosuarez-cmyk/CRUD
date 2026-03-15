package ej3;

public class Pizza {

	public enum Tamaño {
		Mediana, Familiar
	};

	public enum Tipo {
		Margarita, CuatroQuesos, Funghi
	};

	public enum Estado {
		Pedida, Servida
	};

	private int codigo;
	private Tamaño tamaño;
	private Tipo tipo;
	private Estado estado;

	Pizza(int codigo, Tamaño tamaño, Tipo tipo) {
		setCodigo(codigo);
		setTamaño(tamaño);
		setTipo(tipo);
		this.estado = Estado.Servida;
	}

	public void setCodigo(int codigo) {
		if (codigo > 0) {
			this.codigo = codigo;
		} else {
			System.out.println("Código no disponible");
		}
	}

	public void setTamaño(Tamaño tamaño) {
		if (tamaño != null) {
			this.tamaño = tamaño;
		} else {
			System.out.println("Tamaño no disponible");
		}
	}

	public void setTipo(Tipo tipo) {
		if (tipo != null) {
			this.tipo = tipo;
		} else {
			System.out.println("Tipo no disponible");
		}
	}

	public void setEstado(Estado estado) {
		if (estado != null) {
			this.estado = estado;
		} else {
			System.out.println("Estado no disponible");
		}
	}

	public int getCodigo() {
		return this.codigo;
	}

	public Tamaño getTamaño() {
		return this.tamaño;
	}

	public Estado getEstado() {
		return this.estado;
	}

	public Tipo getTipo() {
		return this.tipo;
	}

	public String toString() {
		return "Codigo: " + codigo + " | Tamaño: " + tamaño + " | Estado: " + estado + " | Tipo: " + tipo;
	}

	public boolean similar(Object obj) {
		if (this == obj) {
			return true;
		} else {
			return false;
		}
	}

}
