package model;

public class Livre extends Document {

    public Livre(String id, String titre, String auteur,
                 int anneePublication, boolean disponible,
                 int nombreEmprunts) {

        super(id, titre, auteur,
                anneePublication,
                disponible,
                nombreEmprunts);
    }

    @Override
    public String getType() {
        return "Livre";
    }
}
