class Solution {
    public int findSecondMinimumValue(TreeNode root) {
        long min = root.val;
        long[] second = {Long.MAX_VALUE};

        findSecond(root, min, second);

        return second[0] == Long.MAX_VALUE ? -1 : (int) second[0];
    }

    private void findSecond(TreeNode root, long min, long[] second) {
        if (root == null) {
            return;
        }

        if (root.val > min && root.val < second[0]) {
            second[0] = root.val;
        }

        findSecond(root.left, min, second);
        findSecond(root.right, min, second);
    }
}