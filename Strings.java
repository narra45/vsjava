public class Strings {
        public static void main(String[] args) {

                // Creating Strings
                String s1 = "  Java Programming  ";
                String s2 = "Java";
                String s3 = "JAVA";
                String s4 = "Java Programming";

                // 1. length()
                System.out.println("Length: " + s1.length());

                // 2. charAt()
                System.out.println("charAt(1): " + s2.charAt(1));

                // 3. concat()
                System.out.println("concat(): " + s2.concat(" Language"));

                // 4. equals()
                System.out.println("equals(): " + s2.equals(s3));

                // 5. equalsIgnoreCase()
                System.out.println("equalsIgnoreCase(): " + s2.equalsIgnoreCase(s3));

                // 6. compareTo()
                System.out.println("compareTo(): " + s2.compareTo(s3));

                // 7. compareToIgnoreCase()
                System.out.println("compareToIgnoreCase(): " + s2.compareToIgnoreCase(s3));

                // 8. toUpperCase()
                System.out.println("toUpperCase(): " + s2.toUpperCase());

                // 9. toLowerCase()
                System.out.println("toLowerCase(): " + s3.toLowerCase());

                // 10. trim()
                System.out.println("trim(): '" + s1.trim() + "'");

        }
}
