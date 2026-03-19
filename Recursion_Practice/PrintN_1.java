public class PrintN_1 {
    public static void main(String[] args) {
        recurse(5);
    }
    static int recurse(int n){

        if(n==0){
            return 0;
        }

        System.out.println(n);

        return recurse(n-1);
    }
}
