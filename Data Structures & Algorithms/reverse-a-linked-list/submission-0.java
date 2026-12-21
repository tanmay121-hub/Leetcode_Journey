/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseList(ListNode head) {
        
        // create a stack
        Stack<ListNode> st = new Stack<>();

        ListNode temp = head;
        // create temp that will iterate over a Listnode
        while(temp != null){
            st.push(temp);
            temp = temp.next;
        }

        // check if the isEMpty condition 
        if(st.isEmpty()){
            return null;
        }

        //create a newNode
        // now point the newNode to Last Node
        ListNode newNode = st.pop();
        
        // assign a newNode to temp
        temp = newNode;



        // craeting a connection in reverse
        while(!st.isEmpty()){
            temp.next=st.pop();
            temp = temp.next;
        }

        temp.next = null;

        return newNode;
    }
}
