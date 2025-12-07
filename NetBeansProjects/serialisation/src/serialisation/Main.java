/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package serialisation;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * @author amega
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        try {
            //sauvegarder();
            restaurer();
        } catch(Exception e){
            e.printStackTrace();
        }
        
    }
    
   /*creation d'une methode de classe*/
    
    public static void  sauvegarder() throws Exception{
        Personne personne = new Personne("AMEGADJIN", "Komlan Josue", 19);
        
        FileOutputStream fichier = new FileOutputStream("C:\\Users\\amega\\OneDrive\\Documents\\serialisation\\personne.ser");
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fichier);
        
        objectOutputStream.writeObject(personne);
        objectOutputStream.flush();
    }
    
    public static void  restaurer() throws Exception{
        FileInputStream fichier = new FileInputStream("C:\\Users\\amega\\OneDrive\\Documents\\serialisation\\personne.ser");
        ObjectInputStream objectInputStream = new ObjectInputStream(fichier);
        Personne personne = (Personne) objectInputStream.readObject();
        
        System.out.println(personne);
    }
    
}

































