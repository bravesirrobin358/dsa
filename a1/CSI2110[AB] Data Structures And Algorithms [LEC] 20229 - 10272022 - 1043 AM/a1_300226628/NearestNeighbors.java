//Author: Yannick Vaillancourt
//Student#: 300226628
import java.util.*;
public class NearestNeighbors{
	//contains list of points
	LinkedList<Point3D> points;

	//constructor
	public NearestNeighbors(LinkedList<Point3D> input){
		points = input;
	}

	//filters the list of Points so only the points near(closer than "eps") a specified point remain in the list 
	public LinkedList<Point3D> rangeQuery(double eps, Point3D thisPoint){
		LinkedList<Point3D> n = new LinkedList<Point3D>();
		for(Point3D point: points){
			if(thisPoint.distance(point) <= eps){
				n.add(point);
			}
		}
		return n;
	}

	//setter and getter
	public void setPoints(LinkedList<Point3D> newpoints){
		this.points = newpoints;
	}

	public LinkedList<Point3D> getPoints(){
		return points;
	}
}