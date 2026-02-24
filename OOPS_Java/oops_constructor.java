package OOPS_Java;

class oops_constructor {

    int number;

    // Constructor
    oops_constructor() {
        number = 10;
        System.out.println("Constructor is called");
    }

    void show() {
        System.out.println("Number: " + number);
    }

    public static void main(String[] args) {

        oops_constructor obj = new oops_constructor(); // constructor called automatically
        obj.show();
    }
}
