package util;

import model.Document;
import model.Journal;
import model.Livre;
import model.Magazine;
import service.Bibliotheque;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LectureCSV {

    public static void chargerDocuments(String fichier, Bibliotheque bibliotheque) {

        try (BufferedReader br = new BufferedReader(new FileReader(fichier))) {

            String ligne;

            // Ignorer l'en-tête
            br.readLine();

            while ((ligne = br.readLine()) != null) {

                String[] valeurs = ligne.split(",");

                String id = valeurs[0];
                String type = valeurs[1];
                String titre = valeurs[2];
                String auteur = valeurs[3];
                int annee = Integer.parseInt(valeurs[4]);
                boolean disponible = Boolean.parseBoolean(valeurs[5]);
                int emprunts = Integer.parseInt(valeurs[6]);

                Document document = null;

                switch (type) {
                    case "Livre":
                        document = new Livre(id, titre, auteur, annee, disponible, emprunts);
                        break;

                    case "Magazine":
                        document = new Magazine(id, titre, auteur, annee, disponible, emprunts);
                        break;

                    case "Journal":
                        document = new Journal(id, titre, auteur, annee, disponible, emprunts);
                        break;
                }

                if (document != null) {
                    bibliotheque.ajouterDocument(document);
                }
            }

        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier : " + e.getMessage());
        }
    }
}