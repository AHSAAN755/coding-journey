class animal{
    void sound(){
        System.out.println("Animal sound");
    }
}
class dog extends animal{
    void sound(){
        System.out.println("Bark");
    }
}
public class animals {
    public static void main(String[] args) {
        animal a = new dog();
        a.sound();
    }
}
