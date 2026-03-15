class Decimaltobinary{
    public static void main(String args[]){
        System.out.println("please enter the decimal number");
        int n=20;
        int answer=0;
        int power=1;
        int rem;  //power will be in  form   10^0
        while(n>0){
            rem=n%2;
            n=n/2;
            answer=answer+(rem*power);
            power=power*10;

        }
        System.out.println("output is or binary converted number is:");
        System.out.println(answer)
;        

    }
}