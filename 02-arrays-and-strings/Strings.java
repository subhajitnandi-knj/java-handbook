public class Strings {

    public static void main(String[] args) {
        String str = "Hello, World!";
        System.out.println(str);

        System.out.println("String length: " + str.length());
        System.out.println("First character: " + str.charAt(0));
        System.out.println("Last character: " + str.charAt(str.length() - 1));

        // for(int i = 0; i < str.length(); i++) {
        //     System.out.println(str.charAt(i));
        // }

        // for( char ch : str.toCharArray()) {
        //     System.out.println(ch);
        // }

        String substring = str.substring(0, 5);
        System.out.println("Substring: " + substring);
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());
        System.out.println("Contains 'World': " + str.contains("World"));
        System.out.println("Starts with 'Hello': " + str.startsWith("Hello"));
        System.out.println("Ends with '!': " + str.endsWith("!"));
        System.out.println("Index of 'World': " + str.indexOf("World"));
        System.out.println("Last index of 'o': " + str.lastIndexOf("o"));
        System.out.println("Replace 'World' with 'Java': " + str.replace("World", "Java"));
    }
    
}
