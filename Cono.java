package Apartado2;

import javax.swing.JOptionPane;

/**
 * Clase que representa un cubo y permite calcular el área base y volumen de éste
 */
public class Cono {

	private float altura, radio;
	
	/**
	 * Constructor del cono
	 * @param altura valor de la altura
	 * @param radio valor del radio
	 */
	public Cono(float altura, float radio) {
		this.altura = altura;
		this.radio = radio;
	}

	/**
	 * Obtiene el valor de altura
	 * @return altura del cono
	 */
	public float getAltura() {
		return radio;
	}

	/**
	 * Modifica el vlaor de altura
	 * @param altura nuevo valor de altura
	 */
	public void setAltura(float altura) {
		this.radio = altura;
	}
	
	/**
	 * Obtiene el valor de radio
	 * @return radio del cono
	 */
	public float getRadio() {
		return radio;
	}

	/**
	 * Modifica el vlaor de radio
	 * @param radio nuevo valor de radio
	 */
	public void setRadio(float radio) {
		this.radio = radio;
	}
	
	/**
	 * Calcula el área base
	 */
	public float calcularAreaBase() {
		return (float) (Math.PI*radio*radio);
	}
	
	/**
	 * Calcula el volumen
	 */
	public float calcularVolumen() {
		return (float) ((Math.PI*3*3*4)/3);
	}
	
	/**
	 * Solicita la altura del cono al usuario
	 */
	public void solicitarAltura() {
		boolean valido = false;
		
		while(!valido) {
			String h = JOptionPane.showInputDialog(null, "Introduzca la altura del cono:", "Altura del cono",
					JOptionPane.QUESTION_MESSAGE);
			if(h == null) {
				JOptionPane.showMessageDialog(null, "Operación cancelada :(", "Cancelado", JOptionPane.ERROR_MESSAGE);
				return;
			} else if (h.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Introduzca un valor >:(", "Error: Campo vacío", JOptionPane.ERROR_MESSAGE);
			} else {
				try {
					this.altura = Float.parseFloat(h);
					if(this.altura <= 0) {
						JOptionPane.showMessageDialog(null, "No puedes crear un cono con dimensiones negativas o iguales a cero",
								"Error: Número menor a 1", JOptionPane.ERROR_MESSAGE);
					} else {
						valido = true;
					}
				} catch (NumberFormatException e) {
					JOptionPane.showMessageDialog(null, "Eso no es un número -_-", "Error: Valor inesperado", JOptionPane.ERROR_MESSAGE);
				}
		}
		
		}
	}
	
	/**
	 * Solicita el radio al usuario
	 */
	public void solicitarRadio() {
		boolean valido = false;
		
		while(!valido) {
			String r = JOptionPane.showInputDialog(null, "Introduzca el radio del cono:", "Radio del cono",
					JOptionPane.QUESTION_MESSAGE);
			if(r == null) {
				JOptionPane.showMessageDialog(null, "Operación cancelada :(", "Cancelado", JOptionPane.ERROR_MESSAGE);
				return;
			} else if (r.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Introduzca un valor >:(", "Error: Campo vacío", JOptionPane.ERROR_MESSAGE);
			} else {
				try {
					this.radio = Float.parseFloat(r);
					if(this.radio <= 0) {
						JOptionPane.showMessageDialog(null, "No puedes crear un cono con dimensiones negativas o iguales a cero",
								"Error: Número menor a 1", JOptionPane.ERROR_MESSAGE);
					} else {
						valido = true;
					}
				} catch (NumberFormatException e) {
					JOptionPane.showMessageDialog(null, "Eso no es un número -_-", "Error: Valor inesperado", JOptionPane.ERROR_MESSAGE);
				}
		}
		
		}
	}
	
	
	
	/**
	 * Muestra el área base del cono
	 */
	public void imprimirAreaBase() {
		JOptionPane.showMessageDialog(null, "Área base del cono: "+calcularAreaBase(), "Área base del cono", JOptionPane.INFORMATION_MESSAGE);
	}
	
	/**
	 * Muestra el volumen del cono
	 */
	public void imprimirVolumen() {
		JOptionPane.showMessageDialog(null, "Volumen del cono: "+calcularVolumen(), "Volumen del cono", JOptionPane.INFORMATION_MESSAGE);
	}
	
}
