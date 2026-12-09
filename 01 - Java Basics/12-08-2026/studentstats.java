public class studentstats {
    public static void main(String[] args) {
        int[] mrk = { 100, 90, 80, 70, 60 };
        int ttl = mrk[0] + mrk[1] + mrk[2] + mrk[3] + mrk[4];
        int avg = ttl / mrk.length;
        System.out.println("Ttl marks: " + ttl);
        System.out.println("Avg marks: " + avg);
    }
}
