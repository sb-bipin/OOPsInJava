class GenericMethod {

    public static <T> void display(T element) {
        System.out.println("Element: " + element);
    }

    public static void main(String[] args) {

        display(100); // Integer
        display("Java"); // String
        display(45.75); // Double
        display(true); // Boolean
    }
}
