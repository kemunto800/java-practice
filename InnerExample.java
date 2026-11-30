class Computer {
    public void playMusic() {
        System.out.println("playing music");
    }

    public String getMeAPen(int cost) {
        return "pen";
    }
}

public class InnerExample {
    public static void main(String[] args) {
        Computer obj = new Computer();
        obj.playMusic();
    }
}