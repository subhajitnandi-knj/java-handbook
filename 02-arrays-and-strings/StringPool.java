public class StringPool {

    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "Hello";
        String str3 = new String("Hello");

        System.out.println(str1 == str2); // true, same reference in string pool
        System.out.println(str1 == str3); // false, different reference
        System.out.println(str1.equals(str3)); // true, same content

        String str5 = str1+"World";
        String str6 = "HelloWorld";
        System.out.println(str5 == str6); // false, str5 is created at runtime, str6 is in string pool
        System.out.println(str5.equals(str6)); // true, same content

        String str7 = "Hello";
        String str8 = "World";

        String str9 = "HelloWorld";
        String str10 = str7 + str8;
        String str11 = "Hello"+"World";
        System.out.println(str9 == str10);
        System.out.println(str9.equals(str10)); 
        System.out.println(str9 == str11); // true, both are in string pool
        System.out.println(str9.equals(str11)); // true, same content
    }
    
}
