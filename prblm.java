import java.math.BigInteger;

public class HashiraConstantDecimal {
    public static void main(String[] args) {
        int[] bases1 = {6, 15, 15, 16, 8, 3, 3, 6, 12, 7};
        String[] values1 = {
            "13444211440455345511",
            "aed7015a346d635",
            "6aeeb69631c227c",
            "e1b5e05623d881f",
            "316034514573652620673",
            "2122212201122002221120200210011020220200",
            "20120221122211000100210021102001201112121",
            "20220554335330240002224253",
            "45153788322a1255483",
            "1101613130313526312514143"
        };

        int[] bases2 = {10, 2, 10, 4};
        String[] values2 = {"4", "111", "12", "213"};

        int[] bases = bases2;
        String[] values = values2;

        BigInteger constant = BigInteger.ONE;
        for (int i = 0; i < bases.length; i++) {
            BigInteger val = new BigInteger(values[i], bases[i]);
            constant = constant.multiply(val.negate());
        }

        System.out.println(constant.toString());
    }
}