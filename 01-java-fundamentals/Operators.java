public class Operators {

    public static void main(String[] args) {
        // Arithmetic Operators
        int a = 10;
        int b = 5;
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        // Increment and Decrement Operators
        System.out.println("a++ = " + (a++)); // Post-increment
        System.out.println("a-- = " + (a--)); // Post-decrement
        System.out.println("++b = " + (++b)); // Pre-increment
        System.out.println("--b = " + (--b)); // Pre-decrement

        // Relational Operators
        System.out.println("a == b = " + (a == b)); // Equal to
        System.out.println("a != b = " + (a != b)); // Not equal to
        System.out.println("a > b = " + (a > b)); // Greater than
        System.out.println("a < b = " + (a < b)); // Less than
        System.out.println("a >= b = " + (a >= b)); // Greater than or equal to
        System.out.println("a <= b = " + (a <= b)); // Less than or equal to

        // Logical Operators
        System.out.println("a > 0 && b > 0 = " + (a > 0 && b > 0)); // Logical AND
        System.out.println("a > 0 || b < 0 = " + (a > 0 || b < 0)); // Logical OR
        System.out.println("!(a > 0) = " + (!(a > 0))); // Logical NOT

        // Assignment Operators
        int c = 10;
        c += 5; // c = c + 5
        System.out.println("c += 5: " + c);
        c -= 3; // c = c - 3
        System.out.println("c -= 3: " + c);
        c *= 2; // c = c * 2
        System.out.println("c *= 2: " + c);
        c /= 4; // c = c / 4
        System.out.println("c /= 4: " + c);
        c %= 3; // c = c % 3
        System.out.println("c %= 3: " + c);

        // Ternary Operator
        int max = (a > b) ? a : b;
        System.out.println("Max of a and b = " + max);

        // Bitwise Operators
        System.out.println("a & b = " + (a & b)); // Bitwise AND
        System.out.println("a | b = " + (a | b)); // Bitwise OR
        System.out.println("a ^ b = " + (a ^ b)); // Bitwise XOR
        System.out.println("~a = " + (~a)); // Bitwise NOT
        System.out.println("a << 1 = " + (a << 1)); // Left shift
        System.out.println("a >> 1 = " + (a >> 1)); // Right shift
        System.out.println("a >>> 1 = " + (a >>> 1)); // Unsigned right shift

        // Shift Operators
        System.out.println("a << 2 = " + (a << 2)); // Left shift by 2
        System.out.println("a >> 2 = " + (a >> 2)); // Right shift by 2
        System.out.println("a >>> 2 = " + (a >>> 2)); // Unsigned right shift by 2
    }
}