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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode ans = new ListNode(1);
        ListNode temp = ans;
       // ListNode temp2 = list2;

        while(list1 !=null && list2!=null){
            if(list1.val<=list2.val){
                // add list1
                ListNode newNode = new ListNode(list1.val);
                temp.next = newNode;
                temp = temp.next;
                list1 = list1.next;                
            }
            else{
                // add temp2
                ListNode newNode = new ListNode(list2.val);
                temp.next = newNode;
                list2 = list2.next;
                temp = temp.next;

            }     
        }
        // if list1 is left
            while(list1!=null){
                ListNode newNode = new ListNode(list1.val);
                temp.next = newNode;
                list1= list1.next;
                temp = temp.next;
            }
            while(list2!=null){
                ListNode newNode = new ListNode(list2.val);
                temp.next = newNode;
                list2= list2.next;
                temp = temp.next;
            }
        return ans.next;
    }
}