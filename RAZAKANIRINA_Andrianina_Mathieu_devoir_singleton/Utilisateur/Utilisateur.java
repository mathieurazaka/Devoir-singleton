public class Utilisateur {
    private String firstName;
    private String lastName;
    private static Utilisateur instance;

    private Utilisateur(){
        firstName = null;
        lastName = null;
    }

    public static Utilisateur getInstance(){
        if (instance == null)
            instance = new Utilisateur();
        return instance;
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public void changeFirstName(String exFirstName, String newFirstName){
        if ( this.firstName == exFirstName){
            this.firstName = newFirstName;
            System.out.println("Nom changer avec succes !!!");
        }
        else{
            System.out.println("Nom non changer XXX");
        }
    }

    public void changeLastName(String exLastName, String newLastName){
        if ( this.lastName == exLastName){
            this.lastName = newLastName;
            System.out.println("Prenom changer avec succes !!!");
        }
        else{
            System.out.println("Prenom non changer XXX");
        }
    }

    public String toString(){
        return "L'utilisateur en ce momment est " + firstName + " " + lastName + " !!!";
    }
}