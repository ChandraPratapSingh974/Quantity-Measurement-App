public class QuantityMeasurementApp {

    // ----------- ENUM FOR UNITS ----------------
    enum Unit {
        FEET(1.0),
        INCH(1.0 / 12.0); // 1 inch = 1/12 feet

        private final double toFeetFactor;

        Unit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double toFeet(double value) {
            return value * toFeetFactor;
        }
    }

    // ----------- GENERIC LENGTH CLASS ----------------
    static class QuantityLength {
        private final Double value;
        private final Unit unit;

        public QuantityLength(Double value, Unit unit) {
            if (value == null) {
                throw new IllegalArgumentException("Value cannot be null");
            }
            if (unit == null) {
                throw new IllegalArgumentException("Unit cannot be null");
            }
            this.value = value;
            this.unit = unit;
        }

        // Convert to base unit (Feet)
        public double toFeet() {
            return unit.toFeet(value);
        }

        // Equality check after conversion
        public boolean equals(QuantityLength other) {
            if (other == null) return false;

            double thisInFeet = this.toFeet();
            double otherInFeet = other.toFeet();

            return Double.compare(thisInFeet, otherInFeet) == 0;
        }
    }

    // ----------- STATIC METHOD ----------------
    public static boolean compare(Double v1, Unit u1, Double v2, Unit u2) {
        QuantityLength q1 = new QuantityLength(v1, u1);
        QuantityLength q2 = new QuantityLength(v2, u2);
        return q1.equals(q2);
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {

        try {
            // Example 1: Same unit
            boolean result1 = compare(5.0, Unit.FEET, 5.0, Unit.FEET);

            // Example 2: Cross unit (1 ft = 12 inch)
            boolean result2 = compare(1.0, Unit.FEET, 12.0, Unit.INCH);

            // Example 3: Not equal
            boolean result3 = compare(2.0, Unit.FEET, 20.0, Unit.INCH);

            System.out.println("5 ft == 5 ft : " + result1);
            System.out.println("1 ft == 12 inch : " + result2);
            System.out.println("2 ft == 20 inch : " + result3);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}




