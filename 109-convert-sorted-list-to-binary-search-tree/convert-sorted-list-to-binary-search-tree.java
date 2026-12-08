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
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private TreeNode helper(ArrayList<Integer> l,int low,int high){
        if(low>high) return null;
        int mid = (low+high)/2;
        TreeNode root = new TreeNode(l.get(mid));
        root.left = helper(l,low,mid-1);
        root.right = helper(l,mid+1,high);
        return root;
    }
    public TreeNode sortedListToBST(ListNode head) {
        ListNode temp = head;
        ArrayList<Integer> l = new ArrayList<>();
        while(temp!=null){
            l.add(temp.val);
            temp = temp.next;
        }
        return helper(l,0,l.size()-1);
    }
}