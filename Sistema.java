import java.rmi.*;

/**
 * Descripción: Interfaz remota del sistema de gestión de notas.
 * Define los métodos remotos disponibles para los clientes RMI.
 */
public interface Sistema extends Remote {

    /**
     * Descripción: Calcula el promedio de las evaluaciones de un estudiante.
     * @param nombre Nombre o apellido del estudiante a consultar.
     * @return Promedio de las notas del estudiante. Retorna 0 si no se encuentra.
     * @throws RemoteException Si ocurre un error en la comunicación remota.
     */
    public float promedio(String nombre) throws RemoteException;

    /**
     * Descripción: Retorna el grupo de trabajo al que pertenece un estudiante.
     * @param nombre Nombre o apellido del estudiante a consultar.
     * @return Nombre del grupo del estudiante. Retorna mensaje de error si no se encuentra.
     * @throws RemoteException Si ocurre un error en la comunicación remota.
     */
    public String grupo(String nombre) throws RemoteException;

    /**
     * Descripción: Retorna las evaluaciones realizadas por un estudiante.
     * @param nombre Nombre o apellido del estudiante a consultar.
     * @return Lista de evaluaciones del estudiante en formato String. Retorna mensaje de error si no se encuentra.
     * @throws RemoteException Si ocurre un error en la comunicación remota.
     */
    public String evaluaciones(String nombre) throws RemoteException;
}