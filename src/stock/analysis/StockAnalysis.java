package stock.analysis;
import java.util.ArrayList;

public class StockAnalysis {

    public static double calculateAveragePrice(float[] prices) {
        float sum = 0;
        for (float price : prices) {
            sum += price;
        }
        return sum / prices.length;
    }

    public static float findMaximumPrice(float[] prices) {
        float max = prices[0];
        for (float price : prices) {
            if (price > max) {
                max = price;
            }
        }
        return max;
    }

    public static int countOccurrences(float[] prices, float target) {
        int count = 0;
        for (float price : prices) {
            if (price == target) {
                count++;
            }
        }
        return count;
    }

    public static ArrayList<Float> computeCumulativeSum(ArrayList<Float> prices) {
        ArrayList<Float> cumulativeList = new ArrayList<>();
        float currentSum = 0;
        for (float price : prices) {
            currentSum += price;
            cumulativeList.add(currentSum);
        }
        return cumulativeList;
    }

    public static void main(String[] args) {
        // Sample data for 10 days
        float[] stockArray = {150.5f, 152.0f, 149.5f, 152.0f, 155.0f, 152.0f, 158.5f, 160.0f, 159.0f, 162.5f};
        
        ArrayList<Float> stockArrayList = new ArrayList<>();
        for (float price : stockArray) {
            stockArrayList.add(price);
        }

        // Method Calls
        double average = calculateAveragePrice(stockArray);
        float maxPrice = findMaximumPrice(stockArray);
        int occurrences = countOccurrences(stockArray, 152.0f);
        ArrayList<Float> cumulativeSums = computeCumulativeSum(stockArrayList);

        // Output Results
        System.out.println("--- Stock Analysis Results ---");
        System.out.printf("Average Stock Price: %.2f\n", average);
        System.out.println("Maximum Stock Price: " + maxPrice);
        System.out.println("Occurrences of 152.0: " + occurrences);
        System.out.println("Cumulative Sums: " + cumulativeSums);
    }
}