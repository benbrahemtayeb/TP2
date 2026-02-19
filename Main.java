import java.util.*;
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TEST PHARMACIE ===\n");
     
        DossierPharmacie pharmacie = new DossierPharmacie("Pharmacie Benbrahem");
        
        String[] ord1 = {"doliprane", "gripex", "maxilase"};
        String[] ord2 = {"fervex", "Doliprane", "vitamine C"};
        String[] ord3 = {"Paracetamol", "zori9a"};
        
        pharmacie.nouveauPatient("Ahmed Majdoub", ord1);
        pharmacie.nouveauPatient("John Awounallah", ord2);
        pharmacie.nouveauPatient("Yessine Bjaoui", ord3);
        
       
        System.out.println("1. Tous les patients:");
        pharmacie.affiche();
        System.out.println();
        
        System.out.println("2. Patient spécifique:");
        pharmacie.affichePatient("Ahmed Majdoub");
        System.out.println();
        
        System.out.println("3. Ajout médicament:");
        boolean ajout = pharmacie.ajoutMedicament("Yessine Bjaoui", "antibiotique");
        if(ajout){
            System.out.println("Ajout à Yessine Bejaoui est réussi");
        }
        else{
            System.out.println("Ajout à Yessine Bejaoui est échec");
        }
        System.out.println("===============");
        pharmacie.affichePatient("Yessine Bjaoui");
        System.out.println();
        
        System.out.println("4. Recherche par médicament:");
        System.out.println("Patients avec Doliprane: " + 
                          pharmacie.affichePatientAvecMedicament("Doliprane"));
        System.out.println("Patients avec zori9a: " + 
                          pharmacie.affichePatientAvecMedicament("zori9a"));
        System.out.println();
        System.out.println("5. Test:");
        Patient test = new Patient("Hamadi");
        test.ajoutMedicament("Zyrtec");
        test.ajoutMedicament("Aspirine");
        test.ajoutMedicament("Doliprane");
        
        System.out.println("Avant tri:");
        test.affiche();
        
        test.trieOrdonnance();
        System.out.println("Après tri:");
        test.affiche();
        System.out.println("Ordonnance vide: " + test.ordonnanceVide());
        System.out.println("contient zori9a: " + test.contientMedicament("zori9a"));
    }
}