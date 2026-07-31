import java.util.*;

class BTree {
    BNode root;
    int arity;

    BTree(int arity) {
        this.arity = arity;
        root = null;
    }

    void addKey(Object key) {
        if (root == null) {
            BNode newNode = new BNode(arity + 1);
            Keys keys = new Keys(arity);
            int aux = keys.size;
            keys.addKey(key);
            newNode.setData(keys);
            root = newNode;
            return;
        }

        // find a leaf to insert key. The leaf will be referenced by currentNode
        BNode currentNode = root;
        Keys currentKeys = root.getData();
        int index;
        Stack nodes = new Stack();

        while (currentNode.degree() > 0) {
            index = currentKeys.search(key);
            if (index == -1)
                return;
            nodes.push(currentNode);
            currentNode = currentNode.getChild(index);
            currentKeys = currentNode.getData();
        }

        index = currentKeys.search(key);
        if (index == -1)
            return;

        // insert key into currentNode
        int aux = currentKeys.size;
        currentKeys.addKey(key);

        // if a node contains arity number of keys, split the node to two nodes.
        // Repeat the step for its parent and other ancestors if necessary
        while (currentKeys.size == arity) {
            int mid = (arity + 1) / 2 - 1;
            key = currentKeys.keyAt(mid);
            currentKeys.deleteKey(key);

            BNode newNode = new BNode(arity + 1);
            Keys newKeys = new Keys(arity);
            newNode.setData(newKeys);

            // move keys from currentNode to newNode
            for (int i = 0; i < (arity + 1) / 2 - 1; i++) {
                Object tempKey = currentKeys.keyAt(0);
                newKeys.addKey(tempKey);
                currentKeys.deleteKey(tempKey);
            }

            // move children
            if (currentNode.degree() > 0) {
                for (int i = 0; i <= (arity + 1) / 2 - 1; i++) {
                    BNode tempNode = currentNode.getChild(0);
                    newNode.addChild(tempNode);
                    currentNode.deleteChild(0);
                }
            }

            if (currentNode == root) {
                root = new BNode(arity + 1);
                Keys tempKeys = new Keys(arity);
                tempKeys.addKey(key);
                root.setData(tempKeys);
                root.addChild(newNode, 0);
                root.addChild(currentNode, 1);
                return;
            }

            // add key and newNode into parent
            currentNode = (BNode) nodes.peek();
            nodes.pop();
            currentKeys = currentNode.getData();
            index = currentKeys.addKey(key);
            currentNode.addChild(newNode, index);
        }
    }

    boolean searchKey(Object key) {
        if (root == null)
            return false;

        BNode currentNode = root;
        Keys currentKeys = root.getData();
        int index = currentKeys.search(key);

        while (currentNode.degree() > 0) {
            if (index == -1)
                return true;
            currentNode = currentNode.getChild(index);
            currentKeys = currentNode.getData();
            index = currentKeys.search(key);
        }

        if (index != -1)
            return false;
        else
            return true;
    }

