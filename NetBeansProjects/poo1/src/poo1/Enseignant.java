/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo1;

/**
 *
 * @author amega
 */
public class Enseignant {
    private String nom;
    private String prenom;
    private String profession;
    
    public Enseignant(String nom, String prenom, String profession){
        this.nom = nom;
        this.prenom = prenom;
        this.profession = profession;
    }
    
    public void sePresenter(){
        System.out.print("Mon nom est ");
        System.out.print(this.nom + " "+ this.prenom + " ");
        System.out.print("je suis "+ this.profession + " \n");
        
    }
     public String getNom(){
        return nom;
    }
    public void setNom(String nom){
        this.nom = nom;
    }
    public String getPrenom(){
        return prenom;
    }
    public void setPrenom(String prenom ){
        this.prenom = prenom;
    }
    public String getProfession(){
        return profession;
    }
    public void setProfession(String profession) {
        this.profession = profession;
    }
    
}
