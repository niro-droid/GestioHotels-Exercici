
package gestiohotels_exerciciavaluable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

/**
 * EXERCICI: Gestió de Reserves d'Hotel (Mòdul de Programació — DAM)
 *
 * Esquelet inicial. Implementa TOTA la lògica dins d'aquesta classe
 * (o en altres classes del mateix paquet, sempre que aquesta sigui la
 * classe principal amb el mètode main).
 *
 * IMPORTANT: no canvies el nom del paquet, el nom del fitxer ni el nom
 * de la classe: les proves automàtiques ho requereixen.
 */
public class GestioReservesHotel {

    // TODO: constants del sistema
    //  - Capacitat inicial: Estàndard = 30, Suite = 20, Deluxe = 10
    //  - IVA = 21 (%)

    static final int CAPACITAT_ESTANDARD = 30;
    static final int CAPACITAT_SUITE = 20;
    static final int CAPACITAT_DELUXE = 10;
    static final double IVA = 0.21;

    // TODO: estructures de dades (HashMap, ArrayList...) per a
    //  - Preus habitacions: Estàndard 50€, Suite 100€, Deluxe 150€
    //  - Preus serveis: Esmorzar 10€, Gimnàs 15€, Spa 20€, Piscina 25€
    //  - Disponibilitat per tipus d'habitació
    //  - Reserves (clau = codi de reserva de 3 dígits)

    static HashMap<String, Integer> preusHabitacions = new HashMap<>();
    static HashMap<String, Integer> preusServeis = new HashMap<>();
    static HashMap<String, Integer> disponibilitat = new HashMap<>();

    static HashMap<Integer, String> reserves = new HashMap<>();
    static HashMap<Integer, Double> preusReserves = new HashMap<>();
    static HashMap<Integer, ArrayList<String>> serveisReserves = new HashMap<>();

    static Scanner teclat = new Scanner(System.in);

    public static void main(String[] args) {

        inicialitzarPreus();

        // TODO: bucle amb el menú de 6 opcions fins que l'usuari triï 6 (Sortir)

        int opcio = 0;

        while (opcio != 6) {
            mostrarMenu();
            opcio = teclat.nextInt();
            gestionarOpcio(opcio);
        }
    }

    // TODO: implementa, com a mínim, aquestes funcions:
    //  inicialitzarPreus(), mostrarMenu(), gestionarOpcio(int),
    //  reservarHabitacio(), alliberarHabitacio(), consultarDisponibilitat(),
    //  obtindreReserva(), obtindreReservaPerTipus(), calcularPreuTotal(),
    //  generarCodiReserva()

    static void inicialitzarPreus() {

        preusHabitacions.put("Estandard", 50);
        preusHabitacions.put("Suite", 100);
        preusHabitacions.put("Deluxe", 150);

        preusServeis.put("Esmorzar", 10);
        preusServeis.put("Gimnas", 15);
        preusServeis.put("Spa", 20);
        preusServeis.put("Piscina", 25);

        disponibilitat.put("Estandard", CAPACITAT_ESTANDARD);
        disponibilitat.put("Suite", CAPACITAT_SUITE);
        disponibilitat.put("Deluxe", CAPACITAT_DELUXE);
    }

    static void mostrarMenu() {

        System.out.println("===== Gestio de Reserves d'Hotel =====");
        System.out.println("1. Reservar una habitacio");
        System.out.println("2. Alliberar una habitacio");
        System.out.println("3. Consultar disponibilitat");
        System.out.println("4. Consultar dades d'una reserva");
        System.out.println("5. Consultar reserves per tipus");
        System.out.println("6. Sortir");
        System.out.print("Selecciona una opcio: ");
    }

    static void gestionarOpcio(int opcio) {

        switch (opcio) {

            case 1:
                reservarHabitacio();
                break;

            case 2:
                alliberarHabitacio();
                break;

            case 3:
                consultarDisponibilitat();
                break;

            case 4:
                obtindreReserva();
                break;

            case 5:
                obtindreReservaPerTipus();
                break;

            case 6:
                System.out.println("Adeu!");
                break;

            default:
                System.out.println("Opcio incorrecta");
                break;
        }
    }

    static void consultarDisponibilitat() {

        int lliuresEstandard = disponibilitat.get("Estandard");
        int lliuresSuite = disponibilitat.get("Suite");
        int lliuresDeluxe = disponibilitat.get("Deluxe");

        int ocupadesEstandard = CAPACITAT_ESTANDARD - lliuresEstandard;
        int ocupadesSuite = CAPACITAT_SUITE - lliuresSuite;
        int ocupadesDeluxe = CAPACITAT_DELUXE - lliuresDeluxe;

        System.out.println("----- Disponibilitat -----");

        System.out.println("Estandard: " + lliuresEstandard + " lliures, " + ocupadesEstandard + " ocupades");
        System.out.println("Suite: " + lliuresSuite + " lliures, " + ocupadesSuite + " ocupades");
        System.out.println("Deluxe: " + lliuresDeluxe + " lliures, " + ocupadesDeluxe + " ocupades");
    }

