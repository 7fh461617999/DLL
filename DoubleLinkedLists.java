public class DoubleLinkedLists {
    Node head;
    Node tail;

    // 1. Constructor untuk inisialisasi head dan tail menjadi null
    DoubleLinkedLists() {
        head = null;
        tail = null;
    }

    // 2. Method untuk memeriksa apakah list kosong
    boolean isEmpty() {
        return head == null;
    }

    // 3. Method untuk menambah data di awal/depan list
    void addFirst(Student data) {
        Node newNode = new Node(data);  
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    // 4. Method untuk menambah data di akhir/belakang list
    void addLast(Student data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // 5. Method untuk menyisipkan data setelah key (NIM) yang ditentukan
    void insertAfter(String key, Student data) {
        Node temp = head;
        boolean found = false;

        while (temp != null) {
            if (temp.data.nim.equalsIgnoreCase(key)) {
                found = true;
                if (temp == tail) {
                    addLast(data);
                } else {
                    Node newNode = new Node(data);
                    newNode.next = temp.next;
                    newNode.prev = temp;
                    temp.next.prev = newNode;
                    temp.next = newNode;
                }
                return; // Keluar dari method setelah berhasil insert
            }
            temp = temp.next;
        }

        if (!found) {
            System.out.println("Insertion failed. Data (" + key + ") not found!!");
        }
    }

    // 6. Method untuk menampilkan semua isi list
    void print() {
        if (!isEmpty()) {
            Node temp = head;
            while (temp != null) {
                temp.data.print();
                temp = temp.next;
            }
            System.out.println("");
        } else {
            System.out.println("Double linked list is currently empty!!");
        }
    }
    void removeFirst(){
        if(isEmpty()){
            System.out.println("Double linked list is currently empty!!");
        }else if(head == tail){
            head = tail = null;
        }else{
            head = head.next;
            head.prev = null;
        }
    }
    void removeLast() {
    if (isEmpty()) {
        System.out.println("Double linked list is currently empty!!");
    } else if (head.next == null) { 
        head = null;
    } else {
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.prev.next = null;
    }
}
    void remove(int index) {
    if (isEmpty()) {
        System.out.println("Double linked list is currently empty!!");
        return;
    }

    int size = 0;
    Node current = head;
    while (current != null) {
        size++;
        current = current.next;
    }

    if (index < 0 || index >= size) {
        System.out.println("Index out of bounds! Insertion/Removal failed.");
        return;
    }

    if (index == 0) {
        removeFirst();
    } else {
        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        if (temp == tail) {
            removeLast();
        } else {
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
        }
    }
}
// 1. Add an add() function to insert a node at a specific index
    void add(Student item, int index) {
        // Validation for negative index
        if (index < 0) {
            System.out.println("Index cannot be negative!");
            return;
        }

        // If inserting at the beginning
        if (index == 0) {
            addFirst(item);
            return;
        }

        Node temp = head;
        // Traverse to the node right before the target index
        for (int i = 0; i < index - 1; i++) {
            if (temp == null) {
                System.out.println("Index out of bounds!");
                return;
            }
            temp = temp.next;
        }

        // If temp is null, the index exceeds the list's capacity
        if (temp == null) {
            System.out.println("Index out of bounds!");
            return;
        }

        // If inserting exactly after the tail node, use addLast
        if (temp == tail) {
            addLast(item);
        } else {
            // Inserting in the middle of the list
            Node newNode = new Node(item);
            newNode.next = temp.next;
            newNode.prev = temp;
            temp.next.prev = newNode;
            temp.next = newNode;
        }
    }

    // 2. Add a removeAfter() function to delete the node that comes after a specified key
    void removeAfter(String key) {
        if (isEmpty()) {
            System.out.println("Double linked list is empty!");
            return;
        }

        Node temp = head;
        boolean found = false;

        // Search for the node that contains the specified key (NIM)
        while (temp != null) {
            if (temp.data.nim.equalsIgnoreCase(key)) {
                found = true;
                break;
            }
            temp = temp.next;
        }

        if (!found) {
            System.out.println("Data with key (" + key + ") not found!");
            return;
        }

        // Check if there is a node AFTER the target node
        if (temp.next == null) {
            System.out.println("There is no node after (" + key + ") to remove!");
            return;
        }

        Node targetDelete = temp.next;

        // If the node to be deleted is the tail node
        if (targetDelete == tail) {
            removeLast();
        } else {
            // If the node to be deleted is in the middle
            temp.next = targetDelete.next;
            targetDelete.next.prev = temp;
        }
        System.out.println("Successfully removed node after key (" + key + ").");
    }

    // 3a. Retrieve data from the head node
    Student getFirst() {
        if (isEmpty()) {
            System.out.println("List is empty!");
            return null;
        }
        return head.data;
    }

    // 3b. Retrieve data from the tail node
    Student getLast() {
        if (isEmpty()) {
            System.out.println("List is empty!");
            return null;
        }
        return tail.data;
    }

    // 3c. Retrieve data from a node at a specific index
    Student getIndex(int index) {
        if (isEmpty() || index < 0) {
            System.out.println("List is empty or index invalid!");
            return null;
        }

        Node temp = head;
        for (int i = 0; i < index; i++) {
            if (temp == null) {
                System.out.println("Index out of bounds!");
                return null;
            }
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Index out of bounds!");
            return null;
        }
        return temp.data;
    }

    // 4. Add a getSize() method to return the number of data elements in the list
    int getSize() {
        int size = 0;
        Node temp = head;
        while (temp != null) {
            size++;
            temp = temp.next;
        }
        return size;
    }

    // 5. Add an indexOf() method to return the index of a specific data specified by key (nim)
    int indexOf(String key) {
        Node temp = head;
        int index = 0;

        while (temp != null) {
            if (temp.data.nim.equalsIgnoreCase(key)) {
                return index; // Returns the index if data is found
            }
            temp = temp.next;
            index++;
        }
        return -1; // Returns -1 if data is not found in the list
    }
}