class parent {
    void bike (){
        System.out.println("bike is running");
    }
}
class child extends parent {
    void college (){
        System.out.println("Child in college");

    }
}
class oops
{
    public static void main(String[] args) {
        child c = new child();
        c.bike();
        c.college();
    }
}
