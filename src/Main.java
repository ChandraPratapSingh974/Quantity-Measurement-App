public class QuantityMeasurementApp {

    // Method to check equality of two feet values
    public boolean areEqualFeet(Double value1, Double value2) {

        // Validate inputs
        if (value1 == null || value2 == null) {
            throw new IllegalArgumentException("Values cannot be null");
        }

        // Compare values
        return Double.compare(value1, value2) == 0;
    }

    // Main method for testing
    public static void main(String[] args) {
        QuantityMeasurementApp app = new QuantityMeasurementApp();

        Double feet1 = 5.0;
        Double feet2 = 5.0;

        try {
            boolean result = app.areEqualFeet(feet1, feet2);
            System.out.println("Are both values equal? " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
