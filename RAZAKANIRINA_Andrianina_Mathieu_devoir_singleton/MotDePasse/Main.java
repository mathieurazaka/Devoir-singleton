public class Main {
    public static void main(String[] args) {
        MotDePasse m = MotDePasse.getIntance();
        m.setPassword("VotreMotDePasse");
        System.out.println(m.toString());
        m.changePassword("VotreMotDePasse", "VotreNouveauMotDePasse");
        System.out.println(m.toString());
    }   
}
