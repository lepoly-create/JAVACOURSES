/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestion.exception;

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
        methode1();
        
    }
    private static void methode1(){
        System.out.println("début méthode 1");
        methode2();
        System.out.println("fin méthode 1");
    }
    private static void methode2(){
        System.out.println("début méthode 2");
        // on désire de traiter le probleme ici car si on refuse le probleme va se propoger dans les autres methode 
        
        try {
            methode3();
        } catch(Exception  ex){
            System.out.println(ex.getMessage());
        }
        
        System.out.println("fin méthode 2");
        
    }
    private static void methode3() throws Exception{ // methode 3 accepte le probleme 
        System.out.println("début méthode 3");
        int a = 25;
        int b = 0;
        float c = diviser(a ,b); // soit on traite l'exception ou on la propage 
       /* try{
            float c = diviser(a, b);
            
        } catch(ArithmeticException ex){ // si il y a exception et l'objet créée est de type ArithmeticException alors on passe à ceci
            
        }*/
        
        System.out.println("fin méthode 3");
    }
    private static float diviser(int a, int b) throws Exception {
        if(b!=0){
            return a/b;
        } else{
            //System.out.println("b doit être null");
           throw new Exception("le diviseur ne doit pas être nul"); //problee rencontré lors de la methode 
           // lever et propagation d'une exception 
        }   
        
    }
}
