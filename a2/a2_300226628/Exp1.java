//Author: Yannick Vaillancourt
//Student#: 300226628 
import java.util.List;
import java.util.ArrayList;

import java.io.*;  
import java.util.Scanner;  

public class Exp1 {
  
  // reads a csv file of 3D points (rethrow exceptions!)
  public static List<Point3D> read(String filename) throws Exception {
	  //points = list of all points from the csv file
    List<Point3D> points= new ArrayList<Point3D>(); 
	double x,y,z;
	
	Scanner sc = new Scanner(new File(filename));  
	// sets the delimiter pattern to be , or \n \r
	sc.useDelimiter(",|\n|\r");  

	// skipping the first line x y z
	sc.next(); sc.next(); sc.next();
	
	// read points
	while (sc.hasNext())  
	{  
		x= Double.parseDouble(sc.next());
		y= Double.parseDouble(sc.next());
		z= Double.parseDouble(sc.next());
		points.add(new Point3D(x,y,z));  
	}   
	
	sc.close();  //closes the scanner  
	
	return points;
  }
  
  public static void main(String[] args) throws Exception {  
  
    // not reading args[0]
	double eps= Double.parseDouble(args[1]);
  
    // reads the csv file
    List<Point3D> points= Exp1.read(args[2]);
	
	Point3D query= new Point3D(Double.parseDouble(args[3]),
								Double.parseDouble(args[4]),
								Double.parseDouble(args[5]));
	
	// creates the NearestNeighbor and NearestNeighborKD instance
	NearestNeighbors nn= new NearestNeighbors(points);
	NearestNeighborsKD kd = new NearestNeighborsKD(points);

	//By default: assigns neighbors with the list from NearestNeighbors's rangequery
	List<Point3D> neighbors = nn.rangeQuery(eps,query);
	//assigns neighbors with the list from NearestNeighborsKD's rangequery if args[0] is found to differ from "lin" 
	if(args[0].toCharArray().length!=3 || args[0].toCharArray()[0] != 'l' || args[0].toCharArray()[1] != 'i' || args[0].toCharArray()[2] != 'n'){
		neighbors = kd.rangeQuery(eps,query);
	}

	//prints number of neighbors and the list of neighbors
	System.out.println("number of neighbors= "+neighbors.size());
	for(Point3D p: neighbors){
		System.out.println(p);
	}
  }   
}
