abstract class animal{
    abstract void sound();
    void sleep(){
        System.out.println("sleeping");
    }
}
class dog extends animal{
    void sound(){
        System.out.println("Barking");
    }
}
public class animal2 {
    public static void main(String[] args) {
        dog d = new dog();
        d.sound();
        d.sleep();
    }
}
