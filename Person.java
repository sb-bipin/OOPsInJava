public class Person {
    double height;
    double weight;

    Person(double height, double weight) {
        this.height = height;
        this.weight = weight;
    }

    public void showINfo() {
        System.out.println("Height is : " + height);
        System.out.println("Weight is : " + weight);
    }

    public static void main(String[] args) {
        Person person = new Person(5.7, 51);
        person.showINfo();

        Person person2 = new Person(5, 47.55);
        person2.showINfo();

    }
}
