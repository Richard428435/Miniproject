package miniproject;

import java.util.Random;
import java.util.Scanner;

class BankAccount {

    private static long accountCounter = 1000000000L;

    private String accountHolderName;
    private long accountNumber;
    private double balance;
    private String mobileNumber;
    private String address;
    private int pin;
    private boolean pinCreated = false;

    BankAccount(String name, String address, String mobile, double balance) {
        this.accountHolderName = name;
        this.address = address;
        this.mobileNumber = mobile;
        this.balance = balance;
        this.accountNumber = ++accountCounter;

        sendActivationSMS();
    }

    private void sendActivationSMS() {
        System.out.println("\n📩 SMS SENT to " + mobileNumber);
        System.out.println("Account " + accountNumber + " created successfully.");
        System.out.println("Activated within 24 hours.\n");
    }

    private int generateOTP() {
        return 1000 + new Random().nextInt(9000);
    }

    long getAccountNumber() {
        return accountNumber;
    }

    // ✅ DEPOSIT (Acc No → Amount → PIN)
    void deposit(Scanner input) {

        System.out.print("Enter Account Number: ");
        long accNo = input.nextLong();

        if (accNo != accountNumber) {
            System.out.println("❌ Invalid Account Number.");
            return;
        }

        System.out.print("Enter Deposit Amount: ");
        double amount = input.nextDouble();

        if (!pinCreated) {
            int otp = generateOTP();
            System.out.println("📩 OTP SENT to registered mobile number"+ mobileNumber +"four digit otp is:"+otp);

            System.out.print("Enter OTP: ");
            if (input.nextInt() != otp) {
                System.out.println("❌ Incorrect OTP.");
                return;
            }

            System.out.print("Set 4-digit PIN: ");
            int newPin = input.nextInt();

            System.out.print("Confirm 4-digit PIN: ");
            int confirmPin = input.nextInt();

            if (newPin != confirmPin) {
                System.out.println("❌ PIN mismatch.");
                return;
            }

            pin = newPin;
            pinCreated = true;
            System.out.println("✅ PIN created successfully!");
        } else {
            System.out.print("Enter PIN: ");
            if (input.nextInt() != pin) {
                System.out.println("❌ Incorrect PIN.");
                return;
            }
        }

        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Deposit successful!");
        } else {
            System.out.println("❌ Invalid deposit amount.");
        }
    }

    void checkBalance(Scanner input) {
        System.out.print("Enter Account Number: ");
        long accNo = input.nextLong();

        System.out.print("Enter PIN: ");
        int enteredPin = input.nextInt();

        if (accNo == accountNumber && pinCreated && enteredPin == pin) {
            System.out.println("💰 Balance: ₹" + balance);
        } else {
            System.out.println("❌ Authentication failed.");
        }
    }

    void accountSummary(Scanner input) {
        System.out.print("Enter Account Number: ");
        long accNo = input.nextLong();

        System.out.print("Enter PIN: ");
        int enteredPin = input.nextInt();

        if (accNo == accountNumber && pinCreated && enteredPin == pin) {
            System.out.println("\n----- ACCOUNT SUMMARY -----");
            System.out.println("Account Holder : " + accountHolderName);
            System.out.println("Account Number : " + accountNumber);
            System.out.println("Mobile Number  : " + mobileNumber);
            System.out.println("Address        : " + address);
            System.out.println("Balance        : ₹" + balance);
            System.out.println("----------------------------");
        } else {
            System.out.println("❌ Authentication failed.");
        }
    }


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        BankAccount account = null;
        int choice;

        do {
            System.out.println("\n===== BANK ACCOUNT MINI SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Account Summary");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    input.nextLine();
                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Address: ");
                    String address = input.nextLine();

                    System.out.print("Enter Mobile Number: ");
                    String mobile = input.next();

                    System.out.print("Enter Initial Balance: ");
                    double balance = input.nextDouble();

                    account = new BankAccount(name, address, mobile, balance);
                    System.out.println("🎉 Account Created!");
                    System.out.println("Account Number: " + account.getAccountNumber());
                    break;

                case 2:
                    if (account != null) account.deposit(input);
                    else System.out.println("⚠ Create account first.");
                    break;

                case 3:
                    if (account != null) account.checkBalance(input);
                    else System.out.println("⚠ Create account first.");
                    break;

                case 4:
                    if (account != null) account.accountSummary(input);
                    else System.out.println("⚠ Create account first.");
                    break;

                case 5:
                    System.out.println("🙏 Thank you!");
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }

        } while (choice != 5);

        input.close();
    }
}
