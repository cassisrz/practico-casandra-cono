package Apartado2;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class MainCono {

    public static void main(final String[] args) {

        /** ArrayList que almacenará la información de los conos */
        ArrayList<Cono> conos = new ArrayList<>();

        /** Bucle para pedir la info de todos los conos */
        for (int i = 0; i < 4; i++) {
        	Cono cono = new Cono(0, i);
            cono.solicitarAltura();
            cono.solicitarRadio();
            conos.add(cono);
        }

        /** String resultado para mostrar los resultados */
        String resultado = "Resultados:\n\n";

        for (int i = 0; i < conos.size(); i++) {
        	Cono c = conos.get(i);

            resultado += "Cono " + (i + 1) +
                    "\nAltura: " + c.getAltura() +
                    "\nRadio: "+ c.getRadio()+
                    "\nÁrea base: " + c.calcularAreaBase() +
                    "\nVolumen: " + c.calcularVolumen() +
                    "\n----------------------\n";
        }

        JOptionPane.showMessageDialog(null, resultado);

        /** Calcula el cono con mayor volumen */
        Cono mayor = conos.get(0);

        for (Cono c : conos) {
            if (c.calcularVolumen() > mayor.calcularVolumen()) {
                mayor = c;
            }
        }

        JOptionPane.showMessageDialog(null,
                "Cono con mayor volumen:\n\n" +
                        "Altura: " + mayor.getAltura() +
                        "\nRadio: " +mayor.getRadio()+
                        "\nVolumen: " + mayor.calcularVolumen());
    }
}
