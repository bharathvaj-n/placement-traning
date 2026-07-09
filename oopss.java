class GrandParent {
    void land() {
        System.out.println("Grandparent owns land");
    }
}

class Parent extends GrandParent {
    void house() {
        System.out.println("Parent owns house");
    }
}

class Child extends Parent {
    void car() {
        System.out.println("Child owns car");
    }
}

public class oopss {
    public static void main(String[] args) {
        Child c = new Child();

        c.land();
        c.house();
        c.car();
    }
}