import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Utils {

    /**FUNCIONALIDAD:
     * Lee el archivo de texto y retorna una lista de objetos Estudiante.
     * Formato de cada línea: Apellido;Nombre;Grupo;Quiz1;Taller1
     *
     * @param rutaArchivo : Nombre del archivo Datos.txt
     * @return : Lista de estudiantes cargados desde el archivo
     */
    public static ArrayList<Estudiante> cargarEstudiantes(String rutaArchivo) {
        ArrayList<Estudiante> estudiantes = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                linea = linea.trim();

                // Ignorar líneas vacías o comentarios
                if (linea.isEmpty() || linea.startsWith("#")) continue;

                String[] partes = linea.split(";");

                if (partes.length != 5) {
                    System.out.println("Línea con formato incorrecto, se omite: " + linea);
                    continue;
                }

                String apellido = partes[0].trim();
                String nombre   = partes[1].trim();
                String grupo    = partes[2].trim();
                float quiz1     = Float.parseFloat(partes[3].trim());
                float taller1   = Float.parseFloat(partes[4].trim());

                // Construir las notas del estudiante
                ArrayList<Nota> notas = new ArrayList<>();
                notas.add(new Nota("Quiz1", quiz1));
                notas.add(new Nota("Taller1", taller1));

                // Crear y agregar el estudiante a la lista
                estudiantes.add(new Estudiante(nombre, apellido, grupo, notas));
            }

        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }

        return estudiantes;
    }
}