public class binomial {
    public static int factorial(int n){
        int f = 1;
        for(int i=1;i<=n;i++){
            f = f*i;
        }
        return f;
    }
    public static int binomial(int n,int r){
        int nfac = factorial(n);
        int rfac = factorial(r);
        int nmrfac = factorial(n-r);
        int bio = nfac / (rfac * nmrfac);
        return bio;
    }

    public static void main(String args[]){
       System.out.println(binomial(5, 2)) ;

    }
}
