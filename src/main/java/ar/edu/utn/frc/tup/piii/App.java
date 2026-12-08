package ar.edu.utn.frc.tup.piii;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

/**
 * Hello Map!
 *
 */
public class App {

    /**
     * This is the main program
     *
     */
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. */
        Scanner scan = new Scanner(System.in);
        int cantidadEntradas = scan.nextInt();
        scan.nextLine();

        Map<String, String> Telefonos = new HashMap<>();
        for(int i = 0 ; i < cantidadEntradas ; i++) {

            String nombre = scan.nextLine();
            String numero = scan.nextLine();
            if (!nombre.isEmpty() && !numero.isEmpty()) {
                if (numero.matches("\\d{8}")) {
                    Telefonos.put(nombre, numero);
                }
            }
        }
        while (scan.hasNextLine()) {
            String consulta = scan.nextLine();
            String resultado = Telefonos.get(consulta);
            if (resultado != null) {
                System.out.println(consulta + "=" + resultado);
            } else {
                System.out.println("Not found");
            }
        }
    }

}
