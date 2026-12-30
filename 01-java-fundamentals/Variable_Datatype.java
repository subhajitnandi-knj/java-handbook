public class Variable_Datatype {

    public static void main(String[] args) {
         
        //Primitive Data Types
        byte b = 10; 
        short s = 100;
        int i = 1000;
        long l = 10000L;
        float f = 10.5f;
        double d = 20.5;
        char c = 'A';
        boolean bool = true;

        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + bool);

        //Non-Primitive Data Types

        String str = "Hello, World!";
        System.out.println("String: " + str);

        Integer integerObj = 100;
        System.out.println("Integer: " + integerObj);
        System.out.println("Integer: " + integerObj.getClass().getName());

        int intPrimitive = integerObj;
        System.out.println("int primitive: " + intPrimitive);

        //Autoboxing and Unboxing

        //Autoboxing
        Integer autoBoxed = intPrimitive;
        System.out.println("Auto-boxed Integer: " + autoBoxed);

        //Unboxing
        int unboxed = autoBoxed;
        System.out.println("Unboxed int: " + unboxed);

        //Wrapper class for boolean
        Boolean booleanObj = bool;
        System.out.println("Boolean object: " + booleanObj);

        boolean boolPrimitive = booleanObj;
        System.out.println("boolean primitive: " + boolPrimitive);


    }
    
}
