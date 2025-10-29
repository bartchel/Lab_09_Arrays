import java.util.Random;
import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        int[] dataPoints = new int[100];
        int valueMatch = 0;
        boolean match = false;

        int userValue = SafeInput.getRangedInt(in, "Enter a value 1 - 100:", 1, 100);

        for (int i = 0; i < dataPoints.length; i++)
        {
            dataPoints[i] = rnd.nextInt(100) + 1;
            System.out.printf("%d | ", dataPoints[i]);

            if (dataPoints[i] == userValue)
            {
                valueMatch++;
                match = true;
                System.out.println("\nThe value " + userValue + " was found at array index " + i);
                break;
            }
        }

        if (!match)
        {
            System.out.println("\nYour value: " + userValue + " was not found in the array.");
        }

        int min = dataPoints[0];
        int max = dataPoints[0];

        for (int i = 1; i < dataPoints.length; i++)
        {
            if (dataPoints[i] < min)
            {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max)
            {
                max = dataPoints[i];
            }
        }

        System.out.println("\nMinimum value in the array: " + min);
        System.out.println("Maximum value in the array: " + max);
        System.out.println("Average of dataPoints is: " + getAverage(dataPoints));

        in.close();
    }

    public static double getAverage(int values[])
    {
        double sum = 0;

        for (int i = 0; i < values.length; i++)
        {
            sum += values[i];
        }

        return sum / values.length;
    }
}
