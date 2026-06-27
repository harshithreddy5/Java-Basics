public class Main {
    public static void main(String[] args) {
        String A = "Hello";
        String B = "Java";
        int a = A.length();
        int b = B.length();
        System.out.println(a + b);

        String c = A.substring(0, 1).toUpperCase() + A.substring(1);
        String d = B.substring(0, 1).toUpperCase() + B.substring(1);
        System.out.println(c + " " + d);


    }
}