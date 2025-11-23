/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package automobile;

/**
 *
 * @author amega
 */
public class Voiture {
    private String marque;
    private String modele;
    private String couleur;
    private String numeroDeChassis;
    private int nombreDePlaces;
    
        //METHODE AFFICHER
    
    public void afficher(){
        System.out.println("====Informations sur la voiture ====");
        System.out.println("Marque : "+ marque);
        System.out.println("Modèle : "+ modele);
        System.out.println("Couleur : "+ couleur);
        System.out.println("numero de Châssis : "+ numeroDeChassis);
        System.out.println("nombre de Places: "+ nombreDePlaces);
    }
    
    // CONSTRUCTEURS OAR DEFAUTS
    
    public Voiture(){
        //je veux metre des valeurs de base si rien n'est spécifié
        this.marque = " ";
        this.modele = " ";
        this.couleur = " ";
        this.numeroDeChassis = " ";
        this.nombreDePlaces = 0;
        nombreTotalVoiture++;
    }
    //Constructeur pour initialiser
    public Voiture(String _marque, String _modele, String _couleur, String _numeroDeChassis,int _nombreDePlaces  ){
         this.marque = _marque;
        this.modele = _modele;
        this.couleur = _couleur;
        this.numeroDeChassis = _numeroDeChassis;
        this.nombreDePlaces = _nombreDePlaces ;
        nombreTotalVoiture++;
        
    }
    
    //CONSTRUCTEUR PAR COPIE
    
    public Voiture(Voiture autreVoiture){
        this.marque = autreVoiture.marque;
        this.modele = autreVoiture.modele;
        this.couleur = autreVoiture.couleur;
        this.numeroDeChassis = autreVoiture.numeroDeChassis;
        this.nombreDePlaces = autreVoiture.nombreDePlaces ;
        nombreTotalVoiture++;
    }
    
    
    //exo1.3
    public boolean estEgal(Voiture autreVoiture){
        return this.numeroDeChassis.equals(autreVoiture.numeroDeChassis);
    }
    
    
    //Accesseurs(getters and setters)
    public String getMarque(){
        return marque;
    }
    public void setMarque(String nouvelleMarque){
        this.marque = nouvelleMarque;
    }
    public String getModele(){
        return modele;
    }
    public void setModele(String nouvelleModele){
        this.modele = nouvelleModele;
    }
    public String getCouleur(){
        return couleur;
    }
    public void setCouleur(String nouvelleCouleur){
        this.couleur = nouvelleCouleur;
    }
    public String getNumeroDeChassis(){
        return numeroDeChassis;
    }
    public void setNumeroDeChassis(String nouvelleNumeroDeChassis){
        this.numeroDeChassis = nouvelleNumeroDeChassis;
    }
    public int getNombreDePlaces(){
        return nombreDePlaces;
    }
    public void setNombreDePlaces(int nouvelleNombreDePlaces){
        this.nombreDePlaces = nouvelleNombreDePlaces;
        
    }
    
    public static int getNombreTotalVoiture(){
        return nombreTotalVoiture;
    }
    
      //exo 1.4
        
        //attribut de classe 
        
        private static  int nombreTotalVoiture = 0;

}























