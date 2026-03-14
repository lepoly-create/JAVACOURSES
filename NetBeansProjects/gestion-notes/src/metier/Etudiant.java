/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package metier;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author amega
 */
public class Etudiant {
    private  static List<Etudiant> listeEtudiants = new ArrayList<>();
    private static int sequence = 1;
    private static int id;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private int numeroCarte;
    
    private Parcours parcours; //Un étudiant est inscrit dans un et un seul parcours.
    
    private List<InscriptionUE> inscriptionUEs = new ArrayList<>();
    
    private Ordinateur ordinateur;
    
    public Etudiant(){
        listeEtudiants.add(this);
        
    }
    
    public Etudiant(String nom, String prenom, LocalDate dateNaissance, int numeroCarte){
        this();
        this.nom=nom;
        this.prenom=prenom;
        this.dateNaissance= dateNaissance;
        this.numeroCarte = numeroCarte;
        
    }

    public Etudiant(int id, int numeroCarte){
        this();
        this.id = id;
        this.numeroCarte = numeroCarte;
    }
    
    
    public Etudiant(int numeroCarte, String nom, String prenom, LocalDate dateNaissance){
        this(sequence, numeroCarte);
        sequence+=1;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
    }
    
    public static void afficherIndice(int nbre){
               int i = 1;
        System.out.println(getHeader());
        for(Etudiant e : listeEtudiants){
            if (i == nbre){
                System.out.println(i + "\t" + e.numeroCarte + "\t\t\t" + e.nom + "\t" + e.prenom + "\t\t\t" + e.dateNaissance);
            }
            i++;
        }
        
    }
    
    
    
    
     public static String getHeaders(){
        return "N° \t Identifiant \t Numero de Carte ";
    }
        
        public static void afficher(int nbre){
            int i =1;
            System.out.println(getHeader());
            for(Etudiant e: listeEtudiants){
                if(i==nbre){
                    System.out.println(i + "\t" + e.numeroCarte + "\t\t\t"  + e.nom + "\t" + e.prenom + "\t\t\t" + e.dateNaissance);
                    
                } i++;
            }
        }
        

    public static void afficherTout(){
         int i=1; //compteur défini 
         System.out.println(getHeaders());
         for(Etudiant e : listeEtudiants){ // cette syntaxe veut dire pour tout element de cette liste on appelera p de type parcours et sensuit 
             System.out.println(i + "\t" + e );
             i++;
         }
        
    }
    
    public static Etudiant getByNumeroCarte(int numeroCarte){
        for(Etudiant e : listeEtudiants){
            if(e.numeroCarte == numeroCarte){
                return e;
            }
        }
        return null;
    }
    
    
    public static boolean supprimer(int numeroCarte){
        Etudiant e = getByNumeroCarte(numeroCarte);
        if(e ==null){
            return false;
        }
        if(e.getParcours() != null){
            e.getParcours().desinscrireEtudiant(e);
        }
        return listeEtudiants.remove(e);
    }
    
    
    public float getMoyenne(){
        int sommeCredits = 0;
        float moyenneAlgebrique = 0;
        for(InscriptionUE iUE : this.inscriptionUEs){
            sommeCredits += iUE.getUniteEnseignement().getNbreCredits();
            moyenneAlgebrique += iUE.getMoyenne();
        }
        return moyenneAlgebrique/sommeCredits;
    }
        public static String getHeader(){
        return "N° \t Carte \t Nom \t Prénom \t Date de naissance ";
    }
    
    public void afficher(){
        System.out.println(this); //ceci nous permet d'afficher un etudiant 
    }
    // commande pour modifier
    
    public static Etudiant getNumeroCarte(int numeroCarte){
        for(Etudiant e : listeEtudiants){
            if(e.numeroCarte == numeroCarte){
                return e;
            }
        }
        return null;
    }
    
    //Accesseures
    
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    //accesseure de List<Etudiant> listeEtudiants
    public List<Etudiant> getListeEtudiants(){
        return listeEtudiants;
    }
    public void setListeEtudiants(List<Etudiant> listeEtudiants){
        this.listeEtudiants = listeEtudiants;
    }
    
    public String getNom(){
        return this.nom;
        
    }
    public void setNom(String nom){
        this.nom=nom;
    }
    public String getPrenom(){
        return this.prenom;
        
    }
    public void setPrenom(String prenom){
        this.prenom=prenom;
    }
    public LocalDate getDateNaissance(){
        return this.dateNaissance;
        
    }
    public void setDateNaissance(LocalDate dateNaissance){
        this.dateNaissance=dateNaissance;
    }
    public int getNumeroCarte(){
        return this.numeroCarte;
        
    }
    public void setNumeroCarte(int numeroCarte){
        this.numeroCarte= numeroCarte;
    }
    
     public Parcours getParcours(){
        return this.parcours;
        
    }
    public void setParcours(Parcours parcours){
        this.parcours=parcours;
    }
    
    
    //private List<InscriptionUE> inscriptionUEs;
    
    public List<InscriptionUE> getInscriptionUEs(){
        return this.inscriptionUEs;
    }
    public void setInscriptionUEs(List<InscriptionUE> inscriptionUEs){
        this.inscriptionUEs= inscriptionUEs;
    }
   
    
    //Ordinateur ordinateur getter and setter
    
      public Ordinateur getEtudiant(){
        return this.ordinateur;
        
    }
    public void setEtudiant(Ordinateur ordinateur){
        this.ordinateur=ordinateur;
    }
    
    @Override
    public String toString(){
        return 
                 " Numéro de carte: "+ this.numeroCarte+ "\t"
                +"Nom: "+this.nom + " \t"
                + "Prénom: "+this.prenom + "\t "
                
                + " ";
    }
    
}
