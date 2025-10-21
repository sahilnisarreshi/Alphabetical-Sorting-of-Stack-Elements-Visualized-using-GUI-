import javax.swing.*;
import java.awt.*;
import java.util.Scanner;

class Node {
    String value;
    Node next;

    Node(String value) {
        this.value = value;
        this.next = null;
    }
}

class Stack {
    Node top;
    int size;

    Stack() {
        top = null;
        size = 0;
    }
    void push(String value) {
        Node temp = new Node(value);
        temp.next = top;
        top = temp;
        size++;
    }
    String pop() {
        if (top == null) return null;
        String val = top.value;
        top = top.next;
        size--;
        return val;
    }
    String peek() {
        return top != null ? top.value : null;
    }
    boolean isEmpty() {
        return top == null;
    }
    int getSize() {
        return size;
    }
    String[] toArray() {
        String[] arr = new String[size];
        Node temp = top;
        int i = 0;
        while (temp != null) {
            arr[i++] = temp.value;
            temp = temp.next;
        }
        return arr;
    }
}

// GUI Panel for stacks
class StackPanel extends JPanel {
    Stack stack;
    String name;

    StackPanel(Stack stack, String name) {
        this.stack = stack;
        this.name = name;
        setPreferredSize(new Dimension(150, 300));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString(name, 50, 20);

        String[] elements = stack.toArray();
        int y = 50;
        for (String el : elements) {
            g.setColor(Color.CYAN);
            g.fillRect(20, y, 100, 30);
            g.setColor(Color.BLACK);
            g.drawRect(20, y, 100, 30);
            g.drawString(el, 40, y + 20);
            y += 40;
        }
    }
}

// Main class with GUI
public class CompareGUI extends JFrame {
    Stack stack1 = new Stack();
    Stack stack2 = new Stack();
    Stack stack3 = new Stack();

    StackPanel panel1 = new StackPanel(stack1, "Stack1");
    StackPanel panel2 = new StackPanel(stack2, "Stack2");
    StackPanel panel3 = new StackPanel(stack3, "Stack3");

    public CompareGUI() {
        setTitle("Stack Sorting Visualization");
        setSize(500, 400);
        setLayout(new GridLayout(1, 3));
        add(panel1);
        add(panel2);
        add(panel3);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    void refresh() {
        panel1.repaint();
        panel2.repaint();
        panel3.repaint();
        try {
            Thread.sleep(700); // delay so you can see steps
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Compare strings alphabetically
    static int compare(String a, String b) {
        int n = Math.min(a.length(), b.length());
        for (int i = 0; i < n; i++) {
            if (a.charAt(i) != b.charAt(i)) return a.charAt(i) - b.charAt(i);
        }
        return a.length() - b.length();
    }

    void sortStack() {
        while (!stack1.isEmpty()) {
            String current = stack1.pop();
            refresh();

            while (!stack2.isEmpty() && compare(stack2.peek(), current) > 0) {
                stack3.push(stack2.pop());
                refresh();
            }

            stack2.push(current);
            refresh();

            while (!stack3.isEmpty()) {
                stack2.push(stack3.pop());
                refresh();
            }
        }

        while (!stack2.isEmpty()) {
            stack3.push(stack2.pop());
            refresh();
        }

        while (!stack3.isEmpty()) {
            stack1.push(stack3.pop());
            refresh();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CompareGUI gui = new CompareGUI();

        System.out.print("Enter number of colors: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter color names:");
        for (int i = 0; i < n; i++) {
            String color = sc.nextLine().trim();
            gui.stack1.push(color);
        }

        gui.refresh();
        gui.sortStack();
        sc.close();
    }
}
