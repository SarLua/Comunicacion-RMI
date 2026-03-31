import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;

/**
 * Descripción: Implementación del objeto remoto del sistema de notas.
 * Extiende UnicastRemoteObject para ser exportado como objeto remoto RMI
 * e implementa la interfaz Sistema con la lógica de cada servicio.
 */
public class RMI extends UnicastRemoteObject implements Sistema {

    private ArrayList<Estudiante> Estudiantes;

    /**
     * Descripción: Constructor del objeto remoto. Carga la lista de estudiantes
     * desde el archivo de datos al iniciar el servidor.
     * @throws RemoteException Si ocurre un error al exportar el objeto remoto.
     */
    public RMI() throws RemoteException {
        Estudiantes = new ArrayList<>();
        Estudiantes = Utils.cargarEstudiantes("Datos.txt");
    }

    /**
     * Descripción: Busca un estudiante en la lista por nombre o apellido,
     * ignorando diferencias entre mayúsculas y minúsculas.
     * @param nombre Nombre o apellido del estudiante a buscar.
     * @return El objeto Estudiante encontrado, o null si no existe.
     */
    private Estudiante encontrarEst(String nombre) {
        for (Estudiante e : Estudiantes)
            if (e.getNombre().equalsIgnoreCase(nombre) || e.getApellido().equalsIgnoreCase(nombre))
                return e;
        return null;
    }

    /**
     * Descripción: Método remoto que calcula y retorna el promedio de las
     * evaluaciones de un estudiante buscado por nombre o apellido.
     * @param nombre Nombre o apellido del estudiante a consultar.
     * @return Promedio de las notas del estudiante. Retorna 0 si no se encuentra.
     * @throws RemoteException Si ocurre un error en la comunicación remota.
     */
    @Override
    public float promedio(String nombre) throws RemoteException {
        Estudiante e = encontrarEst(nombre);
        if (e != null)
            return calcularProm(e.getNotas());
        return 0;
    }

    /**
     * Descripción: Calcula el promedio aritmético de una lista de notas.
     * @param notas Lista de objetos Nota a promediar.
     * @return Promedio aritmético de los valores de las notas.
     */
    private float calcularProm(ArrayList<Nota> notas) {
        float acumulador = 0;
        for (Nota a : notas) {
            acumulador += a.getValor();
        }
        return acumulador / notas.size();
    }

    /**
     * Descripción: Método remoto que retorna el grupo de trabajo
     * al que pertenece un estudiante buscado por nombre o apellido.
     * @param apellido Nombre o apellido del estudiante a consultar.
     * @return Nombre del grupo del estudiante, o mensaje de error si no se encuentra.
     * @throws RemoteException Si ocurre un error en la comunicación remota.
     */
    @Override
    public String grupo(String apellido) throws RemoteException {
        Estudiante e = encontrarEst(apellido);
        if (e != null)
            return e.getGrupo();
        return "El estudiante no se encuentra";
    }

    /**
     * Descripción: Método remoto que retorna todas las evaluaciones
     * registradas de un estudiante buscado por nombre o apellido.
     * @param nombre Nombre o apellido del estudiante a consultar.
     * @return String con cada evaluación en una línea, o mensaje de error si no se encuentra.
     * @throws RemoteException Si ocurre un error en la comunicación remota.
     */
    @Override
    public String evaluaciones(String nombre) throws RemoteException {
        Estudiante e = encontrarEst(nombre);
        String eva = "";
        if (e != null) {
            for (Nota a : e.getNotas()) {
                eva += a + "\n";
            }
            return eva;
        }
        return "El estudiante no se encuentra";
    }
}