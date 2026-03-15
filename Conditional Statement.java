class Condition{
    int Age=18;
    public static void main(String args[]){
        
        Condition A=new Condition ();
        if(A.Age>=18)
        System.out.print(" you are allowed to vote");
        else{
            System.out.print("you are not allowed to vote");
        }
    }
}