import java.util.Random;

public class Task2 {
    public static void main(String[] args) {

        Random rnd = new Random(100);
        int[] dataPoints = new int[100];

        int val = rnd.nextInt(100) + 1;
        int index = rnd.nextInt(dataPoints.length);

        for(int i = 1; i < dataPoints.length; i++)
        {
            dataPoints[i] =rnd.nextInt(100) + 1;
            System.out.printf("%-4d\t", dataPoints[i]);
        }

    }
}