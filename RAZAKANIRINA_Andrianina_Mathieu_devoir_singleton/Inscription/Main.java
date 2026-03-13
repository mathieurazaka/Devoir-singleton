public class Main {
    public static void main(String[] args) {
        Inscription i = Inscription.getInstance();
        i.setName("Votre nom");
        i.setPassword("VotreMotDePasse");
        System.out.println(i.toString());
    }
    
}