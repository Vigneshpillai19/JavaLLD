package juspay;

/* IMPORTANT: Multiple classes and nested static classes are supported */


//  * uncomment this if you want to read input.
//imports for BufferedReader
import java.io.BufferedReader;
import java.io.InputStreamReader;

//import for Scanner and other utility classes
import java.util.*;


// Warning: Printing unwanted or ill-formatted data to output will cause the test cases to fail

class Node {
    String name;
    int locked_by;

    int number_of_descendants_locked;
    int totalThreadRequest;

    public Node(String name, int locked_by)
    {
        this.name = name;
        this.locked_by = locked_by;
        this.number_of_descendants_locked = 0;
        this.totalThreadRequest = 0;
    }
}

class TestClass {
    private static boolean checkDescendantsLocked(Node[] nodes, int loc, int degree){
        if(loc>=nodes.length){
            return false;
        }

        Node node = nodes[loc];

        if(node.locked_by != -1){
            return true;
        }

        for(int i=1; i<=degree; i++){
            if(checkDescendantsLocked(nodes, (loc*degree)+i, degree)){
                return true;
            }
        }

        return false;
    }

    private static boolean checkAncestorsLocked(Node[] nodes, int loc, int degree){
        if(loc<0){
            return false;
        }

        int threadRequestCount = nodes[loc].totalThreadRequest;
        nodes[loc].number_of_descendants_locked++;

        if(nodes[loc].locked_by != -1 /*&& threadRequestCount == nodes[loc].totalThreadRequest*/){
            nodes[loc].number_of_descendants_locked--;
            return true;
        }

        boolean ans = checkAncestorsLocked(nodes, (loc-1)/degree, degree);
        if(ans){
            nodes[loc].number_of_descendants_locked--;
        }
        return ans;
    }

    private static boolean checkSelfLock(Node[] nodes, int loc){
        return nodes[loc].locked_by != -1;
    }

    private static boolean lockNode(Node[] nodes, int loc, int user_id, int degree){
        // Already Node is locked
        // nodes[loc].totalThreadRequest += 1;
        int num = ++nodes[loc].totalThreadRequest;

        if(nodes[loc].totalThreadRequest > 1){
            nodes[loc].totalThreadRequest -= 1;
            return false;
        }


        if(nodes[loc].locked_by != -1){
            nodes[loc].totalThreadRequest -= 1;
            nodes[loc].locked_by = -1;
            return false;
        }


        // To avoid Race Condition
        if(nodes[loc].number_of_descendants_locked > 0){
            nodes[loc].totalThreadRequest -= 1;
            return false;
        }

        if(num == nodes[loc].totalThreadRequest){
            nodes[loc].locked_by = user_id;
        }else{
            nodes[loc].totalThreadRequest -= 1;
            return false;
        }


        // Ancestor is Locked
        if(checkAncestorsLocked(nodes, (loc-1)/degree, degree)){
            nodes[loc].locked_by = -1;
            return false;
        }

        nodes[loc].locked_by = user_id;
        nodes[loc].totalThreadRequest -= 1;

        return true;
    }

    private static boolean unLockNode(Node[] nodes, int loc, int user_id, int degree){
        if(nodes[loc].locked_by == user_id){
            nodes[loc].locked_by = -1;
            return true;
        }

        // Decreasing the Descendant count of ancestors
        int parentLoc = (loc-1)/degree;
        while(parentLoc>=0){
            nodes[parentLoc].number_of_descendants_locked--;
            parentLoc = (parentLoc-1)/degree;
        }

        return false;
    }

    private static boolean upgradeLock(Node[] nodes, int loc, int user_id, int degree){
        // Check if ancestor is locked
        if(checkAncestorsLocked(nodes, loc, degree)){
            return false;
        }


        // Checking if descendants are locked
        if(nodes[loc].number_of_descendants_locked == 0){
            return false;
        }

        // Already locked
        if(checkSelfLock(nodes, loc)){
            return false;
        }

        // check if descendant locked by different user
        if(lockedByDifferentUser(nodes, loc, user_id, degree)){
            return false;
        }

        // Function to unlock descendants
        unLockDescendant(nodes, loc, degree);
        int curr_desc_count = nodes[loc].number_of_descendants_locked;

        // Decreasing the Descendant count of ancestors
        int parentLoc = (loc-1)/degree;
        while(parentLoc>=0){
            int parent_count = nodes[parentLoc].number_of_descendants_locked;
            nodes[parentLoc].number_of_descendants_locked=parent_count-curr_desc_count+1;
            parentLoc = (parentLoc-1)/degree;
        }

        // Locking the Node
        nodes[loc].locked_by = user_id;
        nodes[loc].number_of_descendants_locked=0;
        return true;
    }

    private static boolean lockedByDifferentUser(Node[] nodes, int loc, int user_id, int degree){
        if(loc>=nodes.length){
            return false;
        }

        if(nodes[loc].locked_by == user_id){
            return false;
        }

        if(nodes[loc].locked_by != -1){
            return true;
        }

        for(int i=1; i<=degree; i++){
            if(lockedByDifferentUser(nodes, (loc*degree)+i, user_id, degree)){
                return true;
            }
        }
        return false;
    }

    private static void unLockDescendant(Node[] nodes, int loc, int degree){
        if(loc>=nodes.length){
            return;
        }

        if(nodes[loc].locked_by != -1){
            nodes[loc].locked_by = -1;
            return;
        }

        for(int i=1; i<=degree; i++){
            unLockDescendant(nodes, (loc*degree)+i, degree);
        }

        nodes[loc].number_of_descendants_locked=0;
    }

    public static void main(String args[]) throws Exception {
        /* Sample code to perform I/O:
         * Use either of these methods for input

        //BufferedReader
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String name = br.readLine();                // Reading input from STDIN
        System.out.println("Hi, " + name + ".");    // Writing output to STDOUT

        //Scanner
        Scanner s = new Scanner(System.in);
        String name = s.nextLine();                 // Reading input from STDIN
        System.out.println("Hi, " + name + ".");    // Writing output to STDOUT

        */

        // Write your code here

        // Rules => []
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int number_of_nodes = Integer.parseInt(br.readLine());
        int degree = Integer.parseInt(br.readLine());
        int number_of_queries = Integer.parseInt(br.readLine());

        Map<String, Integer> node_location = new HashMap<>();
        Node[] nodes = new Node[number_of_nodes];

        // Node Input
        for(int i=0; i<number_of_nodes; i++){
            // Reading node value
            String inp = br.readLine().trim();

            Node node = new Node(inp, -1);
            nodes[i] = node;
            node_location.put(inp, i);
        }

        // Q Queries
        for(int i=0; i<number_of_queries; i++){
            String[] input_arr = br.readLine().split(" ");
            int operationType = Integer.parseInt(input_arr[0]);
            String nodeName = input_arr[1];
            int user_id = Integer.parseInt(input_arr[2]);


            if(operationType == 1){
                int node_loc = node_location.get(nodeName);
                System.out.println(lockNode(nodes, node_loc, user_id, degree));
            }else if (operationType == 2){
                int node_loc = node_location.get(nodeName);
                System.out.println(unLockNode(nodes, node_loc, user_id, degree));
            }else {
                int node_loc = node_location.get(nodeName);
                System.out.println(upgradeLock(nodes, node_loc, user_id, degree));
            }
        }

    }
}