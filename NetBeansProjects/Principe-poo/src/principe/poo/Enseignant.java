/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principe.poo;

/**
 *
 * @author amega
 */
public  class Enseignant extends Personne  {
    private String specialite;
    
    public Enseignant(String nom, String prenom){
        super(nom, prenom); // le constructeur de la classe fille doit forcément faire appel au constrcteur de la classe mère 
    }
    @Override
   public void sePresenter(){
       
   }
   @Override
   public String getPresentation(){
        return "Je suis l'enseignant " + this.nom +" " + this.prenom;
    }
}
