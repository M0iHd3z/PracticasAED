import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<InstanciaTeno> lista = new ArrayList<>();
        int opcion;
        do {
            System.out.println("1. Leer fichero CSV");
            System.out.println("2. Hacer copia de seguridad");
            System.out.println("3. Calcular máximo porcentaje personas/coche");
            System.out.println("4. Escribir maxDaily.dat");
            System.out.println("5. Añadir lugar");
            System.out.println("6. Ver lugar por posición");
            System.out.println("7. Ver todos los lugares");
            System.out.println("8. Modificar lugar");
            System.out.println("9. Salir");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    lista = GestorBinario.leerFichero("vehiculos.csv");
                    System.out.println("Registros cargados: " + lista.size());
                    break;
                case 2:
                    if (GestorBinario.hacerCopiaSeguridad(lista)) {
                        System.out.println("Copia de seguridad realizada.");
                    } else {
                        System.out.println("Error al realizar la copia.");
                    }
                    break;
                case 3:
                    AnalisisDatos.minPorcentajeGente();
                    break;
                case 4:
                    if (AnalisisDatos.escribirMaxCochesDiario(lista)) {
                        System.out.println("Fichero maxDaily.dat escrito.");
                    } else {
                        System.out.println("Error al escribir fichero.");
                    }
                    break;
                case 5:
                    System.out.print("Lugar: ");
                    String lugar = sc.nextLine();
                    System.out.print("Número de gente: ");
                    int numGente = sc.nextInt();
                    System.out.print("Dinero recaudado: ");
                    float dinero = sc.nextFloat();
                    sc.nextLine();
                    LugarTenerife lt = new LugarTenerife(lugar, numGente, dinero);
                    if (GestorAleatorio.guardarLugar(lt)) {
                        System.out.println("Lugar guardado.");
                    } else {
                        System.out.println("Error al guardar.");
                    }
                    break;
                case 6:
                    System.out.print("Posición: ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    GestorAleatorio.verLugar(pos);
                    break;
                case 7:
                    GestorAleatorio.verTodosLugares();
                    break;
                case 8:
                    System.out.print("Posición: ");
                    int posMod = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nuevo lugar: ");
                    String nuevoLugar = sc.nextLine();
                    System.out.print("Número de gente: ");
                    int nuevoNum = sc.nextInt();
                    System.out.print("Dinero recaudado: ");
                    float nuevoDinero = sc.nextFloat();
                    sc.nextLine();
                    LugarTenerife nuevoLt = new LugarTenerife(nuevoLugar, nuevoNum, nuevoDinero);
                    if (GestorAleatorio.modificarLugar(posMod, nuevoLt)) {
                        System.out.println("Lugar modificado.");
                    } else {
                        System.out.println("Error al modificar.");
                    }
                    break;
                case 9:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 9);
    }
}
