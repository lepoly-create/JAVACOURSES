/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principe.poo;

/**
 *
 * @author amega
 */
public abstract class Personne {
    protected String nom;
    protected String prenom;
    protected int age;
    
    
    //méthodes abstraites
     public abstract void sePresenter();
     
     public String getPresentation(){
         return this.nom +" "+ this.prenom ;
     }
     
    public Personne(){
        System.out.println("je suis ");
    }
     public Personne(String nom, String prenom){
        this.nom = nom;
        this.prenom = prenom;
    }
     
     
     
    
     //getter and setter
    public void setAge(int age){
        if (age<0)
            System.out.println("L'age est invalide");
        else
            this.age = age;  
    }
    
    public int getAge(){
        return this.age;
    }
    public String getNom(){
        return this.nom;
    }
    public void setNom(String nom){
         this.nom= nom;
    }
    public String getPrenom(){
        return this.prenom;
    }
    public void setPrenom(String prenom){
         this.prenom=prenom;
    }
   
    
    
    
    @Override
    public String  toString(){
        return "Nom : " + this.nom + " , Prénom: "+ this.prenom + " , Age: "+ this.age;
        
    }
}
