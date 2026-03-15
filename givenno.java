 class Number {
    public static void main(String[] args) {
        int n = 82, r, s=0, p, k, t=0;
        System.out.println("first round check");
        while(n>0)
        {
            r= n%10;
            s= s+r;
            n=n/10;

        }System.out.println(s);
        p=s;
        while(p>0){
            k= p%10;
            t=t+k;
            p=p/10;
        }
        if(t==1)
        System.out.println("exact");
        else
        System.out.println("not");
   
    }

}
