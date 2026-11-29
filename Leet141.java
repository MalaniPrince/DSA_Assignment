public class Leet141 {

    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    public static void main(String[] args) {

        Node first = new Node(3);
        Node second = new Node(2);
        Node third = new Node(0);
        Node fourth = new Node(-4);

        first.next = second;
        second.next = third;
        third.next = fourth;

        fourth.next = second;

        Node slow = first;
        Node fast = first;

        boolean cycle = false;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                cycle = true;
                break;
            }
        }

        System.out.println("Cycle exists: " + cycle);
    }
}