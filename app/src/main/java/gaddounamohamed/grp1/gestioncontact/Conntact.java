package gaddounamohamed.grp1.gestioncontact;

public class Conntact {
    private int id;
    private String nom;
    private String pseudo;
    private String numero;

    public Conntact(int id, String nom, String pseudo, String numero) {
        this.id = id;
        this.nom = nom;
        this.pseudo = pseudo;
        this.numero = numero;
    }

    public Conntact(String nom, String pseudo, String numero) {
        this.nom = nom;
        this.pseudo = pseudo;
        this.numero = numero;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPseudo() { return pseudo; }
    public String getNumero() { return numero; }
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }



}
