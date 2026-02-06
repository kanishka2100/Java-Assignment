class q12{

    static int add(int x, int y) {
        while (y != 0) {
            int carry = x & y;
            x = x ^ y;
            y = carry << 1;
        }
        return x;
    }

    static int subtract(int a, int b) {
        return add(a, add(~b, 1)); 
    }

    public static void main(String[] args) {
        System.out.println(subtract(15, 5));   
        System.out.println(subtract(10, 20));  
    }
}
