public class StringFunctions {
    public static void main(String[] args) {

        String str = "  Hello, World!  ";
        String str2 = "Java Programming";

        System.out.println("Length: " + str.length());
        System.out.println("Is Empty: " + str.isEmpty());
        System.out.println("Upper Case: " + str.toUpperCase());
        System.out.println("Lower Case: " + str.toLowerCase());
        System.out.println("Trim: " + str.trim());
        System.out.println("Contains 'World': " + str.contains("World"));
        System.out.println("Starts With '  Hello': " + str.startsWith("  Hello"));
        System.out.println("Ends With '!  ': " + str.endsWith("!  "));
        System.out.println("Index Of 'o': " + str.indexOf("o"));
        System.out.println("Char At 7: " + str.charAt(7));
        System.out.println("Substring(2, 7): " + str.substring(2, 7));
        System.out.println("Replace 'World' with 'Java': " + str.replace("World", "Java"));
        System.out.println("Equals: " + "hello".equals("HELLO"));
        System.out.println("Equals Ignore Case: " + "hello".equalsIgnoreCase("HELLO"));

        String[] parts = str2.split(" ");
        System.out.println("Split [0]: " + parts[0]);
        System.out.println("Split [1]: " + parts[1]);

        System.out.println("Value Of 123: " + String.valueOf(123));
        System.out.println("Repeat: " + "Ha".repeat(3));
    }
}
