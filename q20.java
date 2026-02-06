class MultiplyBySeven {

    static int multiplyBy7(int n) {
        return (n << 3) - n;  
    }

    public static void main(String[] args) {
        System.out.println(multiplyBy7(3));   
        System.out.println(multiplyBy7(10));  
    }
}