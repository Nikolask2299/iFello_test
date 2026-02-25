

public class Task1 {

    public static void main(String[] args) {

        int[] res = new int[(int) (Math.random() * 100)];

        int min = Integer.MAX_VALUE;
        int max = 0;
        int sum = 0;
        for (int i = 0; i < res.length; i++) {
            res[i] = (int) (Math.random() * 1000000);

            if (res[i] < min) {
                min = res[i];
            }
            if (res[i] > max) {
                max = res[i];
            }

            sum += res[i];
        }
        

        System.out.println("min: " + min + " max: " + max + " avg: " + sum / res.length);
     
    }
}
