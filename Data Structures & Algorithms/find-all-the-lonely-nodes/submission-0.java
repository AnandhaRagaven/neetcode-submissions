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
    public List<Integer> getLonelyNodes(TreeNode root) {
       List<Integer> lonely = new ArrayList<>();
       collector(root, lonely);
       return lonely;
    } 


    private void collector(TreeNode node , List<Integer> list ){

        if (node == null) return;

        if(node.left != null && node.right == null){
            list.add(node.left.val);
        }

        else if(node.right != null && node.left == null){
            list.add(node.right.val);
        }

        collector(node.left,list);
        collector(node.right, list);



    }
}
