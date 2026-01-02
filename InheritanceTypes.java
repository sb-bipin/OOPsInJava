// // // // class SomeAnimal {
// // // // void eat() {
// // // // System.out.println("Animal eats");
// // // // }
// // // // }

// // // // class Dogs extends SomeAnimal {
// // // // void bark() {
// // // // System.out.println("Dogs barks");
// // // // }
// // // // }

// // // // public class InheritanceTypes {
// // // // public static void main(String[] args) {
// // // // Dogs d = new Dogs();
// // // // d.eat();
// // // // d.bark();
// // // // }
// // // // }

// // // // class SomeAnimal {
// // // // void eat() {
// // // // System.out.println("SomeAnimal eats");
// // // // }
// // // // }

// // // // class SomeDog extends SomeAnimal {
// // // // void bark() {
// // // // System.out.println("SomeDog barks");
// // // // }
// // // // }

// // // // class Puppy extends SomeDog {
// // // // void weep() {
// // // // System.out.println("Puppy weeps");
// // // // }
// // // // }

// // // // class MultilevelInheritance {
// // // // public static void main(String[] args) {
// // // // Puppy p = new Puppy();
// // // // p.eat();
// // // // p.bark();
// // // // p.weep();
// // // // }
// // // // }

// // // class ThisAnimal {
// // // void eat() {
// // // System.out.println("ThisAnimal eats");
// // // }
// // // }

// // // class ThisDog extends ThisAnimal {
// // // void bark() {
// // // System.out.println("ThisDog barks");
// // // }
// // // }

// // // class Cat extends ThisAnimal {
// // // void meow() {
// // // System.out.println("Cat meows");
// // // }
// // // }

// // // class HierarchicalInheritance {
// // // public static void main(String[] args) {
// // // ThisDog d = new ThisDog();
// // // Cat c = new Cat();
// // // d.eat();
// // // c.eat();
// // // }
// // // }

// // interface Apple {
// // void show();
// // }

// // interface Ball {
// // void display();
// // }

// // class Cats implements Apple, Ball {
// // public void show() {
// // System.out.println("Show method from Apple");
// // }

// // public void display() {
// // System.out.println("Display method from Ball");
// // }
// // }

// // class MultipleInheritance {
// // public static void main(String[] args) {
// // Cats obj = new Cats();
// // obj.show();
// // obj.display();
// // }
// // }

// interface A {
// void methodA();
// }

// interface B extends A {
// void methodB();
// }

// class C implements B {
// public void methodA() {
// System.out.println("Method A");
// }

// public void methodB() {
// System.out.println("Method B");
// }
// }

// class HybridInheritance {
// public static void main(String[] args) {
// C obj = new C();
// obj.methodA();
// obj.methodB();
// }
// }
