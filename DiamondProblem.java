// class A {
// void show() {
// System.out.println("Class A");
// }
// }

// class B extends A {
// void show() {
// System.out.println("Class B");
// }
// }

// class C extends A {
// void show() {
// System.out.println("Class C");
// }
// }

// // At first this line caused an error because Java does not support multiple
// // inheritance directly to avoid the diamond problem.
// // Hence, the following line will cause a compile-time error.
// class D extends B,C
// {

// void show() {
// System.out.println("Class C");
// }
// }

// public class DiamondProblem {
// public static void main(String[] args) {
// D obj = new D();
// obj.show(); // This will cause a compile-time error due to ambiguity
// }
// }