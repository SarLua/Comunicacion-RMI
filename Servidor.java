import java.rmi.registry.Registry;
import javax.swing.JOptionPane;

/**
 * Descripción: Clase principal del servidor RMI.
 * Crea el registro RMI en el puerto 2049, registra el objeto remoto
 * y notifica al usuario cuando el servidor está listo para recibir conexiones.
 */
public class Servidor {

    /**
     * Descripción: Punto de entrada del servidor. Inicializa el registro RMI,
     * vincula el objeto remoto y muestra el estado del servidor.
     * @param args Argumentos de línea de comandos (no utilizados).
     */
    public static void main(String args[]) {
        try {
            Registry r = java.rmi.registry.LocateRegistry.createRegistry(2049);
            r.rebind("Sistema", new RMI());
            JOptionPane.showMessageDialog(null, "Servidor en sintonia");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en la sintonia" + e);
        }
    }
}
