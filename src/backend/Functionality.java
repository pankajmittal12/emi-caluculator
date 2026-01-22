package backend;

public class Functionality {
    public String emiCalculate(String p, String r, String m){
        try {
            double p1 = Double.parseDouble(p);
            double r1 = Double.parseDouble(r);
            int m1 = Integer.parseInt(m);

            // monthly rate

            double monthlyRate = r1 / (12 * 100);

            //  calculation of emi

            double numerator = p1 * monthlyRate * Math.pow(1 + monthlyRate, m1);
            double denumerator = Math.pow(1 + monthlyRate, m1) - 1;
            double emi = numerator / denumerator;

            return String.format("%.2f", emi);
        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }
}