    boolean deleteKey(Object key) {
        if (root == null)
            return false;

        BNode currentNode = root;
        Keys currentKeys = root.getData();
        int index = currentKeys.search(key);
        Stack nodes = new Stack();

        // searches for key in the BTree
        while (currentNode.degree() > 0) {
            if (index == -1)
                return true;
            nodes.push(currentNode);
            currentNode = currentNode.getChild(index);
            currentKeys = currentNode.getData();
            index = currentKeys.search(key);
        }

        if (index == -1 && currentNode.degree() > 0) {
            // key is in a non-leaf node
            currentKeys.deleteKey(key);
            index = currentKeys.search(key);
            nodes.push(currentNode);
            Keys tempKeys;

            if (index < currentNode.degree() - 1) {
                // finds inorder successor
                currentNode = currentNode.getChild(index + 1);
                while (currentNode.degree() > 0) {
                    nodes.push(currentNode);
                    currentNode = currentNode.getChild(0);
                }
                tempKeys = currentNode.getData();
                key = tempKeys.keyAt(0);
            } else {
                // finds inorder predecessor
                currentNode = currentNode.getChild(index);
                while (currentNode.degree() > 0) {
                    nodes.push(currentNode);
                    currentNode = currentNode.getChild(currentNode.degree() - 1);
                }
                tempKeys = currentNode.getData();
                key = tempKeys.keyAt(tempKeys.size - 1);
            }
            currentKeys.addKey(key);
            tempKeys.deleteKey(key);
            currentKeys = tempKeys;
        } else {
            if (index == -1)
                currentKeys.deleteKey(key);
            else
                return false; // key is not in BTree
        }

        while (currentNode != root && currentKeys.size < (arity + 1) / 2 - 1) {
            BNode parent = (BNode) nodes.peek();
            nodes.pop();
            Keys parentKeys = parent.getData();

            // find the index of currentNode in the children array of parentNode
            for (int i = 0; i < parent.degree(); i++) {
                if (currentNode == parent.getChild(i)) {
                    index = i;
                    break;
                }
            }

            if (index > 0) {
                // currentNode has left sibling
                BNode leftSibling = parent.getChild(index - 1);
                Keys leftKeys = leftSibling.getData();
                Object tempKey = parentKeys.keyAt(index - 1);
                parentKeys.deleteKey(tempKey);

                if (leftKeys.size >= (arity + 1) / 2) {
                    // right rotation
                    Object movedKey = leftKeys.keyAt(leftKeys.size - 1);
                    leftKeys.deleteKey(movedKey);
                    parentKeys.addKey(movedKey);
                    currentKeys.addKey(tempKey);

                    if (currentNode.degree() > 0) {
                        BNode movedNode = leftSibling.getChild(leftSibling.degree() - 1);
                        leftSibling.removeChild(movedNode);
                        currentNode.addChild(movedNode, 0);
                    }
                    return true;
                } else {
                    // node merge
                    leftKeys.addKey(tempKey);
                    for (int i = 0; i < currentKeys.size; i++) {
                        leftKeys.addKey(currentKeys.keyAt(i));
                        if (currentNode.degree() > 0) {
                            BNode tempNode = currentNode.getChild(i);
                            leftSibling.addChild(tempNode, leftSibling.degree());
                        }
                    }
                    if (currentNode.degree() > 0) {
                        leftSibling.addChild(currentNode.getChild(currentNode.degree() - 1));
                    }
                    parent.deleteChild(index);
                    currentNode = parent;
                    currentKeys = parentKeys;
                    continue;
                }
            } else {
                // currentNode has right sibling
                BNode rightSibling = parent.getChild(index + 1);
                Keys rightKeys = rightSibling.getData();
                Object tempKey = parentKeys.keyAt(index);
                parentKeys.deleteKey(tempKey);

                if (rightKeys.size >= (arity + 1) / 2) {
                    // left rotation
                    Object movedKey = rightKeys.keyAt(0);
                    rightKeys.deleteKey(movedKey);
                    parentKeys.addKey(movedKey);
                    currentKeys.addKey(tempKey);

                    if (currentNode.degree() > 0) {
                        BNode movedNode = rightSibling.getChild(0);
                        rightSibling.removeChild(movedNode);
                        currentNode.addChild(movedNode, currentNode.degree());
                    }
                    return true;
                } else {
                    currentKeys.addKey(tempKey);
                    for (int i = 0; i < rightKeys.size; i++) {
                        currentKeys.addKey(rightKeys.keyAt(i));
                        if (currentNode.degree() > 0) {
                            BNode tempNode = rightSibling.getChild(i);
                            currentNode.addChild(tempNode);
                        }
                    }
                    if (currentNode.degree() > 0) {
                        currentNode.addChild(rightSibling.getChild(rightSibling.degree() - 1));
                    }
                    parent.deleteChild(index + 1);
                    currentNode = parent;
                    currentKeys = parentKeys;
                    continue;
                }
            }
        } // while

        if (currentNode == root) {
            if (root.getData().size == 0) {
                if (root.degree() > 0)
                    root = root.getChild(0);
                else
                    root = null;
            }
        }
        return true;
    }
}