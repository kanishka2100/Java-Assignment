    class q17 {

    static int max(int a, int b) {
        int diff = a - b;

        
        int sign = (diff >> 31) & 1;
        return a - sign * diff;
    }

    public static void main(String[] args) {
        System.out.println(max(12, 45));  
        System.out.println(max(-5, -10));   
    }
}