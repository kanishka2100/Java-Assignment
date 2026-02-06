class q18{

    public static void main(String[] args) {

        int n1 = 7;
        int n2 = 16;

        System.out.println(countSetBits(n1)); 
        System.out.println(countSetBits(n2)); 
    }

    static int countSetBits(int n) {
        int count = 0;

        while (n != 0) {
            count = count + (n & 1);
            n = n >> 1;
        }

        return count;
    }
}