class q14 {

    static int divide(int a, int b) {
        int sign = ((a < 0) ^ (b < 0)) ? -1 : 1;

        a = Math.abs(a);
        b = Math.abs(b);

        int q = 0;
        while (a >= b) {
            int t = b, m = 1;
            while ((t << 1) <= a) {
                t <<= 1;
                m <<= 1;
            }
            a -= t;
            q += m;
        }
        return sign * q;
    }

    public static void main(String[] args) {
        System.out.println(divide(43, 8));   
        System.out.println(divide(100, 10)); 
    }
}
