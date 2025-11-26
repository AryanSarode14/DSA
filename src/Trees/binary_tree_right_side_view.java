package Trees;

import java.util.ArrayList;
import java.util.List;

public class binary_tree_right_side_view {

	public class TreeNode {
		int val;
		TreeNode left;
		TreeNode right;

		TreeNode() {
		}

		TreeNode(int val) {
			this.val = val;
		}

		TreeNode(int val, TreeNode left, TreeNode right) {
			this.val = val;
			this.left = left;
			this.right = right;
		}
	}

	class Solution {
		public List<Integer> rightSideView(TreeNode root) {
			List<Integer> ll = new ArrayList<>();
			rightside(root, 1, ll);
			return ll;
		}

		int maxd = 0;

		public void rightside(TreeNode root, int cl, List<Integer> ll) {

			if (root == null) {
				return;
			}
			if (maxd < cl) {
				ll.add(root.val);
				maxd = cl;
			}

			rightside(root.right, cl + 1, ll);
			rightside(root.left, cl + 1, ll);
		}

	}
}
