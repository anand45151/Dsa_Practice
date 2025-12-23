import java.util.Scanner;

class Stack {
    int[] arr = new int[5];

    int top = 0;
    static int max = 5;

    public void push(int val) {

        if (isfull()) {
            System.out.println("Stack is full");
        } else {
            top++;
            arr[top] = val;
            System.out.println(val + "element added");
        }
    }

    public void pop() {

        if (isempty()) {
            System.out.println("Stack is Empty");

        } else {
            System.out.println(arr[top] + "Element has been deleted ");
            top--;
        }
    }

    public void display() {

        if (isempty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Stack elements are here ");

            for (int i = top; i >= 0; i--) {
                System.out.println(arr[i]);
            }
        }


    }

    public boolean isfull() {
        return top == max - 1;
    }

    public boolean isempty() {

        return top == -1;
    }


}

public class StringPractice {
    public static void main(String[] args) {
        Stack obj = new Stack();
        Scanner sc = new Scanner(System.in);
        int chc = 0;
        int n = 0;

        while (true) {
            System.out.println("****************************************Stack Menu***************************************************");
            System.out.println("Enter 1 for push");
            System.out.println("Enter 2 for pop");
            System.out.println("Enter 3 for show");
            System.out.println("Enter 4 for delete");
            System.out.println("Enter 5 for exit");
            System.out.println("****************************************/**//**//**/***************************************************");
            chc = sc.nextInt();
            switch (chc) {
                case 1:
                    System.out.println("Enter the Number");
                    int num = sc.nextInt();
                    obj.push(num);
                    break;
                case 2:
                    System.out.println("Poped elements ");
                    obj.pop();
                    break;
                case 3:
                    System.out.println("Here the Elements of stack");
                    obj.display();
                    break;
                case 4:
                    System.out.println("Thank you for using the stack");
                    System.out.println("********************** /**//* Have a nice day /**//* **********************");
                    return;
                default:
                    System.out.println("Invali dChoice ");
            }

        }

    }
}
