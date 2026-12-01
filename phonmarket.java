public class market {
    public static void main(String[] args) {
       
        phone p1 = new phone();
        p1.setcolor(" Black");
        p1.setage(2025); 
        p1.settype('S');

        phone p2 = new phone();
        p2.setcolor(" Blue");
        p2.setage(2026);
        p2.settype('A');

        System.out.println("phone 1: " + p1.ToString());
        System.out.println("phone : " + p2.ToString());

    }  
}
