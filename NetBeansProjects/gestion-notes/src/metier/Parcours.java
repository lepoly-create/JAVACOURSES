/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metier;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author amega
 */
public class Parcours {
    private static int sequence  = 0;
    private static List<Parcours> liste= new ArrayList<>();
    private int id; // attribut d'instance si
    private String libelle;
    private List<Etudiant> etudiants = new ArrayList<>(); //Un étudiant est inscrit dans
    //un et un seul parcours. (est une association un à plusieurs) 
    
    private List<Etablissement> etablissements = new ArrayList<>(); //Un établissement compte plusieurs 
    //parcours; certains parcours appartiennent à plusieurs établissements. 
    
    private List<UniteEnseignement> uniteEnseignements = new ArrayList<>();
   
    
    public Parcours(){
        liste.add(this);
        
    }
    public Parcours( int id , String libelle){
        this();
        this.id= id;
        this.libelle=libelle;
        
    }  
    public Parcours(String libelle){
        this(sequence, libelle); // on peut aussi faire this.id = sequence; et this.libelle = libelle
        sequence  = sequence +1;
        
    }
    
    public static Parcours getByLibelle(String libelle) {
        if(libelle == null) return null;
        for (Parcours p : liste) {
            if (p.libelle != null && p.libelle.equalsIgnoreCase(libelle)) {
                return p;
            }
        }
        return null;
    }
    public static String getHeader(){
        return "N° \t Identifiant \t Libelle ";
    }
    
    public static void afficherTout(){
         int i=1; //compteur défini 
         System.out.println(Parcours.getHeader());
         for(Parcours p : liste){ // cette syntaxe veut dire pour tout element de cette liste on appelera p de type parcours et sensuit 
             System.out.println(i + "\t" + p.id + "\t\t" + p.libelle);
             i++;
         }
        
    }
    
    /*public void inscrireEtudiant(Etudiant etudiant){
        etudiant.setParcours(this);
        this.etudiants.add(etudiant);
    }*/

    public void desinscrireEtudiant(Etudiant etudiant) {
        if (etudiant == null) return;
        if (this.etudiants.remove(etudiant)) {
            etudiant.setParcours(null);
        }
    }

     public void afficher(){
        System.out.println(this); //ceci nous permet d'afficher un etudiant 
    }
     
     
     
    /* public void afficherEtudiant(){
         int i=1; //compteur défini 
         System.out.println(Etudiant.getHeader());
         for(Etudiant etudiant : this.etudiants){
             System.out.println(i + "\t" + etudiant);
             i++;
         }
     }*/
     public void afficherEtudiant(){
        int i = 1;
        System.out.println(Etudiant.getHeader());
        for(Etudiant etudiant : this.etudiants){
            System.out.println(i + "\t" + etudiant.getNumeroCarte()+ "\t\t\t" +etudiant.getNom() + "\t" +
                    etudiant.getPrenom() + "\t\t\t" + etudiant.getDateNaissance());
            i++;
        }
    }
    
     

    
    public void inscrireEtudiant(Etudiant etudiant){
        etudiant.setParcours(this); /* permet de relier l'étudiant à son parcours et this c'est le parcours courant 
        et getparcours permet de recupérer le parcours en d'autres termes il est de quel parcours; setparcours veut dire attribuer ce parcours à l'etudiant*/
        this.etudiants.add(etudiant); 
        
    }
    
    
    
    
    //libelle
    public String getLibelle(){
        return this.libelle;
    }
    public void setLibelle(String libelle){
        this.libelle= libelle;
    }
    
    //Etudiants
    
    public List<Etudiant> getEtudiants(){
        return this.etudiants;
    }
    public void setEtudiants(List<Etudiant> etudiants){
        this.etudiants= etudiants;
    }
    
    //Etablissements
    
    public List<Etablissement> getEtablissements(){
        return this.etablissements;
    }
   
    public void setEtablissements(List<Etablissement> etablissements){
        this.etablissements= etablissements;
    }
    
    //private List<UniteEnseignement> uniteEnseignements = new ArrayList<>();
    public List<UniteEnseignement> getUniteEnseignements(){
        return this.uniteEnseignements;
    }
    public void setUniteEnseignements(List<UniteEnseignement> uniteEnseignements){
        this.uniteEnseignements= uniteEnseignements;
    }
    
    public static List<Parcours> getListe(){ // permet de recupere la liste get que nous avons créer 
        return liste;
        
    }
    
    public void presenterEtablissement(){
        System.out.println(this.libelle + " --> Etablissements: ");
        for(Etablissement etablissement : etablissements){
            System.out.print(etablissement.getLibelle() + " ");
        }
        System.out.println();
    }
    
      @Override 
    /* c'est une methode qui exits edan sun classe mere que nous sommes 
    entrain de redefinir donc override permet  de vous dite si vous êtes en accords ou pas */
    public String toString(){
        return this.id + "\t"+ this.libelle;

    }
    
    
   
}
