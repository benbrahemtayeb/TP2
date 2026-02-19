import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Patient{
    private String nom ;
    private Set <String > ordonnance ;
    public Patient (String n){
        nom = n ;
        ordonnance = new HashSet <String >();
    }
    public String getNom () { 
        return nom ;
    }
    public boolean ordonnanceVide(){
        return ordonnance.isEmpty();
    }
    public void ajoutMedicament(String m){
        ordonnance.add(m.toLowerCase());
    }
    public void affiche(){
        System.out.println("Patient: "+nom);
        System.out.println(ordonnance);
    }
    public boolean contientMedicament (String m){
        return ordonnance.contains(m.toLowerCase());
    }
    public Set<String> getOrdonnance() {
        return ordonnance;
    }
    public void trieOrdonnance(){
        TreeSet<String> setTrie=new TreeSet<>(ordonnance);
        ordonnance=setTrie;
    }
}