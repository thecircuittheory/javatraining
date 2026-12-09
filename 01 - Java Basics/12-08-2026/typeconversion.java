public class typeconversion {
    public static void main(String[] args) {
        long a = 10;
        float b = a;
        System.out.println("long : " + a);
        System.out.println("float : " + b);

        float c = 3.14f;
        long d = (long) c;
        System.out.println("float : " + c);
        System.out.println("long : " + d);
    }
}

// Widening (Automatic):
// byte -> short -> int -> long -> float -> double
// char ---------> int -> long -> float -> double

// Narrowing (Manual):
// double -> float -> long -> int -> short -> byte
// double -> float -> long -> int -> char

// String: Not part of numeric type conversion.
// int -> String : String.valueOf(a)
// String -> int : Integer.parseInt(s)
