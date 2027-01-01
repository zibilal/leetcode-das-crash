import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.LinkedList;
import java.util.Queue;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val) {
        this.val = val;
    }
}

public class SolutionEx2 {
    Map<TreeNode, TreeNode> parents = new HashMap<>();

    void dfs(TreeNode node, TreeNode parent) {
        if (node == null) {
            return;
        }
        parents.put(node, parent);
        dfs(node.left, node);
        dfs(node.right, node);
    }

    List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        dfs(root, null);

        Queue<TreeNode> queue = new LinkedList<>();
        Set<TreeNode> seen = new HashSet<>();
        queue.add(target);
        seen.add(target);

        int distance = 0;
        while (!queue.isEmpty() && distance < k) {
            int currentLength = queue.size();
            for (int i = 0; i < currentLength; i++) {
                TreeNode node = queue.remove();
                for (TreeNode neighbor: new TreeNode[] {node.left, node.right, parents.get(node)}) {
                    if (neighbor != null && !seen.contains(neighbor)) {
                        seen.add(neighbor);
                        queue.add(neighbor);
                    }
                }
            }
            distance++;
        }

        List<Integer> ans = new ArrayList<>();
        for (TreeNode node: queue) {
            ans.add(node.val);
        }
        return ans;
    }

    public static void main(String[] args) {
        TreeNode three = new TreeNode(3);
        TreeNode five = new TreeNode(5);
        TreeNode one = new TreeNode(1);
        TreeNode six = new TreeNode(6);
        TreeNode two = new TreeNode(2);
        TreeNode zero = new TreeNode(0);
        TreeNode eight = new TreeNode(8);
        TreeNode seven = new TreeNode(7);
        TreeNode four = new TreeNode(4);
        three.left = five;
        three.right = one;
        five.left = six;
        five.right = two;
        two.left = seven;
        two.right = four;
        one.left = zero;
        one.right = eight;
        SolutionEx2 solution = new SolutionEx2();
        System.out.println(solution.distanceK(three, five, 2));
    }
}