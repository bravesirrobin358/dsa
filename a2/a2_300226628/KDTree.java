//Author: Yannick Vaillancourt
//Student#: 300226628
public class KDTree {
	public class KDnode {
		public Point3D point;//the Point3D stored in the node
		public int axis;//determines which value(x,y or z) is being compared
		public double value;//the actual value compared (determined by axis)
		public KDnode left;//left value from the current node (in the tree)
		public KDnode right;//right value from the current node (in the tree)
		//constructor
		public KDnode(Point3D pt, int axis) {
			this.point= pt;
			this.axis= axis;
			this.value= pt.get(axis);
			left= right= null;
		}
	}
	private KDnode root;//the root node for the tree
	// construct empty tree
	public KDTree() {
		root= null;	}
	//getter
	public KDnode getRoot(){
		return root;
	}
	//method to be used from the outside to add to the tree
	public KDnode add(Point3D p){
		insert(p, root, 0);
		//checks and initializes the root if the root is null 
		if(root == null){
			root = new KDnode(p,0);
		}
		return null; //default return value, meaningless
	}

	//recursive method to add the point to the tree
	public KDnode insert(Point3D p, KDnode node, int axis){
		if(node == null){
			node = new KDnode(p,axis);//adds new node if the tree's bottom has been reached
		} else if (p.get(axis) <= node.value){
			node.left = insert(p, node.left, (axis+1)% 3);//calls the method to the current node's left(cycling to the next axis value)
		} else{
			node.right = insert(p,node.right,(axis+1)%3);//calls the method to the current node's right(cycling to the next axis value)
		}
		return node;//returns the node(used when a new node is inserted as the child of another node)
	}

}