    static void reservarHabitacio() {

        String[] tipusHabitacions = {"Estandard", "Suite", "Deluxe"};
        String[] tipusServeis = {"Esmorzar", "Gimnas", "Spa", "Piscina"};

        System.out.println("----- Reservar habitacio -----");

        for (int i = 0; i < tipusHabitacions.length; i++) {
            System.out.println((i + 1) + ". " + tipusHabitacions[i]
                    + " - " + preusHabitacions.get(tipusHabitacions[i]) + " euros");
        }

        System.out.println("0. Sortir");
        System.out.print("Selecciona una habitacio: ");

        int opcio = teclat.nextInt();

        if (opcio == 0) {
            return;
        }

        if (opcio < 1 || opcio > 3) {
            System.out.println("Opcio incorrecta");
            return;
        }

        String tipus = tipusHabitacions[opcio - 1];

        if (disponibilitat.get(tipus) == 0) {
            System.out.println("No queden habitacions disponibles");
            return;
        }

        ArrayList<String> serveis = new ArrayList<>();

        int opcioServei = -1;

        while (opcioServei != 0) {

            System.out.println("----- Serveis addicionals -----");

            for (int i = 0; i < tipusServeis.length; i++) {
                System.out.println((i + 1) + ". " + tipusServeis[i]
                        + " - " + preusServeis.get(tipusServeis[i]) + " euros");
            }

            System.out.println("0. Sortir");
            System.out.print("Selecciona un servei: ");

            opcioServei = teclat.nextInt();

            if (opcioServei >= 1 && opcioServei <= 4) {

                String servei = tipusServeis[opcioServei - 1];

                if (serveis.contains(servei)) {
                    System.out.println("Aquest servei ja esta afegit");
                } else {
                    serveis.add(servei);
                    System.out.println("Servei afegit: " + servei);
                }

            } else if (opcioServei != 0) {
                System.out.println("Opcio incorrecta");
            }
        }

        double preuTotal = calcularPreuTotal(tipus, serveis);

        int codi = generarCodiReserva();

        reserves.put(codi, tipus);
        preusReserves.put(codi, preuTotal);
        serveisReserves.put(codi, serveis);

        int lliures = disponibilitat.get(tipus);
        disponibilitat.put(tipus, lliures - 1);

        System.out.println("Reserva creada");
        System.out.println("Codi de reserva: " + codi);
        System.out.println("Habitacio seleccionada: " + tipus);
        System.out.println("Serveis: " + serveis);
        System.out.printf("Preu total: %.2f euros%n", preuTotal);
    }

    static double calcularPreuTotal(String tipus, ArrayList<String> serveis) {

        double preu = preusHabitacions.get(tipus);

        for (int i = 0; i < serveis.size(); i++) {
            preu = preu + preusServeis.get(serveis.get(i));
        }

        preu = preu + preu * IVA;

        return preu;
    }

    static int generarCodiReserva() {

        int codi = (int) (Math.random() * 900) + 100;

        while (reserves.containsKey(codi)) {
            codi = (int) (Math.random() * 900) + 100;
        }

        return codi;
    }

    static void alliberarHabitacio() {

        System.out.println("----- Alliberar habitacio -----");
        System.out.println("0. Sortir");
        System.out.print("Introdueix el codi de reserva: ");

        int codi = teclat.nextInt();

        if (codi == 0) {
            return;
        }

        if (reserves.containsKey(codi)) {

            String tipus = reserves.get(codi);

            reserves.remove(codi);
            preusReserves.remove(codi);
            serveisReserves.remove(codi);

            int lliures = disponibilitat.get(tipus);
            disponibilitat.put(tipus, lliures + 1);

            System.out.println("Habitacio alliberada");

        } else {

            System.out.println("Codi de reserva no trobat.");
        }
    }

    static void obtindreReserva() {

        System.out.println("----- Consultar reserva -----");
        System.out.println("0. Sortir");
        System.out.print("Introdueix el codi de reserva: ");

        int codi = teclat.nextInt();

        if (codi == 0) {
            return;
        }

        if (reserves.containsKey(codi)) {

            String tipus = reserves.get(codi);
            double preu = preusReserves.get(codi);
            ArrayList<String> serveis = serveisReserves.get(codi);

            System.out.println("Codi de reserva: " + codi);
            System.out.println("Tipus d'habitacio: " + tipus);
            System.out.println("Serveis: " + serveis);
            System.out.printf("Preu total: %.2f euros%n", preu);

        } else {

            System.out.println("Codi de reserva no trobat.");
        }
    }

    static void obtindreReservaPerTipus() {

        String[] tipusHabitacions = {"Estandard", "Suite", "Deluxe"};

        System.out.println("----- Consultar reserves per tipus -----");
        System.out.println("1. Estandard");
        System.out.println("2. Suite");
        System.out.println("3. Deluxe");
        System.out.println("0. Sortir");
        System.out.print("Selecciona un tipus: ");

        int opcio = teclat.nextInt();

        if (opcio == 0) {
            return;
        }

        if (opcio < 1 || opcio > 3) {
            System.out.println("Opcio incorrecta");
            return;
        }

        String tipus = tipusHabitacions[opcio - 1];

        boolean trobada = false;

        System.out.println("Reserves de tipus: " + tipus);

        for (int codi : reserves.keySet()) {

            if (reserves.get(codi).equals(tipus)) {

                System.out.println("Codi de reserva: " + codi);
                System.out.println("Tipus d'habitacio: " + tipus);
                System.out.println("Serveis: " + serveisReserves.get(codi));
                System.out.printf("Preu total: %.2f euros%n", preusReserves.get(codi));
                System.out.println("--------------------");

                trobada = true;
            }
        }

        if (!trobada) {
            System.out.println("No hi ha reserves d'aquest tipus");
        }
    }
}
