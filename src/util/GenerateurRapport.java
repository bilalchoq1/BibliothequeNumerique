package util;

import model.Document;
import service.Bibliotheque;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class GenerateurRapport {

    public static void genererRapport(
            String cheminFichier,
            Bibliotheque bibliotheque
    ) {

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter(cheminFichier))) {

            writer.println("===== RAPPORT DE LA BIBLIOTHÈQUE =====");
            writer.println();

            writer.println("Nombre total de documents : "
                    + bibliotheque.getDocuments().size());

            writer.println("Nombre de livres : "
                    + bibliotheque.compterDocumentsParType("Livre"));

            writer.println("Nombre de magazines : "
                    + bibliotheque.compterDocumentsParType("Magazine"));

            writer.println("Nombre de journaux : "
                    + bibliotheque.compterDocumentsParType("Journal"));

            writer.println("Documents jamais empruntés : "
                    + bibliotheque.compterDocumentsJamaisEmpruntes());

            Document plusEmprunte =
                    bibliotheque.documentLePlusEmprunte();

            if (plusEmprunte != null) {
                writer.println("Document le plus emprunté : "
                        + plusEmprunte.getTitre()
                        + " avec "
                        + plusEmprunte.getNombreEmprunts()
                        + " emprunts");
            }

            writer.println();
            writer.println("===== LISTE DES DOCUMENTS =====");

            for (Document document : bibliotheque.getDocuments()) {
                writer.println(document);
            }

            System.out.println(
                    "\nRapport généré avec succès dans : "
                            + cheminFichier
            );

        } catch (IOException e) {
            System.out.println(
                    "Erreur lors de la génération du rapport : "
                            + e.getMessage()
            );
        }
    }
}
