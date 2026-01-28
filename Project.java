public class Project {
    import java.util.Scanner;

    class Node {
        String task;
        Node next;
        Node prev;

        public Node(String task) {
            this.task = task;
            this.next = null;
            this.prev = null;
        }
    }

    class DoublyLinkedList {
        Node head;
        Node tail;

        // إضافة مهمة في النهاية
        public void addTask(String task) {
            Node newNode = new Node(task);

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }

            System.out.println("تمت إضافة المهمة بنجاح ✅");
        }

        // حذف مهمة بالاسم
        public void deleteTask(String task) {
            Node current = head;

            while (current != null) {
                if (current.task.equals(task)) {

                    if (current == head) {
                        head = current.next;
                        if (head != null)
                            head.prev = null;
                    }
                    else if (current == tail) {
                        tail = current.prev;
                        tail.next = null;
                    }
                    else {
                        current.prev.next = current.next;
                        current.next.prev = current.prev;
                    }

                    System.out.println("تم حذف المهمة ✅");
                    return;
                }
                current = current.next;
            }

            System.out.println("المهمة غير موجودة ❌");
        }

        // عرض المهام من البداية للنهاية
        public void displayForward() {
            if (head == null) {
                System.out.println("لا توجد مهام 📭");
                return;
            }

            Node current = head;
            System.out.println("\nالمهام من البداية للنهاية:");
            while (current != null) {
                System.out.println("- " + current.task);
                current = current.next;
            }
        }

        // عرض المهام بالعكس
        public void displayBackward() {
            if (tail == null) {
                System.out.println("لا توجد مهام 📭");
                return;
            }

            Node current = tail;
            System.out.println("\nالمهام من النهاية للبداية:");
            while (current != null) {
                System.out.println("- " + current.task);
                current = current.prev;
            }
        }
    }

    public class DoublyLinkedListProject {

        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);
            DoublyLinkedList list = new DoublyLinkedList();

            int choice;

            do {
                System.out.println("\n===== نظام إدارة المهام =====");
                System.out.println("1. إضافة مهمة");
                System.out.println("2. حذف مهمة");
                System.out.println("3. عرض المهام (من البداية)");
                System.out.println("4. عرض المهام (بالعكس)");
                System.out.println("0. خروج");
                System.out.print("اختر: ");

                choice = input.nextInt();
                input.nextLine(); // تنظيف الإدخال

                switch (choice) {
                    case 1:
                        System.out.print("أدخل اسم المهمة: ");
                        String task = input.nextLine();
                        list.addTask(task);
                        break;

                    case 2:
                        System.out.print("أدخل اسم المهمة للحذف: ");
                        String deleteTask = input.nextLine();
                        list.deleteTask(deleteTask);
                        break;

                    case 3:
                        list.displayForward();
                        break;

                    case 4:
                        list.displayBackward();
                        break;

                    case 0:
                        System.out.println("تم الخروج 👋");
                        break;

                    default:
                        System.out.println("خيار غير صحيح ❌");
                }

            } while (choice != 0);

            input.close();
        }
    }
    // عمل رغد الحذيفي
    //البتول البلطة
    //سارة قوزي
    //لمشروع الخاص بالمجموعة هذي
}
