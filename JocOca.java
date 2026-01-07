import java.util.Scanner;

public class JocOca {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomsJugadors = null;
        boolean sortir = false;

        System.out.println("Benvingut al Joc de l'Oca!");

        while (!sortir) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Configurar Jugadors (2-4)");
            System.out.println("2. Començar Partida");
            System.out.println("3. Sortir");
            System.out.print("Tria una opció: ");
            
            int opcio = sc.nextInt();
            sc.nextLine(); 

            switch (opcio) {
                case 1:
                    int num = configurarNombre(sc);
                    nomsJugadors = registrarNoms(sc, num);
                    break;
                case 2:
                    if (nomsJugadors == null) {
                        System.out.println("Error: Primer has de configurar els jugadors!");
                    } else {
                        jugarPartida(sc, nomsJugadors);
                    }
                    break;
                case 3:
                    System.out.println("Gràcies per jugar!");
                    sortir = true;
                    break;
                default:
                    System.out.println("Opció no vàlida.");
            }
        }
        sc.close();
    }

    public static int configurarNombre(Scanner sc) {
    int num = 0;
    boolean entradaValida = false;

    while (!entradaValida) {
        try {
            System.out.print("Introdueix el nombre de jugadors (2-4): ");
            String input = sc.nextLine(); // Llegim com a String per evitar errors de buffer
            num = Integer.parseInt(input); // Intentem convertir a número

            if (num >= 2 && num <= 4) {
                entradaValida = true; // Si està entre 2 i 4, sortim del bucle
            } else {
                System.out.println("Error: El nombre de jugadors ha de ser entre 2 i 4.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Has d'introduir un número sencer, no lletres.");
        }
    }
    return num;
    }

    public static String[] registrarNoms(Scanner sc, int num) {
        String[] noms = new String[num]; 
        for (int i = 0; i < num; i++) {
            System.out.print("Nom del jugador " + (i + 1) + ": ");
            noms[i] = sc.nextLine();
        }
        return noms;
    }

    public static void jugarPartida(Scanner sc, String[] noms) {
        int[] posicions = new int[noms.length]; 
        boolean hiHaGuanyador = false; // Variable corregida (sense espai)
        int torn = 0;

        while (!hiHaGuanyador) {
            System.out.println("\nÉs el torn del jugador " + (torn + 1) + ", " + noms[torn] + ".");
            System.out.print("escriu 'tiro' per avançar>> ");
            String accio = sc.nextLine();

            if (accio.equalsIgnoreCase("tiro")) {
                int tirada = calcularTirada(posicions[torn]);
                posicions[torn] += tirada;

                // Aplicar regles de les caselles (Oca, Pont, etc.)
                posicions[torn] = comprovarCasella(posicions[torn], noms[torn]);

                if (posicions[torn] >= 63) {
                    System.out.println("\nFELICITATS! " + noms[torn] + " ha arribat al Jardí de l'Oca i guanya!");
                    hiHaGuanyador = true;
                } else {
                    torn = (torn + 1) % noms.length;
                }
            }
        }
    }

    // Mètode per gestionar els daus segons la posició
    public static int calcularTirada(int posicioActual) {
        if (posicioActual >= 60) {
            int d = (int) (Math.random() * 6) + 1;
            System.out.println("Has obtingut un " + d + " (Només un dau per estar a la casella 60+).");
            return d;
        } else {
            int d1 = (int) (Math.random() * 6) + 1;
            int d2 = (int) (Math.random() * 6) + 1;
            int suma = d1 + d2;
            System.out.println("Has obtingut un " + d1 + " i " + d2 + " = " + suma + ".");
            return suma;
        }
    }

    // Mètode per a les caselles especials 
    public static int comprovarCasella(int pos, String nom) {
        // Exemple simplificat de la lògica de l'Oca [cite: 17]
        int[] oques = {5, 9, 14, 18, 23, 27, 32, 36, 41, 45, 50, 54, 59};
        for (int oca : oques) {
            if (pos == oca) {
                System.out.println("Casella " + pos + ": Oca! De oca en oca y tiro porque me toca.");
                // Aquí hauries de sumar el salt a la següent oca
                return pos; 
            }
        }
        
        if (pos == 58) {
            System.out.println("Casella 58: La Mort! Tornes al principi.");
            return 0;
        }

        System.out.println("Estàs a la casella " + pos + ".");
        return pos;
    }
}