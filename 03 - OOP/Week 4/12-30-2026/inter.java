import java.util.*;
public class inter {
    public static void main(String[] args) {
        ArrayList<String> s = new ArrayList<>();
        s.add("pratheesh");
        s.add("amithab mama");
        s.add("mamitha baiju");
        s.add("kayadu loger");

        Iterator <String> i = s.iterator();
        while (i.hasNext()) {
            String n = i.next();
            if (n.equals("praneeth")) {
                i.remove();
            }
        }
    }
}
