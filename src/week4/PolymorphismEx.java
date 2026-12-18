package week4;

class Mat {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class PolymorphismEx {
    public static void main(String[] args) {
        Mat obj = new Mat();
        System.out.println(obj.add(10, 20));
        System.out.println(obj.add(10, 20, 30));
    }
}
/*
Polymorphism - 2 types
CompileTime Polymorphism (method overloading)
RunTime Polymorphism (method overriding)

-------------------------------------------
CompileTime Polymorphism  (method overloading)
------------------------------------------------
same class
method name should be same
return type should be same
no of parameters should be different

---------------------------------------
RunTime Polymorphism  (method overriding)
-----------------------------
multiple classes
method name should be same
return type should be same
no of parameters should be same
 */
