import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class GestorBinario {

    public static ArrayList<InstanciaTeno> leerFichero(String fichero) {
        ArrayList<InstanciaTeno> lista = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(Paths.get(fichero))) {
            String linea;
            boolean primera = true;
            while ((linea = br.readLine()) != null) {

                // para lo de la cabecera

                if (primera) {
                    primera = false;
                    continue;
                }
                linea = linea.replace("\uFEFF", "").trim();
                if (linea.isEmpty()) continue;
                String[] partes = linea.split(";");
                if (partes.length == 3) {
                    LocalDateTime fecha = LocalDateTime.parse(partes[0].trim());
                    int personas = Integer.parseInt(partes[1].trim());
                    int coches = Integer.parseInt(partes[2].trim());
                    lista.add(new InstanciaTeno(fecha, personas, coches));
                }
                //?
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public static boolean hacerCopiaSeguridad(ArrayList<InstanciaTeno> lista) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("TenoCars.dat"))) {
            oos.writeObject(lista);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public static ArrayList<InstanciaTeno> leerCopiaSeguridad() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("TenoCars.dat"))) {
            return (ArrayList<InstanciaTeno>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }
}
