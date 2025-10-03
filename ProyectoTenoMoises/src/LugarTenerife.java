import java.io.Serializable;

public class LugarTenerife implements Serializable {
    private String lugar;
    private int numGente;
    private float dineroRecaudado;

    public LugarTenerife(String lugar, int numGente, float dineroRecaudado) {
        if (lugar.length() > 10) {
            this.lugar = lugar.substring(0, 10);
        } else {
            this.lugar = String.format("%-10s", lugar);
        }
        this.numGente = numGente;
        this.dineroRecaudado = dineroRecaudado;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        if (lugar.length() > 10) {
            this.lugar = lugar.substring(0, 10);
        } else {
            this.lugar = String.format("%-10s", lugar);
        }
    }

    public int getNumGente() {
        return numGente;
    }

    public void setNumGente(int numGente) {
        this.numGente = numGente;
    }

    public float getDineroRecaudado() {
        return dineroRecaudado;
    }

    public void setDineroRecaudado(float dineroRecaudado) {
        this.dineroRecaudado = dineroRecaudado;
    }

    @Override
    public String toString() {
        return "LugarTenerife{" +
                "lugar='" + lugar + '\'' +
                ", numGente=" + numGente +
                ", dineroRecaudado=" + dineroRecaudado +
                '}';
    }
}