
class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root == null ){
            return result ; 
        }

        Deque<TreeNode> deque = new ArrayDeque<>();
        deque.offerLast(root);
        Boolean LeftToRight = true ;

        while(!deque.isEmpty()){
            int LevelSize = deque.size();
            List<Integer> Level = new ArrayList<>();

            for(int i = 0 ; i < LevelSize ; i++){
                TreeNode node ; 

                if(LeftToRight){
                    node = deque.pollFirst();
                    Level.add(node.val);

                    if(node.left != null){
                        deque.offerLast(node.left);
                    }
                    if(node.right != null){
                        deque.offerLast(node.right);
                    }
                }
                else{
                    node = deque.pollLast();
                    Level.add(node.val);

                    if(node.right != null ){
                        deque.offerFirst(node.right);
                    }
                    if(node.left != null){
                        deque.offerFirst(node.left);
                    }
                }
            }

            result.add(Level);
            LeftToRight = !LeftToRight; 
        }
        
        return result ; 
    }
}
