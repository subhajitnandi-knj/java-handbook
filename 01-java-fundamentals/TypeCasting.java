public class TypeCasting {
    public static void main(String[] args) {


        //Implicit Casting (Widening)
        int i = 100;
        long l = i; // int is implicitly cast to long
        float f = l; // long is implicitly cast to float
        char c = 'B'; // char is implicitly cast to int
        int charToInt = c; // char is implicitly cast to int (ASCII value of 'A')

        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("char: " + c);
        System.out.println("char to int: " + charToInt);

        //Explicit Casting (Narrowing)

        double d = 100.5;
        float floatNarrowed = (float) d; // double is explicitly cast to float
        long longNarrowed = (long) floatNarrowed; // float is explicitly cast to long
        int intNarrowed = (int) longNarrowed; // long is explicitly cast to int

        System.out.println("double: " + d);
        System.out.println("float narrowed: " + floatNarrowed);
        System.out.println("long narrowed: " + longNarrowed);
        System.out.println("int narrowed: " + intNarrowed);

        int num = 130;
        byte byteNarrowed = (byte) num; // int is explicitly cast to byte
        System.out.println("int: " + num);
        System.out.println("byte narrowed: " + byteNarrowed);

        int num1 = 67;
        char charNarrowed = (char) num1; // int is explicitly cast to char
        System.out.println("int: " + num1);
        System.out.println("char narrowed: " + charNarrowed);

        //Wrapper Classes and Autoboxing/Unboxing

        int primitiveInt = 42;
        Integer wrapperInt = primitiveInt; // Autoboxing: int to Integer
        int unboxedInt = wrapperInt; // Unboxing: Integer to int
        String str = wrapperInt.toString(); // Converting Integer to String

        System.out.println("primitive int: " + primitiveInt);
        System.out.println("wrapper Integer: " + wrapperInt);
        System.out.println("unboxed int: " + unboxedInt);
        System.out.println("String: " + str);
        
        
    }
}
