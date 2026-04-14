package ch3_CollectionAndStack;
import java.util.Stack;
public class StackEx3 {

        public static void main(String[] args) {

            Stack<Integer> s1=new Stack<>();
            System.out.println("output 1");
            s1.push(10);
            s1.push(20);
            s1.push(30);
            int top=s1.peek();
            System.out.println("The top element is "+top);
            int out=s1.pop();
            System.out.println("The removed element is "+out);
            s1.push(40);
            System.out.println(s1);
            System.out.println(s1.size());
            s1.pop();
            s1.pop();
            s1.pop();
            System.out.println(s1.isEmpty());
            System.out.println("////////////////////////");
            System.out.println("output 2");
            Stack<Integer> s2=new Stack<>();
            s2.push(10);
            s2.push(20);
            s2.push(30);
            s2.push(40);
            s2.push(50);
            s2.push(60);



            int to =s2.peek();
            System.out.println("The top element is: "+to);
            s2.pop();
            s2.push(50);
            int ou =s2.pop();
            System.out.println("The removed element is: "+ou);
            System.out.println("The Elements of array s2 is: " + s2);
            System.out.println("The Size of S2 is: " + s2.size());
            s2.pop();
            s2.pop();
            s2.pop();
            System.out.println("isEmpty?: " + s2.isEmpty());
        }
    }


