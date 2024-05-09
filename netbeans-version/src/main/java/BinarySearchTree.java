public class SearchEngine {

    public static class WordFrequency {
        private String word;
        private int frequency;

        public WordFrequency(String word, int frequency) {
            this.word = word;
            this.frequency = frequency;
        }

        public String getWord() {
            return word;
        }

        public void setWord(String word) {
            this.word = word;
        }

        public int getFrequency() {
            return frequency;
        }

        public void setFrequency(int frequency) {
            this.frequency = frequency;
        }
    }

    public interface Visitor<T> {
        void visit(T data);
    }

    public static class BinarySearchTree<T extends Comparable<T>> {
        private Node<T> root;
        private Comparator<T> comparator;

        public BinarySearchTree() {
            this(null);
        }

        public BinarySearchTree(Comparator<T> comparator) {
            this.root = null;
            this.comparator = comparator != null ? comparator : new Comparator<T>() {
                @Override
                public int compare(T o1, T o2) {
                    return o1.compareTo(o2);
                }
            };
        }

        public void insert(T data) {
            root = insert(root, data);
        }

        private Node<T> insert(Node<T> node, T data) {
            if (node == null) {
                return new Node<>(data);
            }

            int cmp = comparator.compare(data, node.data);
            if (cmp < 0) {
                node.left = insert(node.left, data);
            } else if (cmp > 0) {
                node.right = insert(node.right, data);
            }

            return node;
        }

        public boolean search(T data) {
            return search(root, data);
        }

        private boolean search(Node<T> node, T data) {
            if (node == null) {
                return false;
            }

            int cmp = comparator.compare(data, node.data);
            if (cmp < 0) {
                return search(node.left, data);
            } else if (cmp > 0) {
                return search(node.right, data);
            } else {
                return true;
            }
        }

        public void postOrderTraversal(Visitor<T> visitor) {
            postOrderTraversal(root, visitor);
        }

        private void postOrderTraversal(Node<T> node, Visitor<T> visitor) {
            if (node != null) {
                postOrderTraversal(node.left, visitor);
                postOrderTraversal(node.right, visitor);
                visitor.visit(node.data);
            }
        }

        public void preOrderTraversal(Visitor<T> visitor) {
            preOrderTraversal(root, visitor);
        }

        private void preOrderTraversal(Node<T> node, Visitor<T> visitor) {
            if (node != null) {
                visitor.visit(node.data);
                preOrderTraversal(node.left, visitor);
                preOrderTraversal(node.right, visitor);
            }
        }

        public void inOrderTraversal(Visitor<T> visitor) {
            inOrderTraversal(root, visitor);
        }

        private void inOrderTraversal(Node<T> node, Visitor<T> visitor) {
            if (node != null) {
                inOrderTraversal(node.left, visitor);
                visitor.visit(node.data);
                inOrderTraversal(node.right, visitor);
            }
        }

        private static class Node<T> {
            private T data;
            private Node<