public class OOPS {
    public static void main(String args[]) {
        // Demonstrate Pen class
        Pen p1 = new Pen(); // created a pen object called p1
        p1.setColor("Blue");
        System.out.println(p1.color);
        p1.setTip(5);
        System.out.println(p1.tip);
        // p1.setColor("Yellow");
        p1.color = "Yellow";
        System.out.println(p1.color);

        // Demonstrate BankAccount class
        BankAccount myAcc = new BankAccount();
        myAcc.username = "shradhakhapra";
        myAcc.setPassword("abcdefghi");

        System.out.println("Username: " + myAcc.username);
        // Can't print password directly because it's private

        // Demonstrate Student class
        Student s1 = new Student();
        s1.name = "Summit";
        s1.age = 20;
        s1.calcPercentage(90, 80, 70);
        System.out.println("Student Name: " + s1.name);
        System.out.println("Student Age: " + s1.age);
        System.out.println("Student Percentage: " + s1.percentage);
    }
}

// Pen class with color and tip
class Pen {
    String color;
    int tip;

    void setColor(String newColor) {
        color = newColor;
    }

    void setTip(int newTip) {
        tip = newTip;
    }
}

// BankAccount class with encapsulation for password
class BankAccount {
    public String username;
    private String password;

    public void setPassword(String pwd) {
        password = pwd;
    }
}

// Student class with fields and method
class Student {
    String name;
    int age;
    float percentage; // e.g., cgpa

    void calcPercentage(int phy, int chem, int math) {
        percentage = (phy + chem + math) / 3f;
    }
}