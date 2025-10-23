package universidad;

import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String nombre;
    private List<Profesor> profesores;
    private List<Curso> cursos;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.profesores = new ArrayList<>();
        this.cursos = new ArrayList<>();
    }

    public void agregarProfesor(Profesor p) {
        if (buscarProfesorPorId(p.getId()) != null) {
            System.out.println("Profesor con id " + p.getId() + " ya existe.");
            return;
        }
        profesores.add(p);
    }

    public void agregarCurso(Curso c) {
        if (buscarCursoPorCodigo(c.getCodigo()) != null) {
            System.out.println("Curso con codigo " + c.getCodigo() + " ya existe.");
            return;
        }
        cursos.add(c);
    }

    public Profesor buscarProfesorPorId(String id) {
        for (Profesor p : profesores) {
            if (p.getId().equals(id)) return p;
        }
        return null;
    }

    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso c : cursos) {
            if (c.getCodigo().equals(codigo)) return c;
        }
        return null;
    }

    public void asignarProfesorACurso(String codigoCurso, String idProfesor) {
        Curso c = buscarCursoPorCodigo(codigoCurso);
        Profesor p = buscarProfesorPorId(idProfesor);
        if (c == null) {
            System.out.println("No existe curso con codigo " + codigoCurso);
            return;
        }
        if (p == null) {
            System.out.println("No existe profesor con id " + idProfesor);
            return;
        }
        c.setProfesor(p);
    }

    public void listarProfesores() {
        System.out.println("Profesores en la universidad:");
        for (Profesor p : profesores) {
            p.mostrarInfo();
            p.listarCursos();
        }
    }

    public void listarCursos() {
        System.out.println("Cursos en la universidad:");
        for (Curso c : cursos) {
            c.mostrarInfo();
        }
    }

    public boolean eliminarCurso(String codigo) {
        Curso c = buscarCursoPorCodigo(codigo);
        if (c != null) {
            // romper relación con profesor si corresponde
            if (c.getProfesor() != null) {
                c.setProfesor(null);
            }
            cursos.remove(c);
            return true;
        }
        return false;
    }

    public boolean eliminarProfesor(String id) {
        Profesor p = buscarProfesorPorId(id);
        if (p != null) {
            // dejar nulos los cursos que dictaba
            List<Curso> copia = new ArrayList<>(p.getCursos());
            for (Curso c : copia) {
                c.setProfesor(null);
            }
            profesores.remove(p);
            return true;
        }
        return false;
    }

    public void reporteCantidadCursosPorProfesor() {
        System.out.println("Reporte: cantidad de cursos por profesor");
        for (Profesor p : profesores) {
            System.out.printf("%s (%s): %d cursos\n", p.getNombre(), p.getId(), p.getCursos().size());
        }
    }

    public List<Profesor> getProfesores() { return profesores; }
    public List<Curso> getCursos() { return cursos; }
}

