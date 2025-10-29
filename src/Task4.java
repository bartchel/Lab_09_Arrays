import java.util.Random;

public class Task4 {
    public static void main(String[] args) {

        Random rnd = new Random();
        int[] dataPoints = new int[100];


        int sum = 0;
        double ave = 0;
        int val = rnd.nextInt(100) + 1;
        int index = rnd.nextInt(dataPoints.length);

        for(int i = 0; i < dataPoints.length; i++)
        {
            dataPoints[i] =rnd.nextInt(100) + 1;
            System.out.printf("%d | ", dataPoints[i]);
            sum += dataPoints[i];

        }

        ave = sum / 100;

        System.out.println("");
        System.out.println("The sum of the random array dataPoints is: " + sum );
        System.out.println("The average of the random array dataPoints is: " + ave );
    }
}