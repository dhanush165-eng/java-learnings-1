class example1 {
    void hello(){
      System.out.println("Hello");  
    }
    public static void main(String[] args) {
        example1 obj=new example1();
        obj.hello();
    }

}
class Example2 {
    void add(int a, int b) {
        System.out.println(a+b);
    }
    public static void main(String[]args) {
        Example2 obj = new Example2();
        obj.add(10, 20);
    }
}
class Example3 {
    int getNumber() {
        return 10;
    }
    public static void main(String[] args) {
        Example3 obj = new Example3();
        int result = obj.getNumber();
        System.out.println(result);
    }
}
class Example5 {
    static void staticMethod(){
        System.out.println("I am static");
    }
    void instanceMethod(){
        System.out.println("I am instance");
    }
    public static void main(String[] args){
        staticMethod();
        Example5 obj = new Example5();
        obj.instanceMethod();
    }   
    
    }
