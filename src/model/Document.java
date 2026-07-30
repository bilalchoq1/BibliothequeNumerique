package model;

public abstract class Document {

    protected String id;
    protected String titre;
    protected String auteur;
    protected int anneePublication;
    protected boolean disponible;
    protected int nombreEmprunts;

    public Document(String id, String titre, String auteur,
                    int anneePublication, boolean disponible,
                    int nombreEmprunts) {

        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.anneePublication = anneePublication;
        this.disponible = disponible;
        this.nombreEmprunts = nombreEmprunts;
    }

    public abstract String getType();

    public String getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public boolean estDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public int getNombreEmprunts() {
        return nombreEmprunts;
    }

    public void incrementerEmprunts() {
        nombreEmprunts++;
    }

    @Override
    public String toString() {
        return getType() + " : " + titre + " - " + auteur;
    }
}
