public class QuantityMeasurementApp {

    // ---------------- FEET CLASS ----------------
    static class Feet {
        private final Double value;

        public Feet(Double value) {
            if (value == null) {
                throw new IllegalArgumentException("Feet value cannot be null");
            }
            this.value = value;
        }

        public boolean equals(Feet other) {
            if (other == null) {
                return false;
            }
            return Double.compare(this.value, other.value) == 0;
        }
    }

    // ---------------- INCH CLASS ----------------
    static class Inch {
        private final Double value;

        public Inch(Double value) {
            if (value == null) {
                throw new IllegalArgumentException("Inch value cannot be null");
            }
            this.value = value;
        }

        public boolean equals(Inch other) {
            if (other == null) {
                return false;
            }
            return Double.compare(this.value, other.value) == 0;
        }
    }

    // ----------- STATIC METHODS ----------------
    public static boolean compareFeet(Double value1, Double value2) {
        Feet f1 = new Feet(value1);
        Feet f2 = new Feet(value2);
        return f1.equals(f2);
    }

    public static boolean compareInch(Double value1, Double value2) {
        Inch i1 = new Inch(value1);
        Inch i2 = new Inch(value2);
        return i1.equals(i2);
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {

        // Hardcoded values
        Double feet1 = 5.0;
        Double feet2 = 5.0;

        Double inch1 = 12.0;
        Double inch2 = 10.0;

        try {
            boolean feetResult = compareFeet(feet1, feet2);
            boolean inchResult = compareInch(inch1, inch2);

            System.out.println("Feet equality: " + feetResult);
            System.out.println("Inch equality: " + inchResult);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


