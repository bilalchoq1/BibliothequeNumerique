package app;

import exception.DocumentIndisponibleException;
import model.Document;
import service.Bibliotheque;
import util.GenerateurRapport;
import util.LectureCSV;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Bibliotheque bibliotheque = new Bibliotheque();
        Scanner scanner = new Scanner(System.in);

        LectureCSV.chargerDocuments(
                "data/documents.csv",
                bibliotheque
        );

        int choix;

        do {
            afficherMenu();

            System.out.print("Votre choix : ");

            while (!scanner.hasNextInt()) {
                System.out.println("Choix invalide. Entrez un nombre.");
                scanner.nextLine();
                System.out.print("Votre choix : ");
            }

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {

                case 1:
                    afficherDocuments(bibliotheque);
                    break;

                case 2:
                    rechercherDocument(scanner, bibliotheque);
                    break;

                case 3:
                    emprunterDocument(scanner, bibliotheque);
                    break;

                case 4:
                    retournerDocument(scanner, bibliotheque);
                    break;

                case 5:
                    afficherStatistiques(bibliotheque);
                    break;

                case 6:
                    GenerateurRapport.genererRapport(
                            "rapports/rapport_bibliotheque.txt",
                            bibliotheque
                    );
                    break;

                case 0:
                    System.out.println("Fermeture du programme.");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);

        scanner.close();
    }

    private static void afficherMenu() {

        System.out.println("\n===== BIBLIOTHÈQUE NUMÉRIQUE =====");
        System.out.println("1. Afficher tous les documents");
        System.out.println("2. Rechercher un document");
        System.out.println("3. Emprunter un document");
        System.out.println("4. Retourner un document");
        System.out.println("5. Afficher les statistiques");
        System.out.println("6. Générer le rapport");
        System.out.println("0. Quitter");
    }

    private static void afficherDocuments(
            Bibliotheque bibliotheque
    ) {

        System.out.println("\n===== LISTE DES DOCUMENTS =====");

        if (bibliotheque.getDocuments().isEmpty()) {
            System.out.println("Aucun document disponible.");
            return;
        }

        for (Document document : bibliotheque.getDocuments()) {
            System.out.println(
                    document.getId()
                            + " | "
                            + document
                            + " | Disponible : "
                            + document.estDisponible()
                            + " | Emprunts : "
                            + document.getNombreEmprunts()
            );
        }
    }

    private static void rechercherDocument(
            Scanner scanner,
            Bibliotheque bibliotheque
    ) {

        System.out.print("Entrez l'ID du document : ");
        String id = scanner.nextLine().trim();

        Document document = bibliotheque.rechercherParId(id);

        if (document == null) {
            System.out.println("Document introuvable.");
        } else {
            System.out.println("Document trouvé :");
            System.out.println(
                    document.getId()
                            + " | "
                            + document
                            + " | Disponible : "
                            + document.estDisponible()
                            + " | Emprunts : "
                            + document.getNombreEmprunts()
            );
        }
    }

    private static void emprunterDocument(
            Scanner scanner,
            Bibliotheque bibliotheque
    ) {

        System.out.print(
                "Entrez l'ID du document à emprunter : "
        );

        String id = scanner.nextLine().trim();

        try {
            bibliotheque.emprunterDocument(id);
            System.out.println("Document emprunté avec succès.");

        } catch (DocumentIndisponibleException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private static void retournerDocument(
            Scanner scanner,
            Bibliotheque bibliotheque
    ) {

        System.out.print(
                "Entrez l'ID du document à retourner : "
        );

        String id = scanner.nextLine().trim();

        Document document = bibliotheque.rechercherParId(id);

        if (document == null) {
            System.out.println("Document introuvable.");
            return;
        }

        if (document.estDisponible()) {
            System.out.println(
                    "Ce document est déjà disponible."
            );
            return;
        }

        bibliotheque.retournerDocument(id);

        System.out.println(
                "Document retourné avec succès."
        );
    }

    private static void afficherStatistiques(
            Bibliotheque bibliotheque
    ) {

        System.out.println("\n===== STATISTIQUES =====");

        System.out.println(
                "Nombre total de documents : "
                        + bibliotheque.getDocuments().size()
        );

        System.out.println(
                "Nombre de livres : "
                        + bibliotheque
                        .compterDocumentsParType("Livre")
        );

        System.out.println(
                "Nombre de magazines : "
                        + bibliotheque
                        .compterDocumentsParType("Magazine")
        );

        System.out.println(
                "Nombre de journaux : "
                        + bibliotheque
                        .compterDocumentsParType("Journal")
        );

        System.out.println(
                "Documents jamais empruntés : "
                        + bibliotheque
                        .compterDocumentsJamaisEmpruntes()
        );

        Document plusEmprunte =
                bibliotheque.documentLePlusEmprunte();

        if (plusEmprunte != null) {
            System.out.println(
                    "Document le plus emprunté : "
                            + plusEmprunte.getTitre()
                            + " avec "
                            + plusEmprunte
                            .getNombreEmprunts()
                            + " emprunts"
            );
        }
    }
}