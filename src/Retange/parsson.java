package Retange;

public class parsson {

    private String name;
    private int balance;

    public void setName(String name1){
        name = name1;
    }
    public String getName(){
        return name;
    }

    public void setBalance(int deposit) {
        if (deposit>0){
            balance +=deposit;
        }else {
            System.out.println("Error");
        }
    }

    public int getBalance() {
        return balance;
    }

    public void prent(){
        System.out.println(name);
        System.out.println(balance);
    }
}
