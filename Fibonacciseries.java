class Fibonacciseries{
    public static void main(String args[]){
        int n1=0;
        int n2=1;
        int size=10;
       
        System.out.print(n1+" "+n2);
         for(int i=2;i<size;i++){
           int  n3=n1+n2;
           System.out.print(i);
           n1=n2;
           n2=n3;
          }



         }
    }
