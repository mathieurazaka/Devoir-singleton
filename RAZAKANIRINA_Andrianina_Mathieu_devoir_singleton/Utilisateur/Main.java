public class Main {
    public static void main(String[] args) {
        Utilisateur u = Utilisateur.getInstance();
        u.setFirstName("Votre nom");
        u.setLastName("Votre prenom");
        System.out.println(u.toString());
        u.changeFirstName("Votre nom", "Votre nouveu nom");
        u.changeLastName("Votre prenom", "Votre nouveau prenom");
        System.out.println(u.toString());
    }    
}
