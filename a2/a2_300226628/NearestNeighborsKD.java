//Author: Yannick Vaillancourt
//Student#: 300226628
import java.util.List;
import java.util.ArrayList;

public class NearestNeighborsKD {

  //points = list of all point3Ds
  protected java.util.List<Point3D> points; 
  //contains the tree
  protected KDTree tree;
  //contains the neighbors of a given point in rangeQuery
  ArrayList<Point3D> neighbors;

  // construct with list of points
  NearestNeighborsKD(List<Point3D> list) {
    tree = new KDTree();//initalizes the tree
    
    for (Point3D p : list) {
      tree.add(p); // adds all points from the list into the tree

    }
  }



  // gets the neighbors of p (at a distance less than eps)
  public List<Point3D> rangeQuery(double eps, Point3D p) {

    // empty list to contain the neighbors
    ArrayList<Point3D> neighbors= new ArrayList<Point3D>(); 
    rangeQuery(p, eps, neighbors, tree.getRoot());//adds the neighboring points to the neighbors list
    return neighbors;//returns the neighbors list
  }

  //recusively adds the neighboring points to the neighbors list
  public void rangeQuery(Point3D p, double eps, ArrayList<Point3D> list, KDTree.KDnode node){
    if(node==null){
      return;
    }
    if(p.distance(node.point) < eps){
      list.add(node.point);
    }
    if(p.get(node.axis) -eps <= node.value){
      rangeQuery(p, eps, list, node.left);
    }
    if(p.get(node.axis) + eps > node.value){
      rangeQuery(p, eps, list, node.right);
    }
    return;

  }  

}
