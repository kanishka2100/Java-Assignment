class q15 {

    public static void main(String[] args) {

        int a = 1, b = 2;

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("a = " + a + " b = " + b);

        int x = 100, y = 50;

        x = x ^ y;
        y = x ^ y;
        x = x ^ y;

        System.out.println("a = " + x + " b = " + y);
    }
}