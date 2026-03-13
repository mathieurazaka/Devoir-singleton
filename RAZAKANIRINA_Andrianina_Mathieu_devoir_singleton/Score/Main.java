public class Main {
    public static void main(String[] args) {
        Score s = Score.getInstance();
        System.out.println(s.toString());
        s.setPoints(10);
        System.out.println(s.toString());
    }    
}
