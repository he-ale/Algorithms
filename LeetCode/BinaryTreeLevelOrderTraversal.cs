using System;
using System.Collections.Generic;

public class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;
    public TreeNode(int val=0, TreeNode left=null, TreeNode right=null) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
public class Solution {
    public IList<IList<int>> LevelOrder(TreeNode root) {
        IList<IList<int>> result= new List<IList<int>>();
        if (root == null)
        {
            return result;
        }
        Queue<TreeNode> queue= new Queue<TreeNode>();
        queue.Enqueue(root);
        while (queue.Count > 0)
        {
            int range= queue.Count;
            List<int> current= new List<int>();
            for (int i = 0; i < range; i++)
            {
                TreeNode aux= queue.Dequeue();
                current.Add(aux.val);
                if (aux.left != null)
                {
                    queue.Enqueue(aux.left);
                }
                if (aux.right != null)
                {
                    queue.Enqueue(aux.right);
                }
            }
            result.Add(current);
        }
        return result;
    }
}