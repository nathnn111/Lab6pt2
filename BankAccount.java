
/**
 * Write a description of class BankAccount here.
 *
 * @author Nathan Ocampo, nocampo005@student.sdccd.edu
 * @version 1.0
 * tracks balance, deposits, withdrawals, interest, monthlyIntRate
 */
public class BankAccount { //instance variables
    private double balance; // updated from deposit, withdrawals, int,
    private double deposit; // tracks total amt deposited
    private double withdraw; // tracks total amt withdrawn
    private double interest; // tracks total int
    private double monthlyIntRate; // tracks monthly int rate 12 months
    
    /**
     * defualt no-arg constructor
     * sets monthlyIntRate to 0.044/12 all others r 0
     */
    public BankAccount(){
        this.monthlyIntRate = 0.044 / 12.0;
        this.balance = 0.0;
        this.deposit = 0.0;
        this.withdraw = 0.0;
        this.interest = 0.0;
    }
    
    /**
     * overloaded constructor using int for starting balance
     * converts apr to monthly rate / by 100 then by 12
     * @param inBalance int - starting balance (primative)
     * @param intRate double - ann int rate in % (primative)
     */
    public BankAccount(int inBalance, double intRate){ 
        this.balance = inBalance;
        this.monthlyIntRate = (intRate / 100.0) / 12.0;
        this.deposit = 0.0;
        this.withdraw = 0.0;
        this.interest = 0.0;
    }

    /**
     * overloaded constructor using double for starting balance,
     * converts ann int rate to monthly
     * @param inBalance double - starting balance (primative)
     * @param intRate double - ann int rate in % (primative)
     */
    public BankAccount(double inBalance, double intRate) {
        this.balance = inBalance;
        this.monthlyIntRate = (intRate / 100.0) / 12.0;
        this.deposit = 0.0;
        this.withdraw = 0.0;
        this.interest = 0.0;
    }
    //methods
    /**
     * makeDeposit - adds amt to both balance and total deposits
     * @param add double - amount to deposit (primitive)
     */
    public void makeDeposit(double add) {
        if (add > 0) {
            balance += add;
            deposit += add;
        }
    }

    /**
     * makeDeposit - overloaded ver for int input
     * @param add int - amount to deposit (primitive)
     */
    public void makeDeposit(int add) {
        makeDeposit((double) add);
    }

    /**
     * makeWithdraw - subtracts given amt from balance and adds to total withdrawals
     * @param sub double - amount to withdraw (primitive)
     */
    public void makeWithdraw(double sub) {
        if (sub > 0) {
            balance -= sub;
            withdraw += sub;
        }
    }

    /**
     * makeWithdraw - overloaded version for int input
     * @param sub int - amount to withdraw (primitve)
     */
    public void makeWithdraw(int sub) {
        makeWithdraw((double) sub);
    }

    /**
     * calcInterest - calc monthly int if balance > 0
     * adds result to balance n total int
     * does not apply to int and negative balance
     */
    public void calcInterest() {
        if (balance > 0) {
            double monthlyInterest = balance * monthlyIntRate;
            balance += monthlyInterest;
            interest += monthlyInterest;
        }
    }
    //getters
    public double getBalance() { return balance; }
    public double getDeposit() { return deposit; }
    public double getWithdraw() { return withdraw; }
    public double getInterest() { return interest; }
}
