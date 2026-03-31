import java.util.ArrayList;

public class Estudiante {
    private String nombre;
    private String apellido;
    private String grupo;
    private ArrayList<Nota> notas;

    public Estudiante(String nombre, String apellido, String grupo, ArrayList<Nota> notas) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.grupo = grupo;
        this.notas = notas;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getGrupo() { return grupo; }
    public void setGrupo(String grupo) { this.grupo = grupo; }

    public ArrayList<Nota> getNotas() { return notas; }
    public void setNotas(ArrayList<Nota> notas) { this.notas = notas; }
}
