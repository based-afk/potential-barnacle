public class Print1_N {
    public static void main(String[] args) {
        int n = 7;
        int start = 1;
        recurse(n, start);

    }
    static int recurse(int n,int start){
        
        if(n<=0) return 0;

        
        System.out.println(start);
        return recurse(n-1, start+1);
    }
    
}