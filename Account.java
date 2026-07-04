package Inheritance.java;

public class Account {
        long AccountNumber;
        String Name;
        String Email;
        String Address;
        double Balance;
        long PhoneNumber;

        public Account(long setAccountNumber, String setName, String setEmail, String setAddress, double setBalance, long setPhoneNumber)

    {
        this.AccountNumber = AccountNumber;
        this.Name = Name;
        this.Email = Email;
        this.Address = Address;
        this.Balance = Balance;
        this.PhoneNumber = PhoneNumber;
    }
    //get method
    public long getAccountNumber(){
        return AccountNumber;
    }
    public String getName(){
        return Name;
    }
    public String getEmail(){
            return Email;
    }
    public String getAddress(){
            return Address;
    }
    public double getBalance(){
            return Balance;
    }
    public long getPhoneNumber(){
            return PhoneNumber;
    }
    //set method
    public void setAccountNumber(long AccountNumber) {
        this.AccountNumber = AccountNumber;
    }
    public void setName(String name) {
        this.Name = Name;
    }
    public void setEmail(String Email) {
        this.Email = Email;
    }
    public void setAddress(String Address) {
        this.Address = Address;
    }
    public void setBalance(double  Balance) {
        this.Balance = Balance;
    }
    public void setPhoneNumber(long PhoneNumber) {
        this.PhoneNumber = PhoneNumber;
    }

}
//Saving class
class SavingsAccount extends Account {

        public SavingsAccount(long AccountNumber, String Name, String email,String Address,
                               double Balance, long PhoneNumber) {
            super(AccountNumber, Name, email,Address, Balance, PhoneNumber);
        }

        public void deposit(double amount) {
            setBalance(getBalance() + amount);
            System.out.println("Deposited : " + amount);
        }

        public void withdraw(double amount) {
            if (amount <= getBalance()) {
                setBalance(getBalance() - amount);
                System.out.println("Withdrawn : " + amount);
            } else {
                System.out.println("Insufficient Balance");
            }
        }

        public void fixedDeposit() {
            System.out.println("Fixed Deposit Created");
        }

        public void liquidate() {
            System.out.println("FD Liquidated");
        }
    }

// ---------------- Loan Account ----------------

    class LoanAccount extends Account {

        public LoanAccount(long AccountNumber, String Name, String Email, String Address,
                            double Balance, long PhoneNumber) {
            super(AccountNumber, Name, Email , Address, Balance, PhoneNumber);
        }

        public void payEMI() {
            System.out.println("EMI Paid");
        }

        public void topupLoan() {
            System.out.println("Top-up Loan Approved");
        }

        public void repayment() {
            System.out.println("Loan Repaid");
        }
    }

// ---------------- Main Class ----------------

    class Main {

        public static void main(String[] args)
        {

            SavingsAccount s = new SavingsAccount(
                    101444847,
                    "Prince",
                    "nishachoudhary123@gmail.com",
                    "Holawas, Bansur, Kotputli-Behror",
                    50000,
                    707

            );

            System.out.println("Account Holder : " + s.getName());
            System.out.println("Balance : " + s.getBalance());

            s.deposit(10000);
            s.withdraw(5000);

            System.out.println("Updated Balance : " + s.getBalance());

            LoanAccount l = new LoanAccount(
                    20144484,
                    "Aman",
                    "prikumarbnrAgmail.com",
                    "Noida",
                    1000000,
                    636
            );

            l.payEMI();
            l.topupLoan();
            l.repayment();
        }
    }



