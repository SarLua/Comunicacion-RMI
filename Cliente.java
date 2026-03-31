import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;
import javax.swing.*;

/**
 * Descripción: Clase principal del cliente RMI.
 * Se conecta al servidor remoto en el puerto 2049 y permite al usuario
 * consultar información de los estudiantes a través de un menú gráfico.
 */
public class Cliente {

    /**
     * Descripción: Punto de entrada del cliente. Establece la conexión con el
     * servidor RMI y presenta un menú interactivo para invocar los métodos remotos.
     * @param args Argumentos de línea de comandos (no utilizados).
     */
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        try {
            Registry regis = LocateRegistry.getRegistry("192.168.10.X", 2049);
            Sistema si = (Sistema) Naming.lookup("//192.168.10.X:2049/Sistema");

            while (true) {
                String menu = JOptionPane.showInputDialog(
                    "Sistema de Notas \n Bienvenido\n"
                    + "1..... Promedio \n"
                    + "2..... Grupo \n"
                    + "3..... Evaluaciones \n \n"
                    + "Cancelar para salir \n\n"
                );

                if (menu == null) break;

                String nombre;
                switch (menu) {
                    case "1":
                        /**
                         * Descripción: Solicita un nombre o apellido e invoca el método
                         * remoto promedio() para obtener el promedio del estudiante.
                         */
                        nombre = JOptionPane.showInputDialog("Ingrese el nombre o apellido");
                        JOptionPane.showMessageDialog(null, "El promedio del estudiante " + nombre + " es: " + si.promedio(nombre));
                        break;
                    case "2":
                        /**
                         * Descripción: Solicita un nombre o apellido e invoca el método
                         * remoto grupo() para obtener el grupo del estudiante.
                         */
                        nombre = JOptionPane.showInputDialog("Ingrese el nombre o apellido");
                        JOptionPane.showMessageDialog(null, "El grupo al que pertenece el estudiante " + nombre + " es: " + si.grupo(nombre));
                        break;
                    case "3":
                        /**
                         * Descripción: Solicita un nombre o apellido e invoca el método
                         * remoto evaluaciones() para listar las notas del estudiante.
                         */
                        nombre = JOptionPane.showInputDialog("Ingrese el nombre o apellido");
                        JOptionPane.showMessageDialog(null, "Evaluaciones del estudiante " + nombre + ": " + si.evaluaciones(nombre));
                        break;
                    default:
                        break;
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Servidor sin armonia: " + e);
        }
    }
}