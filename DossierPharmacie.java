import java.util.*;
public class DossierPharmacie {
    private String nom;
    private HashMap<String, Patient> patients;
    public DossierPharmacie(String n) {
        nom = n;
        patients = new HashMap<String, Patient>();
    }
    void nouveauPatient ( String nom , String [] ord ){
        String nomMinuscule = nom.toLowerCase();
        if(!patients.containsKey(nomMinuscule)){
            Patient p = new Patient(nom);
            for(String m: ord){
                p.ajoutMedicament(m);
            }
            patients.put(nomMinuscule, p);
        }
    }
    public boolean ajoutMedicament (String nom, String m){
        String nomMinuscule = nom.toLowerCase();
        if(patients.containsKey(nomMinuscule)){
            patients.get(nomMinuscule).ajoutMedicament(m);
            return true;
        }
        return false;
    }
    public void affichePatient (String nom){
        String nomMinuscule = nom.toLowerCase();
        if(patients.containsKey(nomMinuscule))
        {
            Patient p = patients.get(nomMinuscule);
            System.out.println(p.getNom());
            System.out.println(p.getOrdonnance());
        }
        else{
            System.out.println("Patient n'est pas enregistré");
        }
        
    }
    public void affiche (){
        System.out.println("Pharmacie: " + nom);
        for(Patient p : patients.values()){
            System.out.println("  " + p.getNom() + " : " + p.getOrdonnance());
        }
    }
    public Collection <String > affichePatientAvecMedicament (String m){
        Collection<String> patientsAvecMedicament = new ArrayList<>();
        for (Patient patient : patients.values()) {
            if (patient.contientMedicament(m)) {
                patientsAvecMedicament.add(patient.getNom());
            }
        }
        return patientsAvecMedicament;
    }
}