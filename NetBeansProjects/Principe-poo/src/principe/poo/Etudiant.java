/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principe.poo;

/**
 *
 * @author amega
 */
public  class Etudiant extends Personne{//ça veut dire que la classe Etudiant hérite de la classe Personne 
    private String numeroCarte;
    
    public Etudiant(String nom, String prenom){
        super(nom, prenom);
        
    }
    @Override
       public void sePresenter(){
       
   }
    @Override
    public String getPresentation(){
        return "Je suis l'étudiant " + this.nom +" " + this.prenom;
    }

    
}
