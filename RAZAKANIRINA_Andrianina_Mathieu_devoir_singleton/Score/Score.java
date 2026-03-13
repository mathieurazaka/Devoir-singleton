public class Score {
    private int points;
    private static Score instance;

    private Score(){
        points = 0;
    }

    public static Score getInstance(){
        if (instance == null)
            instance = new Score();
        return instance;
    }

    public void setPoints(int pts){
        points += pts;
    }

    public String toString(){
        return "Votre score est de " + points ;
    }
}
