package util;

import java.util.Scanner;

public class InputHelper {

    private static final Scanner scanner = new Scanner(System.in);

    // ─────────────────────────────
    // Lire une chaîne
    // ─────────────────────────────
    public static String lireChaine() {
        return scanner.nextLine();
    }

    // ─────────────────────────────
    // Lire un entier avec validation
    // ─────────────────────────────
    public static int lireEntier() {
        while (!scanner.hasNextInt()) {
            System.out.print("⚠️  Entrez un nombre valide : ");
            scanner.next(); // vider l'entrée invalide
        }
        int valeur = scanner.nextInt();
        scanner.nextLine(); // vider le retour à la ligne
        return valeur;
    }

    // ─────────────────────────────
    // Lire un double avec validation
    // ─────────────────────────────
    public static double lireDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("⚠️  Entrez un nombre valide : ");
            scanner.next();
        }
        double valeur = scanner.nextDouble();
        scanner.nextLine();
        return valeur;
    }

    // ─────────────────────────────
    // Lire un boolean (true/false)
    // ─────────────────────────────
    public static boolean lireBoolean() {
        while (!scanner.hasNextBoolean()) {
            System.out.print("⚠️  Entrez true ou false : ");
            scanner.next();
        }
        boolean valeur = scanner.nextBoolean();
        scanner.nextLine();
        return valeur;
    }
}