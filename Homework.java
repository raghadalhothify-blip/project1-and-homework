public class Homework {
    public static int[] removeRandomElement(int[] arr) {
        if (arr.length == 0) return arr;
        int randomIndex = (int) (Math.random() * arr.length);
        int[] newArr = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i == randomIndex) continue;
            newArr[j++] = arr[i];
        }
        return newArr;
        //حل السؤال رقم 2
    }
    public static void reverseArray(int[] arr) {
        int start = 0, end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
            //حل السؤال رقم 4
        }
        public Node rotateRight(Node head, int k) {
            if (head == null || k == 0) return head;
            Node curr = head;
            int len = 1;
            while (curr.next != null) {
                curr = curr.next;
                len++;
            }
            curr.next = head; // جعلها دائرية مؤقتاً
            k = k % len;
            for (int i = 0; i < len - k; i++) curr = curr.next;
            head = curr.next;
            curr.next = null;
            return head;
            //حل السؤال رقم 6
        }
        public int findIndex(int value) {
            Node temp = head;
            int index = 0;
            while (temp != null) {
                if (temp.data == value) return index;
                temp = temp.next;
                index++;
            }
            return -1; // إذا لم توجد القيمة
            //حل السؤال رقم 8
        }
        public void removeDuplicates() {
            Node ptr1 = head, ptr2;
            while (ptr1 != null && ptr1.next != null) {
                ptr2 = ptr1.next;
                while (ptr2 != null) {
                    if (ptr1.data == ptr2.data) {
                        Node next = ptr2.next;
                        if (next != null) next.prev = ptr2.prev;
                        ptr2.prev.next = next;
                    }
                    ptr2 = ptr2.next;
                }
                ptr1 = ptr1.next;
            }
            //حل السؤال رقم 10
        }
        public boolean searchDLL(int key) {
            Node temp = head;
            while (temp != null) {
                if (temp.data == key) return true;
                temp = temp.next;
            }
            return false;
            //حل السؤال رقم 12
        }
        public void deleteNodeAtPos(int pos) {
            if (head == null) return;
            Node curr = head, prev = null;
            for (int i = 0; i < pos; i++) {
                prev = curr;
                curr = curr.next;
            }
            if (curr == head && curr.next == head) head = null;
            else if (curr == head) {
                Node last = head;
                while (last.next != head) last = last.next;
                head = head.next;
                last.next = head;
            } else prev.next = curr.next;
            //حل السؤال رقم14
        }
        public void splitCircularList() {
            if (head == null) return;
            Node slow = head, fast = head;
            while (fast.next != head && fast.next.next != head) {
                fast = fast.next.next;
                slow = slow.next;
            }
            Node head1 = head;
            Node head2 = slow.next;
            if (fast.next.next == head) fast.next.next = head2;
            else fast.next = head2;
            slow.next = head1;
            //حل السؤال رقم 16
        }
        
}
