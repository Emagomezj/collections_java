package universidad;

public class Curso {
    private String codigo;
    private String nombre;
    private Profesor profesor;

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public Profesor getProfesor() { return profesor; }

    // setProfesor: mantiene invariante bidireccional
    public void setProfesor(Profesor p) {
        if (this.profesor == p) return;

        // quitar de profesor antiguo
        if (this.profesor != null) {
            Profesor antiguo = this.profesor;
            this.profesor = null; // desconectar antes de llamar para evitar bucles
            antiguo.getCursos().remove(this);
        }

        // asignar nuevo profesor
        this.profesor = p;
        if (p != null && !p.getCursos().contains(this)) {
            p.getCursos().add(this);
        }
    }

    public void mostrarInfo() {
        String nombreProf = (profesor != null) ? profesor.getNombre() : "(sin profesor)";
        System.out.printf("Curso[codigo=%s, nombre=%s, profesor=%s]\n", codigo, nombre, nombreProf);
    }
}
