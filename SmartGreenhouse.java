import java.util.Scanner;

public class SmartGreenhouse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean pumpOn = false;
        System.out.println("Smart Greenhouse Simulation");
        while (true) {
            System.out.print("Enter temperature (C), or NaN for sensor failure: ");
            double temperature = scanner.nextDouble();
            System.out.print("Enter air humidity (%): ");
            double humidity = scanner.nextDouble();
            System.out.print("Enter soil moisture (0-100): ");
            int soil = scanner.nextInt();
            System.out.print("Enter light reading (0-1023): ");
            int light = scanner.nextInt();
            System.out.print("Enter temperature limit (20-40): ");
            int limit = scanner.nextInt();

            if (Double.isNaN(temperature) || Double.isNaN(humidity)) {
                pumpOn = false;
                System.out.println("Sensor error | Pump OFF | Window OPEN | Buzzer ON");
                System.out.println("Red ON | Green OFF | Yellow OFF");
            } else {
                boolean overheating = temperature > limit;
                if (soil < 30) {
                    pumpOn = true;
                } else if (soil >= 60) {
                    pumpOn = false;
                }
                boolean warning = overheating || humidity > 50 || humidity < 20 || soil < 30;
                System.out.println("Temperature: " + temperature + " C | Air humidity: " + humidity + "%");
                System.out.println("Soil moisture: " + soil + "% | Limit: " + limit + " C");
                System.out.println("Pump: " + state(pumpOn));
                System.out.println("Window: " + (overheating ? "OPEN" : "CLOSED"));
                System.out.println("Buzzer: " + state(overheating));
                System.out.println("Red: " + state(warning));
                System.out.println("Green: " + state(!warning));
                System.out.println("Yellow: " + state(light > 300));
                System.out.println("CSV: " + temperature + "," + humidity + "," + soil + "," + light + "," + limit + "," + (pumpOn ? 1 : 0) + "," + (overheating ? 1 : 0));
            }
            System.out.print("Continue? (yes/no): ");
            if (!scanner.next().equalsIgnoreCase("yes")) break;
        }
        scanner.close();
    }
    static String state(boolean on) {
        return on ? "ON" : "OFF";
    }
}
