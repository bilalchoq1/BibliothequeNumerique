package service;

import exception.DocumentIndisponibleException;
import model.Document;

import java.util.ArrayList;

public class Bibliotheque {

    private ArrayList<Document> documents;

    public Bibliotheque() {
        documents = new ArrayList<>();
    }

    public void ajouterDocument(Document document) {
        documents.add(document);
    }

    public ArrayList<Document> getDocuments() {
        return documents;
    }

    public Document rechercherParId(String id) {

        for (Document document : documents) {

            if (document.getId().equals(id)) {
                return document;
            }

        }

        return null;
    }

    public void emprunterDocument(String id) throws DocumentIndisponibleException {

        Document document = rechercherParId(id);

        if (document == null) {
            throw new DocumentIndisponibleException("Document introuvable.");
        }

        if (!document.estDisponible()) {
            throw new DocumentIndisponibleException("Document déjà emprunté.");
        }

        document.setDisponible(false);
        document.incrementerEmprunts();
    }

    public void retournerDocument(String id) {

        Document document = rechercherParId(id);

        if (document != null) {
            document.setDisponible(true);
        }

    }
    public int compterDocumentsParType(String type) {
        int compteur = 0;

        for (Document document : documents) {
            if (document.getType().equalsIgnoreCase(type)) {
                compteur++;
            }
        }

        return compteur;
    }

    public Document documentLePlusEmprunte() {
        if (documents.isEmpty()) {
            return null;
        }

        Document plusEmprunte = documents.get(0);

        for (Document document : documents) {
            if (document.getNombreEmprunts() > plusEmprunte.getNombreEmprunts()) {
                plusEmprunte = document;
            }
        }

        return plusEmprunte;
    }

    public int compterDocumentsJamaisEmpruntes() {
        int compteur = 0;

        for (Document document : documents) {
            if (document.getNombreEmprunts() == 0) {
                compteur++;
            }
        }

        return compteur;
    }
}