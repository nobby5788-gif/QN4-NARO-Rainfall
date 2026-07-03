import java.util.Random;

public class RainfallAnalysis {
    public static void main(String[] args) {
        Random rand = new Random();
        double[] rainfall = new double[30];
        double total = 0;
        int wetDays = 0;

        for (int i = 0; i < 30; i++) {
            rainfall[i] = rand.nextInt(61);
            total += rainfall[i];
            if (rainfall[i] > 30) {
                wetDays++;
            }
        }

        double average = total / 30;

        System.out.println("Total rainfall: " + total + " mm");
        System.out.println("Average rainfall: " + average + " mm");
        System.out.println("Wet days: " + wetDays);

        if (total <= 300) {
            System.out.println("Month classified as: Dry");
        } else if (total >= 600) {
            System.out.println("Month classified as: Flood-risk");
        } else {
            System.out.println("Month classified as: Normal");
        }
    }
}