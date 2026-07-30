package model;

public class Magazine extends Document {

    public Magazine(String id, String titre, String auteur,
                    int anneePublication, boolean disponible,
                    int nombreEmprunts) {

        super(id, titre, auteur,
                anneePublication,
                disponible,
                nombreEmprunts);
    }

    @Override
    public String getType() {
        return "Magazine";
    }
}
