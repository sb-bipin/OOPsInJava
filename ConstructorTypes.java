// class DefaultConstructor {
// int id = 1;
// String name = "Bipin Poudel B";

// DefaultConstructor() {
// System.out.println("Default Constructor Called");
// }

// void display() {
// System.out.println(id + " " + name);
// }

// public static void main(String[] args) {
// DefaultConstructor s = new DefaultConstructor();
// s.display();
// }
// }

// class ParameterizedConstructor {
// int id;
// String name;

// ParameterizedConstructor(int i, String n) {
// id = i;
// name = n;
// }

// void display() {
// System.out.println(id + " " + name);
// }

// public static void main(String[] args) {
// ParameterizedConstructor s1 = new ParameterizedConstructor(101, "Bipin Poudel
// B");
// s1.display();
// }
// }

// class CopyConstructor {
// int id;
// String name;

// // Parameterized Constructor
// CopyConstructor(int i, String n) {
// id = i;
// name = n;
// }

// // Copy Constructor
// CopyConstructor(CopyConstructor s) {
// id = s.id;
// name = s.name;
// }

// void display() {
// System.out.println(id + " " + name);
// }

// public static void main(String[] args) {
// CopyConstructor s1 = new CopyConstructor(001, "Mr. SB Bipin The Great");
// CopyConstructor s2 = new CopyConstructor(s1);
// s2.display();
// }
// }

// class Rectangle {
// int length, breadth;

// Rectangle() {
// length = breadth = 2;
// }

// Rectangle(int l, int b) {
// length = l;
// breadth = b;
// }

// int area() {
// return length * breadth;
// }

// public static void main(String[] args) {
// Rectangle r1 = new Rectangle();
// Rectangle r2 = new Rectangle(5, 4);

// System.out.println("Area 1: " + r1.area());
// System.out.println("Area 2: " + r2.area());
// }
// }
