import java.util.*;

class Stu {
    int i;
    String n;
    int m;

   Stu(int i, String n, int m) {
        this.i = i;
        this.n = n;
        this.m = m;
    }
}

class NameComparator implements Comparator<Stu> {
   public int compare(Stu a, Stu b) {
       return a.n.compareTo(b.n);
    }
}

public class studentcompare {
    public static void main(String[] args) {
       ArrayList<Stu> l = new ArrayList<>();

       l.add(new Stu(101, "Kaipulla", 85));
       l.add(new Stu(102, "Naai Sekar", 90));
       l.add(new Stu(103, "Nesamani", 75));
       l.add(new Stu(104, "Powerstar", 80));

       Collections.sort(l, new NameComparator());

       for (int x = 0; x < l.size(); x++) {
           Stu s = l.get(x);
           if (x > 0) System.out.print(" | ");
           System.out.printf("%d %s %d", s.i, s.n, s.m);
        }
       System.out.println();
    }
}
