public class MotDePasse {
    private String password;
    private static MotDePasse instance;
    
    private MotDePasse (){
        password = "null";
    }

    public static MotDePasse getIntance(){
        if (instance == null)
            instance = new MotDePasse();
        return instance;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public void changePassword(String exPassword, String newPassword){
        if (this.password == exPassword)
        {   
            this.password = newPassword;
            System.out.println("Mot de passe change !!!");
        }
        else
        {
            System.out.println("Mot de passe non change XXX");
        }
    }

    public String toString(){
        return "Votre mot de passe est " + password;
    }
}
