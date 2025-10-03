import java.io.Serializable;
import java.time.LocalDateTime;

public class InstanciaTeno implements Serializable {
    private LocalDateTime fecha;
    private int personas;
    private int coches;

    public InstanciaTeno(LocalDateTime fecha, int personas, int coches) {
        this.fecha = fecha;
        this.personas = personas;
        this.coches = coches;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public int getPersonas() {
        return personas;
    }

    public void setPersonas(int personas) {
        this.personas = personas;
    }

    public int getCoches() {
        return coches;
    }

    public void setCoches(int coches) {
        this.coches = coches;
    }

    @Override
    public String toString() {
        return "InstanciaTeno{" +
                "fecha=" + fecha +
                ", personas=" + personas +
                ", coches=" + coches +
                '}';
    }
}