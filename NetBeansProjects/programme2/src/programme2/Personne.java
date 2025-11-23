/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programme2;

/**
 *
 * @author amega
 */
public class Personne {
    
    private String nom;

  
    public Personne(String nom) {
        this.nom = nom;
    }

    //4) accesseurs et setteurs 
    public String getNom() {
        return this.nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }

    //5) method pour afficher
    public String afficher() {
        return "Nom de personne: "+this.nom;
    }
}
