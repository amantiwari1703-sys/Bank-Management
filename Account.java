import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class Account {

    String name;
    float balance = 500.00f;


    public void Account(String name) {
        this.name = name;


    }

    public void DepositMoney() {
        System.out.println("Enter your deposit amount");
     Scanner ac=new Scanner(System.in);
     float money= ac.nextFloat();
        if (this.balance>0 && money > 0 ){
            this.balance = this.balance + money;
            this.addDataInFile(this.name,this.balance);
            System.out.println("Now your current balance: "+this.balance);
            System.out.println("I deposit money: "+money);
        }else{
            System.out.println("you can't deposit money");
        }
    }

    public void withdraw(){
        System.out.println("Enter your withdraw amount");
    Scanner tc=new Scanner(System.in);
    Float amount= tc.nextFloat();
if (amount <= 0 ){
    System.out.println("You Enter correct amount");
    return;
}
        else if(amount < this.balance){
   this.balance = this.balance-amount;
    this.addDataInFile(this.name,this.balance);
   System.out.println("current:"+this.balance);
    System.out.println("withdraw amount: "+amount);
}else{
    System.out.println("You can't able to withdraw money from account because there is no enough balance");
}

    }
    public void checkbalance() {

        Scanner sc = new Scanner(System.in);
        String flag = sc.nextLine();
        if (this.balance > 0 && flag.equals("yes")  ){



        System.out.println("Your current balance is : "+this.balance);


        }else {
return;
        }

    }
//    Display Method
   void display(){
   Scanner ae=new Scanner(System.in);
   String name= ae.nextLine();
   if(name.equals("Rajeev")){
       System.out.println("name="+balance);
   }else{
       System.out.println("do not show name and balance");
   }
    }
    public void condition(){

    Scanner uc=new Scanner(System.in);
    int choice=uc.nextInt();
    switch(choice){
        case 1:
            System.out.println("create account");
        case 2:
            System.out.println("deposit amount");
        case 3:
            System.out.println("check balance");
        case 4:
            System.out.println("withdraw amount");
    }


    }
   public void arr(){
        int ar[]={1,2,3,4};
       System.out.println(ar[0]);
   }
   public void addDataInFile(String name ,float balance){
       try {
           FileWriter myWriter;
           myWriter = new FileWriter("filename.txt");
           myWriter.write("ACCOUNT HOLDER NAME :"+name + " || "+"YOUR CURRENT BALANCE :"+balance);
           myWriter.close();  // must close manually
           System.out.println("Successfully wrote to the file.");
       } catch (IOException e) {
           System.out.println("An error occurred.");
           e.printStackTrace();
       }
   }


    public static void main (String[] args){

      Account account= new Account();
        account.Account("Rajeev kumar");








     Scanner sc = new Scanner(System.in);
while(true){
    System.out.println("Enter Your Query: ");
    System.out.println("For deposit : d");
    System.out.println("For withdraw : w");
    System.out.println("For check balance : c");
    System.out.println("For display : i");
    System.out.println("for condition:o");
    System.out.println("for arr: a");
    System.out.println("for exit:e");
    String flag = sc.nextLine();


    if(flag.equals("d") ){

        account.DepositMoney();
    } else if (flag.equals("w")) {
        account.withdraw();

    } else if (flag.equals("c")) {

        account.checkbalance();


    } else if (flag.equals("i")) {
        account.display();


    } else if (flag.equals("o")) {
        account.condition();


    } else if (flag.equals("a")) {
        account.arr();
    }else {

        break;

    }
}






        }

        }


