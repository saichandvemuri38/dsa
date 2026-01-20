package com.java.lambda;

import java.util.ArrayList;
import java.util.List;


public class TreesPreOrder {

    class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
    public TreeNode root;
    public static void main(String[] args) {
        TreesPreOrder treesPreOrder = new TreesPreOrder();
        treesPreOrder.root = treesPreOrder.tree();
        treesPreOrder.pathSum1(treesPreOrder.root, 8);
    }
    public TreeNode tree(){
        TreeNode a = new TreeNode(1);
        TreeNode b = new TreeNode(2);
        TreeNode c = new TreeNode(3);
        TreeNode d = new TreeNode(4);
        TreeNode e = new TreeNode(5);
        TreeNode f = new TreeNode(6);
        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        return a;
    }
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return new ArrayList<>();
        preorderTraversal(root, result);
        return result;
    }
    public void preorderTraversal(TreeNode root, List<Integer> result) {
        if (root == null) return;
        result.add(root.val);
        preorderTraversal(root.left, result);
        preorderTraversal(root.right, result);
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;
        if (p.val != q.val) return false;
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
    public boolean isSymmetric(TreeNode root) {
        if (root == null) return true;
        if (root.left == null && root.right == null) return true;
        if (root.left == null || root.right == null) return false;
        return isSymmetric(root.left, root.right);
    }
    private boolean isSymmetric(TreeNode left, TreeNode right) {
        if (left == null && right == null) return true;
        if (left != null && right != null) {
            return left.val == right.val && isSymmetric(left.left, right.right) && isSymmetric(left.right, right.left);
        }
        return false;
    }
    public List<String> preorderTraversals(TreeNode root) {
        List<String> result = new ArrayList<>();
        if (root == null) return result;
        String curr = Integer.toString(root.val);
        if(root.left == null && root.right == null) result.add(curr);
        if(root.left != null) dfs(root.left, curr, result);
        if(root.right != null) dfs(root.right, curr, result);
        return result;
    }
    public void dfs(TreeNode root, String s, List<String> result) {
        s += "->"+root.val;
        if (root.left == null && root.right == null) {
            result.add(s);
            return;
        }
        if(root.left != null) dfs(root.left, s, result);
        if(root.right != null) dfs(root.right, s, result);
    }
    public TreeNode sortedArrayToBST(int[] nums) {
       return helper(0, nums.length - 1, nums);
    }
    public TreeNode helper(int start, int end, int[] nums) {
        if (start > end) return null;
        int mid = (start + end) / 2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left = helper(start, mid - 1, nums);
        root.right = helper(mid + 1, end, nums);
        return root;
    }
    public int countNodes(TreeNode root) {
        if (root == null) return 0;
        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) return false;
        int sum = 0;
        return hasPathSumHelper(root, targetSum, sum);
    }
    public boolean hasPathSumHelper(TreeNode root, int targetSum, int sum) {
        if (root == null) return false;
        sum += root.val;
        if (sum == targetSum) {
            System.out.println(sum);
            return true;
        }
        return hasPathSumHelper(root.left, targetSum, sum) || hasPathSumHelper(root.right, targetSum, sum);
    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(root, targetSum, new ArrayList<>(), result);
        return result;
    }
    private void dfs(TreeNode node, int remaining, List<Integer> path, List<List<Integer>> result) {
        if (node == null) return;
        // Choose: add current node to the path
        path.add(node.val);
        // Check leaf
        if (node.left == null && node.right == null && remaining == node.val) {
            result.add(new ArrayList<>(path));  // copy to save current path
        }
        // Explore children
        dfs(node.left, remaining - node.val, path, result);
        dfs(node.right, remaining - node.val, path, result);
        // Backtrack: remove last element
        path.remove(path.size() - 1);
    }

    public int pathSum1(TreeNode root, int targetSum) {
        if (root == null) return 0;
        return pathSum1(root.left, targetSum) + pathSum1(root.right, targetSum) + helperPathSum(root, targetSum);

    }
    public int helperPathSum(TreeNode root, int targetSum) {
        if (root == null) return 0;
        int res = 0;
        if(root.val == targetSum) {
            res++;
        }
        res += helperPathSum(root.left, targetSum - root.val);
        res += helperPathSum(root.right, targetSum - root.val);
        return res;
    }

    public int maxAncestorDiff(TreeNode root) {
        if (root == null) return 0;
        return maxAncestorDiffHelper(root, root.val, root.val);

    }
    public int maxAncestorDiffHelper(TreeNode root, int maxValue, int minValue) {
        if (root == null) return maxValue - minValue;
        int maxVal = Math.max(maxValue, root.val);
        int minVal = Math.min(minValue, root.val);

        int leftMax = maxAncestorDiffHelper(root.left, maxVal, minVal);
        int rightMax = maxAncestorDiffHelper(root.right, maxVal, minVal);
        return Math.max(leftMax, rightMax);
    }
}
