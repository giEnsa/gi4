package org.example.jpamain;



import jakarta.persistence.*;

import java.util.Date;

@Entity
//si le nom de la table est différent de la classe on met @Table()
public class Etudiants {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id ;
    @Column(length=100)
    private String nom;
    @Column(length=100)
    private String prenom;
    private Date date_naissance;

    public Etudiants(){

    }
    public Etudiants( String nom, String prenom, Date date_naissance){

        this.nom=nom;
        this.prenom=prenom;
        this.date_naissance=date_naissance;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Date date_naissance() {
        return date_naissance;
    }

    public void setdate_naissance(Date date_naissance) {
        this.date_naissance = date_naissance;
    }

    @Override
    public String toString() {
        return "Etudiants{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", date_naissance=" + date_naissance +
                '}';
    }
}
