public class App {
    public static void main(String[] args) throws Exception {
        DoubleLinkedList doubleList = new DoubleLinkedList();
        doubleList.printForward();
        doubleList.add(5);
        doubleList.add(6);
        doubleList.add(7);
        doubleList.add(8);
        doubleList.add(9);
        doubleList.printForward();
        System.out.println("============");
        doubleList.printBackward();
        System.out.println("============");
        doubleList.remove(7);
        doubleList.printForward();
        System.out.println("============");
        doubleList.printBackward();
    }
}
