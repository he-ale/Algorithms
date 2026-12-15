using System;
using System.Collections.Generic;

public class Solution {
    public bool IsSameTree(TreeNode p, TreeNode q) {
        Queue<TreeNode> qp= new Queue<TreeNode>();
        Queue<TreeNode> qq= new Queue<TreeNode>();
        qp.Enqueue(p);
        qq.Enqueue(q);
        while(qp.Count > 0 && qq.Count > 0)
        {
            p= qp.Dequeue();
            q= qq.Dequeue();
            if (p.val != q.val)
            {
                return false;
            }
            if (p.left != null && q.left != null)
            {
                qp.Enqueue(p.left);
                qq.Enqueue(q.left);
            }else if((p.left == null && q.left != null) || (p.left != null && q.left == null))
            {
                return false;
            }
            if (p.right != null && q.right != null)
            {
                qp.Enqueue(p.right);
                qq.Enqueue(q.right);
            }else if((p.right == null && q.right != null) || (p.right != null && q.right == null))
            {
                return false;
            }
        }
        return true;
    }
}

/**
 * Definition for a binary tree node.
 */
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