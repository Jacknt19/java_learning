public class Main {
    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();
        tree.add(40.0);
        tree.add(20.0);
        tree.add(60.0);
        tree.add(10.0);
        tree.add(30.0);
        tree.add(50.0);
        tree.add(70.0);
        tree.add(25.0);

        System.out.println("Leaves: " + tree.countLeaves()); // 4
        System.out.println("Contains 25.0: " + tree.contains(25.0)); // true
        System.out.println("Contains 40.0: " + tree.contains(40.0)); // true
        System.out.println("Contains 35.0: " + tree.contains(35.0)); // false
    }
}
