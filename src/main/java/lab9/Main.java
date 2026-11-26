package lab9;

public class Main {
    public static void main(String[] args){
        Account myAccount = new Account("Marion Gay", 100, "PL19216820102552552550");

        try{
            myAccount.transfer(750);
        } catch (NotEnoughMoneyException e){
            System.out.println("Custom Exception Caught: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e){
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }finally {
            System.out.println("Current account balance: " + myAccount.getBalance() );
        }
    }


}
