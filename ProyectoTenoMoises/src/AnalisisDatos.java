import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AnalisisDatos {

    public static void minPorcentajeGente() {
        ArrayList<InstanciaTeno> lista = GestorBinario.leerCopiaSeguridad();
        double maxRatio = 0;
        InstanciaTeno mejor = null;
        for (InstanciaTeno i : lista) {
            if (i.getCoches() > 0) {
                double ratio = (double) i.getPersonas() / i.getCoches();
                if (ratio > maxRatio) {
                    maxRatio = ratio;
                    mejor = i;
                }
            }
        }
        if (mejor != null) {
            System.out.println("Máximo porcentaje personas/coche: " + maxRatio + " en " + mejor.getFecha());
        } else {
            System.out.println("No se pudo calcular el porcentaje.");
        }
    }

    public static boolean escribirMaxCochesDiario(ArrayList<InstanciaTeno> lista) {
        Map<LocalDate, Integer> maxPorDia = new HashMap<>();
        for (InstanciaTeno i : lista) {
            LocalDate fecha = i.getFecha().toLocalDate();
            maxPorDia.put(fecha, Math.max(maxPorDia.getOrDefault(fecha, 0), i.getCoches()));
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("maxDaily.dat"))) {
            oos.writeObject(maxPorDia);
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}
