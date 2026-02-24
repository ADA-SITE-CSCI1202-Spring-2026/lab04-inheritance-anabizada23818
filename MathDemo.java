



public class MathDemo {
    public static int min(int a, int b){
        if(a<b){return a;}
        return b;
    }
    public static int max(int a, int b){
        if(a>b){return a;}
        return b;
    }
    public static int sum(int[] args){
        int n = 0;
        for(int i=0;i<args.length;i++){
            n+=args[i];
        }
        return n;
    }
    public static int factorial(int n){
        int a = 1;
        for(int i=1;i<=n;i++){
            a*=i;
        }
        return a;
    }
    public static float mean(int[] args){
        float s = sum(args);
        return (float)s / args.length;
    }
    
}



