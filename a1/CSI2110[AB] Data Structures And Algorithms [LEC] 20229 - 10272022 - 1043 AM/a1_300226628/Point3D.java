//Author: Yannick Vaillancourt
//Student#: 300226628
import java.lang.Math;

public class Point3D{
	//priavte vars for coordinates(in 3D) and assigned cluster (its label)
	private double x;
	private double y;
	private double z;
	int clusterLabel;

	//constructor
	public Point3D(double x, double y, double z){
		this.x=x;
		this.y=y;
		this.z=z;
		this.clusterLabel = -1; //as cluster labels are always positive, "-1" is how "undefined" points are labeled
	}
	//getters and setters
	public double getX(){
		return x;
	}

	public double getY(){
		return y;
	}

	public double getZ(){
		return z;
	}

	public void setClusterLabel(int num){
		clusterLabel = num;
	}

	public int getClusterLabel(){
		return clusterLabel;
	}

	//distance between two points
	public double distance(Point3D other){
		return Math.sqrt(Math.pow((this.getX() - other.getX()),2) + Math.pow((this.getY() - other.getY()),2) + Math.pow((this.getZ() - other.getZ()),2));
	}
}