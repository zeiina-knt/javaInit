package Entite;

import java.util.Date;
import java.util.zip.DataFormatException;

public class Emprunt {
    private Date DateEmprunt;
    private Livre livre;
    private Lecteur lecteur;
    private int delai;
    private int nblivreP;

    public Emprunt(Date dateEmprunt, Livre livre, Lecteur lecteur, int delai, int nblivreP) {
        DateEmprunt = dateEmprunt;
        this.livre = livre;
        this.lecteur = lecteur;
        this.delai = delai;
        this.nblivreP = nblivreP;

    }
}
