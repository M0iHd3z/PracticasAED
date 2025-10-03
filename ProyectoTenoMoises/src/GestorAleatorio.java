import java.io.IOException;
import java.io.RandomAccessFile;

public class GestorAleatorio {

    private static final int TAM_LUGAR = 10;
    private static final int TAM_REGISTRO = 28;

    public static boolean guardarLugar(LugarTenerife lt) {
        try (RandomAccessFile raf = new RandomAccessFile("lugaresT.dat", "rw")) {
            raf.seek(raf.length());
            escribirLugar(raf, lt);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public static void verLugar(int posicion) {
        try (RandomAccessFile raf = new RandomAccessFile("lugaresT.dat", "r")) {
            long numRegistros = raf.length() / TAM_REGISTRO;
            if (posicion < 0 || posicion >= numRegistros) {
                System.out.println("Posición no válida. Hay " + numRegistros + " registros.");
                return;
            }
            raf.seek(posicion * TAM_REGISTRO);
            LugarTenerife lt = leerLugar(raf);
            System.out.println(lt);
        } catch (IOException e) {
            System.out.println("Error al leer el fichero.");
        }
    }

    public static void verTodosLugares() {
        try (RandomAccessFile raf = new RandomAccessFile("lugaresT.dat", "r")) {
            long numRegistros = raf.length() / TAM_REGISTRO;
            for (int i = 0; i < numRegistros; i++) {
                raf.seek(i * TAM_REGISTRO);
                LugarTenerife lt = leerLugar(raf);
                System.out.println(lt);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el fichero.");
        }
    }

    public static boolean modificarLugar(int posicion, LugarTenerife lt) {
        try (RandomAccessFile raf = new RandomAccessFile("lugaresT.dat", "rw")) {
            long numRegistros = raf.length() / TAM_REGISTRO;
            if (posicion < 0 || posicion >= numRegistros) {
                return false;
            }
            raf.seek(posicion * TAM_REGISTRO);
            escribirLugar(raf, lt);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private static void escribirLugar(RandomAccessFile raf, LugarTenerife lt) throws IOException {
        String lugar = lt.getLugar();
        for (int i = 0; i < TAM_LUGAR; i++) {
            raf.writeChar(lugar.charAt(i));
        }
        raf.writeInt(lt.getNumGente());
        raf.writeFloat(lt.getDineroRecaudado());
    }

    private static LugarTenerife leerLugar(RandomAccessFile raf) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < TAM_LUGAR; i++) {
            sb.append(raf.readChar());
        }
        int numGente = raf.readInt();
        float dinero = raf.readFloat();
        return new LugarTenerife(sb.toString().trim(), numGente, dinero);
    }
}
