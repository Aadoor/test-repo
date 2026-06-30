public class printoout {
    public static int id = 500;
    public static String name;

    public static void print(){
        System.out.println("........ print ...............");
        System.out.println("Id" + id);
        System.out.println(" NAme :" + name);
      
    }

    public static String dispaly() {
        System.out.println(".........dispay.......");
        System.out.println("Id" + id);
        System.out.println("Name" + name);
        return "hello";

    }

    public static Integer Calculate() {
        System.out.println("............Calculate............");
        int a = 33;
        int b = 22;
        return a + b;
    }

    public static void main(String[] args) {
        int sum = Calculate();
        System.out.println(2222 + sum + 555555);
    }

}
