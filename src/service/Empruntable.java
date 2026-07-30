package service;

import model.Document;

public interface Empruntable {

    void emprunter(Document document);

    void retourner(Document document);

}
