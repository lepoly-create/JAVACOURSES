/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion.fichier.metier;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serial;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;

/**
 *enre
 * @author amega
 */
public  abstract class Fichier implements Serializable{
    @Serial
    private static final long serialVersionUID = 15624876235145L;
    private static Repertoire root = new Repertoire("\\root ", null);
    public static final String chemin = "C:\\Users\\amega\\OneDrive\\Documents\\serialisation\\gestion_fichier.ser";
    private LocalDate dateCreation;
    private String nom;
    private Repertoire repertoireParent;
    
    //constructeur
    public Fichier(){
        this.dateCreation = LocalDate.now();
    }
    public Fichier(String nom){
        this();
        this.nom = nom;
        
    }
    public Fichier(String nom, Repertoire repertoireParent){
        this(nom);
        this.repertoireParent = repertoireParent;
        //on doit s'assurer que le repertoireParent ne soit pas null
        if(repertoireParent != null){
            this.repertoireParent.getListeFichiers().add(this); //  ajoute au repertoire parent car si on ne fait pas lors de la demande de la liste des fichiers , on ne le trouvera pas dedans 
        // la ligne 29 ajoute le fichier à la liste des fichiers de son parent car c'est aussi un association bidirectionnelle
        }
        
        
    }
    
     public static void  sauvegarder() throws Exception{
        
        FileOutputStream fichier = new FileOutputStream(Fichier.chemin);
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fichier);
        
        objectOutputStream.writeObject(root);
        objectOutputStream.flush();
    }
    
    public static void  restaurer() throws Exception{
        try{
            FileInputStream fichier = new FileInputStream(Fichier.chemin);
            ObjectInputStream objectInputStream = new ObjectInputStream(fichier);
            root = (Repertoire) objectInputStream.readObject();
        } catch (FileNotFoundException e){
            
        } catch (IOException e){
        
         } catch (ClassNotFoundException e){
            
        }
    }
    
    public static Repertoire getRoot(){
        return root;
    }
    public abstract  int getTaille();
    public abstract boolean estRepertoire();
    public String getNom(){
        return this.nom;
    }
    
    
    public String getNomComplet(){
        if(repertoireParent == null){
            return this.nom;
        }
        return repertoireParent.getNomComplet() +"/" + this.nom;
        
    }
    
    public Repertoire getRepertoireParent(){
        return this.repertoireParent;
    }
  
}
