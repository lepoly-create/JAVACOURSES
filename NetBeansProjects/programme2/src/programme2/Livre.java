/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programme2;

/**
 *
 * @author amega
 */
public class Livre {
    private String titre;
    private String auteur;
    private int anneePublication;
    private boolean disponible;
    
    
    
    //  Constructeur sans paramètre
    public Livre() {
        this.titre = " ";
        this.auteur = " ";
        this.anneePublication = 0;
        this.disponible = true;
    }

    //initialisation
    public Livre(String titre, String auteur, int anneePublication, boolean disponible) {
        this.titre = titre;
        this.auteur = auteur;
        this.anneePublication = anneePublication;
        this.disponible = disponible;
    }

    // copie
    public Livre(Livre autreLivre) {
        this.titre = autreLivre.titre;
        this.auteur = autreLivre.auteur;
        this.anneePublication = autreLivre.anneePublication;
        this.disponible = autreLivre.disponible;
    }
    
    
      // Méthode d’affichage
    public void afficher() {
        System.out.println("Titre : " + titre);
        System.out.println("Auteur : " + auteur);
        System.out.println("Année : " + anneePublication);
        System.out.println("Disponible : " + (disponible ? "Oui" : "Non"));
    }
    
     //Méthode emprunter
    public void emprunter() {
        if (disponible) {
            disponible = false;
            System.out.println("Le livre \"" + titre + "\" a été retourné !");
        } else {
            System.out.println("Le livre \"" + titre + "\" n’est pas disponible.");
        }
    }
    
     // Méthode retourner
    public void retourner() {
        if (!disponible) {
            disponible = true;
            System.out.println("Le livre \"" + titre + "\" a été emprunté !");
        } else {
            System.out.println("Le livre \"" + titre + "\" n’est pas disponible.");
        }
    }
    
    
    
    
    
    
    
    
    
}
