public class BinarySearchTreeTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        run("Empty tree", BinarySearchTreeTest::emptyTree);
        run("Single node", BinarySearchTreeTest::singleNode);
        run("Multiple branches", BinarySearchTreeTest::multipleBranches);
        run("Descending values", BinarySearchTreeTest::descending);
        run("Ascending values", BinarySearchTreeTest::ascending);
        run("Duplicate values", BinarySearchTreeTest::duplicates);
        run("Negative and decimal values", BinarySearchTreeTest::negativeDecimals);
        run("Independent trees", BinarySearchTreeTest::independentTrees);
        run("Direct node operations", BinarySearchTreeTest::nodeOperations);
        System.out.println("\nPassed: " + passed + "/" + (passed + failed));
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void run(String name, Runnable test) {
        try {
            test.run();
            passed++;
            System.out.println("PASS: " + name);
        } catch (AssertionError | RuntimeException e) {
            failed++;
            System.out.println("FAIL: " + name + " -- " + e);
        }
    }

    private static void check(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }

    private static void check(boolean expected, boolean actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }

    private static void emptyTree() {
        BinarySearchTree tree = new BinarySearchTree();
        check(0, tree.countLeaves(), "Empty tree leaves");
        check(false, tree.contains(10.0), "Empty tree search");
    }

    private static void singleNode() {
        BinarySearchTree tree = new BinarySearchTree();
        tree.add(10.0);
        check(1, tree.countLeaves(), "Root is a leaf");
        check(true, tree.contains(10.0), "Find root");
        check(false, tree.contains(20.0), "Missing value");
    }

    private static void multipleBranches() {
        BinarySearchTree tree = new BinarySearchTree();
        tree.add(40.0);
        tree.add(20.0);
        tree.add(60.0);
        tree.add(10.0);
        tree.add(30.0);
        tree.add(50.0);
        tree.add(70.0);
        tree.add(25.0);
        check(4, tree.countLeaves(), "Four leaves");
        check(true, tree.contains(25.0), "Deep left-right-left search");
        check(true, tree.contains(40.0), "Find root");
        check(true, tree.contains(70.0), "Find right leaf");
        check(false, tree.contains(35.0), "Missing value inside range");
        check(false, tree.contains(5.0), "Missing value below minimum");
    }

    private static void descending() {
        BinarySearchTree tree = new BinarySearchTree();
        tree.add(90.0);
        tree.add(75.0);
        tree.add(60.0);
        tree.add(45.0);
        check(1, tree.countLeaves(), "Left-only chain");
        check(true, tree.contains(45.0), "Find deepest node");
        check(false, tree.contains(100.0), "Missing right child");
    }

    private static void ascending() {
        BinarySearchTree tree = new BinarySearchTree();
        tree.add(10.0);
        tree.add(20.0);
        tree.add(30.0);
        tree.add(40.0);
        check(1, tree.countLeaves(), "Right-only chain");
        check(true, tree.contains(40.0), "Find deepest node");
        check(false, tree.contains(5.0), "Missing left child");
    }

    private static void duplicates() {
        BinarySearchTree tree = new BinarySearchTree();
        tree.add(10.0);
        tree.add(10.0);
        tree.add(10.0);
        check(1, tree.countLeaves(), "Repeated root");
        check(true, tree.contains(10.0), "Find duplicate value");
        check(false, tree.contains(20.0), "Missing value");
        tree.add(5.0);
        tree.add(15.0);
        tree.add(5.0);
        tree.add(15.0);
        check(2, tree.countLeaves(), "Repeated leaf values");
    }

    private static void negativeDecimals() {
        BinarySearchTree tree = new BinarySearchTree();
        tree.add(0.0);
        tree.add(-10.5);
        tree.add(10.5);
        tree.add(-20.5);
        tree.add(-5.5);
        tree.add(5.5);
        tree.add(7.5);
        check(3, tree.countLeaves(), "Decimal tree leaves");
        check(true, tree.contains(-5.5), "Find negative decimal");
        check(true, tree.contains(7.5), "Find positive decimal");
        check(false, tree.contains(5.6), "Missing decimal");
    }

    private static void independentTrees() {
        BinarySearchTree first = new BinarySearchTree();
        BinarySearchTree second = new BinarySearchTree();
        first.add(42.0);
        second.add(99.0);
        check(false, first.contains(99.0), "First tree is independent");
        check(false, second.contains(42.0), "Second tree is independent");
        check(1, first.countLeaves(), "First tree leaves");
        check(1, second.countLeaves(), "Second tree leaves");
    }

    private static void nodeOperations() {
        BinarySearchTreeNode node = new BinarySearchTreeNode();
        check(0, node.countLeaves(), "Uninitialized node has no stored value");
        check(false, node.contains(5.0), "Uninitialized node search");
        node.add(8.0);
        node.add(3.0);
        node.add(12.0);
        check(2, node.countLeaves(), "Node subtree leaves");
        check(true, node.contains(3.0), "Node subtree search");
        check(false, node.contains(9.0), "Missing node value");
    }
}
