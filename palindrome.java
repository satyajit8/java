class Palindrome
{
    public static void main(String[] args) {
        System.out.println("enter a no:");
        int n= 12;
        int p , s =0, r;
        p=n;
        do
        {
            
            r= n%10;
            s=s*10+r;
            n=n/10;

    }while (n>0);
    if(s==p)
        System.out.println("palindrome");
    
    else
    System.out.println("not");
    
}
}
