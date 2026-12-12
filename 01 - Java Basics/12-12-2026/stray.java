public class stray {
    public static void main(String[] args) {
        byte[] a = new byte[1];
        short[] b = new short[1];
        int[] c = new int[1];
        long[] d = new long[1];
        float[] e = new float[1];
        double[] f = new double[1];
        char[] g = new char[1];
        boolean[] h = new boolean[1];
        String[] i = new String[1];

        System.out.println("byte: " + a[0]);
        System.out.println("short: " + b[0]);
        System.out.println("int: " + c[0]);
        System.out.println("long: " + d[0]);
        System.out.println("float: " + e[0]);
        System.out.println("double: " + f[0]);
        System.out.println("char (Unicode value): " + (int) g[0]);
        System.out.println("boolean: " + h[0]);
        System.out.println("String: " + i[0]);
    }
}
