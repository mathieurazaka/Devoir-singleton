public class Inscription {
    private String name;
    private String password;
    private static Inscription insctance;
    
    private Inscription(){
        this.name = null;
        this.password = null;
    }

    public static Inscription getInstance(){
        if(insctance == null){
            insctance = new Inscription();
        }
        return insctance;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public String toString(){
        return "Votre login est " + name + " | " + password + " !!!";
    }
}
