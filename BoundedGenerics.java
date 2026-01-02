class BoundedGenerics {

    public static <T extends Number> void printSquare(T num) {
        double value = num.doubleValue();
        System.out.println("Square: " + (value * value));
    }

    public static void main(String[] args) {

        printSquare(5); // Integer
        printSquare(3.5); // Double
        printSquare(2L); // Long

        // printSquare("Java"); // Compile-time error is thrown in this line
    }
}
