class question28{
    static int fact(int n){
        int f = 1;
        for(int i=1 ; i<=n ; i++){
            f = f*i;
        }
        return f;
    } 
    public static void main(String[] args) {
        int result = fact(6);
        System.out.println("Factorial of 6 is: " + result);
    }
}
