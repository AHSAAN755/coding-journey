class test{
    int x=10;
}
public class main {
    public static void main(String[] args) {
        test a=new test();
        test b=a;
        b.x=50;
        System.out.println(a.x);
    }
}
