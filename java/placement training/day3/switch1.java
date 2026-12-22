public class switch1 {
    public static void main(String[] args) {
        for (int i = 0; i < 20; i++) {
            switch (i) {
                case 0:
                    i=i+2;
                case 1:
                    i=i+3;
                case 2:
                    i=i+4;
                default:
                    i=i+5;
                    break;
            }
            System.out.println(i);
        }
    }
}
