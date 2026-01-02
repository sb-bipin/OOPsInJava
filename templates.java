class Box<T> {
    private T value;

    Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void display() {
        System.out.println("Value: " + value);
    }
}

class GenericClassDemo {
    public static void main(String[] args) {

        Box<Integer> intBox = new Box<>(10);
        intBox.display();

        Box<String> strBox = new Box<>("Hello Java");
        strBox.display();

        Box<Double> doubleBox = new Box<>(25.5);
        doubleBox.display();
    }
}
