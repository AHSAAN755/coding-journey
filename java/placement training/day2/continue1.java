public class continue1 {
    public static void main(String[] args) {
        int count=0;
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if(i==j)
                    continue;
                count++;
            }
        }
        System.out.println(count);
    }
}
