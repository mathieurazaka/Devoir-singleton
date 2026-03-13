public class Bienvenue {
    private String message;
    private static Bienvenue instance; 

    private Bienvenue (){
        message = "Bienvenue , dans cette jeu";
    }

    public static Bienvenue getInstance(){
        if(instance == null)
            instance = new Bienvenue();    
        return instance;
    }

    public String toString(){
        return message;
    }
}
