class DoubleLinkedList {
    private class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;

    public void add(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void remove(int value) {
        if (head == null) {
            System.out.println("La lista está vacía");
            return;
        }

        Node current = head;
        while (current != null && current.data != value) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("No se encontró el valor " + value);
            return;
        }

        if (current == head) {
            head = head.next;
            if (head != null) {
                head.prev = null;
            } else {
                tail = null;
            }
        } else {
            current.prev.next = current.next;
            if (current.next != null) {
                current.next.prev = current.prev;
            } else {
                tail = current.prev;
            }
        }

        System.out.println("Se eliminó el valor " + value);
    }

    public static void main(String[] args) {
        DoubleLinkedList lista = new DoubleLinkedList();
        lista.add(10);
        lista.add(20);
        lista.add(30);
        lista.add(40);
        lista.add(50);

        System.out.println("Lista antes de eliminar:");
        lista.printList();

        lista.remove(10);
        lista.remove(30);
        lista.remove(50);
        lista.remove(100);

        System.out.println("\nLista después de eliminar:");
        lista.printList();
    }
}
