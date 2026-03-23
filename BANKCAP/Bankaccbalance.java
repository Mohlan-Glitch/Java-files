package BANKCAP;

public class Bankaccbalance extends Loginpage {
       long depositMoney(long deposit){
        accountBalance+=deposit;
        return deposit;
    }
    long withdrawMoney(long withdraw){
        accountBalance-=withdraw;
        return withdraw;
    }
     void getBalance(){
        System.out.print("The balance is:" + accountBalance);
    }
}
