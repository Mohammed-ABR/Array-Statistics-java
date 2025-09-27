import java.util.Scanner;
public class ArrayStatisticsjava
{
    public static int getSum(int[] arr)
    {
        int sum = 0;
        for (int num : arr)
        {
            sum += num;
        }
        return sum;
    }

    public static int getMax(int[] arr)
    {
        int max = arr[0];
        for (int num : arr)
        {
            if (num > max)
            {
                max = num;
            }
        }
        return max;
    }

    public static int getMin(int[] arr)
    {
        int min = arr[0];
        for (int num : arr)
        {
            if (num < min)
            {
                min = num;
            }
        }
        return min;
    }

    public static double getAverage(int[] arr)
    {
        int sum = getSum(arr);
        return (double) sum / arr.length;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++)
        {
            numbers[i] = sc.nextInt();
        }

        System.out.println("Maximum value = " + getMax(numbers));
        System.out.println("Minimum value = " + getMin(numbers));
        System.out.println("Sum = " + getSum(numbers));
        System.out.println("Average = " + getAverage(numbers));
    }
}