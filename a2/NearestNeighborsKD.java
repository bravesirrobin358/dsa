/*
 * Linear neighbors search
 *
 * CSI2510 Algorithmes et Structures de Donnees
 * www.uottawa.ca
 *
 * Robert Laganiere, 2022
 *
*/ 
import java.util.List;
import java.util.ArrayList;

public class NearestNeighborsKD {

  protected java.util.List<Point3D> points; 
  protected KDTree tree;
  ArrayList<Point3D> neighbors;

  // construct with list of points
  NearestNeighborsKD(List<Point3D> list) {
    tree = new KDTree();
    
    for (Point3D p : list) {
      tree.add(p); // the add method should call the

    // insert method given in pseudo-code
    }
  // plus possibly other initializations
  }



  // gets the neighbors of p (at a distance less than eps)
  public List<Point3D> rangeQuery(double eps, Point3D p) {

    // empty list to contain the neighbors
    ArrayList<Point3D> neighbors= new ArrayList<Point3D>(); 
    rangeQuery(p, eps, neighbors, tree.getRoot());
    return neighbors;
  }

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
