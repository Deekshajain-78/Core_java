public class FirstStr {
    public static void main(String[] args) {
        String s1 = "JAVA";
        // String s2 = "JAVA";
        String s2 = new String("JAVA");
        // reference comparison
        // if (s1 == s2) {
        // value comparisons
        if (s1.equals(s2)) {
            System.out.println("Value is equal");
        } else {
            System.out.println("Value is not equal");
        }

    }

}
