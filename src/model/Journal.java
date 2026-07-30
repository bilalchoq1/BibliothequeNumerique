package model;

public class Journal extends Document {

    public Journal(String id, String titre, String auteur,
                   int anneePublication, boolean disponible,
                   int nombreEmprunts) {

        super(id, titre, auteur,
                anneePublication,
                disponible,
                nombreEmprunts);
    }

    @Override
    public String getType() {
        return "Journal";
    }
}