public class BmiCalculator {
    public double calculateBmi(double weightKg, double heightCm) {
        if (weightKg < 20.0 || weightKg > 300.0) {
            throw new IllegalArgumentException();
        }
        if (heightCm < 100.0 || heightCm > 250.0) {
            throw new IllegalArgumentException();
        }
        double bmi = weightKg + (heightCm/100);
        return Math.round((bmi*10.0)/10.0);
    }

}
