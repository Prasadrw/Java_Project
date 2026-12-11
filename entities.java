
public class entities {
    public static void main(String[] args) {
        Student s1 = new Student("Prasad", 61, "Pune");
        s1.displayDetails();

        Book b1=new Book("the lost world", 15);
        b1.displayBook();

        Account a1=new Account("prasad wani", 30);
        a1.displayAccountdetails();
    }
}

class Student {
        String name;
        int roll_No;
        String address;

        Student(String name, int roll_No, String address) {
            this.name = name;
            this.roll_No = roll_No;
            this.address = address;
        }

        void displayDetails() {
            System.out.println("Student details");
            System.out.println("Name: " + name);
            System.out.println("Roll No: " + roll_No);
            System.out.println("Address: " + address);
            System.out.println("");
        }
    }
    class Book{
        String name;
        int Book_No;

        Book(String name,int Book_No){
            this.name=name;
            this.Book_No=Book_No;
        }
        void displayBook(){
            System.out.println("Book details");
            System.out.println("Name of book : " +name);
            System.out.println("Book number is:" +Book_No);
            System.out.println("");
        }
    }

    class Account{
        String Accountname;
        int balance;


        Account(String Accountname,int balance){
            this.Accountname=Accountname;
            this.balance=balance;
        }

        void displayAccountdetails(){
            System.out.println("Account details");
            System.out.println("Account name is:"+Accountname);
            System.out.println("the total balance in account:"+balance);
        }
    }
    
