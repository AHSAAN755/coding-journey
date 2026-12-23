class parent {

    public parent() {
        System.out.println("Parent Constructor");
    }
}
class child extends parent{

    public child() {
    System.out.println("Child Constructor");
    }
}
public class inherit{
    public static void main(String[] args) {
        child obj=new child();
    }
}
