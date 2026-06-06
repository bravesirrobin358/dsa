
import java.util.List;
import java.util.ArrayList;

import java.io.*;  
import java.util.Scanner;  

public class Exp2 {
  
  // reads a csv file of 3D points (rethrow exceptions!)
  public static ArrayList<Point3D> read(String filename) throws Exception {
	  
    ArrayList<Point3D> points= new ArrayList<Point3D>(); 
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
    ArrayList<Point3D> points= Exp2.read(args[2]);
    long total_time = 0; 
    long total_time_ns=0;
    int count=0;
	
		int step= Integer.parseInt(args[3]);
	
		// creates the NearestNeighbor instance
		NearestNeighbors nn= new NearestNeighbors(points);
		NearestNeighborsKD kd = new NearestNeighborsKD(points);
		if(args[0].toCharArray().length!=3 || args[0].toCharArray()[0] != 'l' || args[0].toCharArray()[1] != 'i' || args[0].toCharArray()[2] != 'n'){
			for(int i=0; i<points.size(); i+=step){
					long startTime = System.nanoTime();
					kd.rangeQuery(eps, points.get(i));
					long endTime = System.nanoTime();
					long duration = (endTime - startTime)/1000000;
					total_time += duration;
					total_time_ns += (endTime - startTime);
					count++;
			}
		}else{ 
			for(int i=0; i<points.size(); i+=10){
				long startTime = System.nanoTime();
				nn.rangeQuery(eps,points.get(i));
				long endTime = System.nanoTime();
				long duration = (endTime - startTime)/1000000;
				total_time += duration;
				total_time_ns += (endTime - startTime);
				count++;
			}
		}
		System.out.println("total time(ms)= " +total_time);
		System.out.println("average time(ms)= " + total_time/count);
		System.out.println("total time(ns)= " +total_time_ns);
		System.out.println("average time(ns)= " + total_time_ns/count);
  }   
}
