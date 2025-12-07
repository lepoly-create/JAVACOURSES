/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestion.notes;

import cli.Commande;
import cli.ParseurCommande;
import java.util.Scanner;

/**
 *
 * @author amega
 */
public class Main {
    private static Scanner clavier = new Scanner(System.in); /* va nous permettre de récupérer les flux d'entrer dans le clavier ; 
    static  car c'est un attribut de classe au cas contraire est une methode d'instance attribut d'instance ça propre occurence et propre valeur 
    quand je suis dans unne methode d'instance , l'attribut de classe est disponible */
    
    private static ParseurCommande parseur = new ParseurCommande();
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /*Parcours lproGL = new Parcours(1, "lproGL");
        lproGL.inscrireEtudiant(new Etudiant("AMEGADJIN", "Komlan josue", LocalDate.now(), 65319));
        lproGL.inscrireEtudiant(new Etudiant("KODJO", "Kossi", LocalDate.now(), 64319));*/
        
        System.out.println("Helo world KOSSI");
        System.out.println("\n Tapez votre commande : ");
        
        while(true){
            String chemin = "\nLePoly-Create:~" 
                    + "Gestionnaire d'inscription \n"
                    + "~~$ ";
            System.out.println(chemin);
            String strCmde =  clavier.nextLine();
            System.out.println(" ");
            Commande commande = parseur.parser(strCmde);

            commande.executer();
        
        }
 
    }
    
    
     private static void test(){
         /*   Parcours lproGL = new Parcours("Lpro GL");
        Parcours lproSRI = new Parcours("Lpro SRI");
        Etablissement epl = new Etablissement("EPL", "Ecole Polytechnique de Lomé");
        Etablissement fds = new Etablissement("FDS", "Faculté des Sciences");*/
        
        /*List<parcours> pcrs = new ArrayList();
        pcrs.add(lproGL);
        pcrs.add(lproSRI);
        epl.setParcourss(pcrs);*/
        
        
        /*epl.getParcourss().add(lproGL);
        lproGL.getEtablissements().add(epl);
        epl.getParcourss().add(lproSRI);
        lproSRI.getEtablissements().add(epl);
        
        fds.getParcourss().add(lproGL);
        lproGL.getEtablissements().add(fds);
        //exo de monsieur essayer 
        epl.presenterParcours();
        fds.presenterParcours();
        
        lproGL.presenterEtablissement();
        lproSRI.presenterEtablissement();*/
        
        
        /*Etudiant et1 = new Etudiant("KODJO", "Afi", LocalDate.now(), 600235);
        Etudiant et2 = new Etudiant("KOFFI", "Abalo", LocalDate.now(), 600239);
        Etudiant et3 = new Etudiant("AMEGADJIN", "Komlan", LocalDate.now(), 653194);
        
        UniteEnseignement poo = new UniteEnseignement("INF 1326", "POO");
        UniteEnseignement UML = new UniteEnseignement("INF 1326", "UML");
        
        poo.getInscriptionUEs().add(new InscriptionUE(et1, poo));
        poo.getInscriptionUEs().add(new InscriptionUE(et2, poo));
        poo.getInscriptionUEs().add(new InscriptionUE(et3, poo));
        */
        
       }
       
        
        
}
