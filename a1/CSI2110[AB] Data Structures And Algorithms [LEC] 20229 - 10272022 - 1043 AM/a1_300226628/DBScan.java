//Author: Yannick Vaillancourt
//Student#: 300226628
import java.util.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.lang.Math;

public class DBScan {
	//points = list of all points from the csv file
	LinkedList<Point3D> points;
	//eps = max distance for two points to be considered "not near enough to be neighbors"
	private double eps;
	//minPts = minimum required amount of nearby points to be considered a cluster(a dense region) 
	private double minPts;
	//counter to keep track of total amount of clusters
	private int clusterCount=0;

	//constructor
	public DBScan(LinkedList<Point3D> input){
		points = input;
		minPts = 0;
		eps = 0;
	}

	//getter and setter
	public LinkedList<Point3D> getPoints(){
		return points;
	}

	public double getEps(){
		return eps;
	}

	public double getMinPts(){
		return minPts;
	}

	public void setMinPts(double minPts){
		this.minPts = minPts;
	}

	public void setEps(double eps){
		this.eps = eps;
	}

	public int getNumberOfClusters(){
		return clusterCount;
	}

	//reads the list of points from csv file and stores it in a linkedlist"points" 
	public static LinkedList<Point3D> read(String filename) {
		//try-catch block in case the file doesn't exist
		try{
			LinkedList<Point3D> newpoints = new LinkedList<Point3D>(); //list to hold points
			Scanner sc = new Scanner(new File(filename)); //scanner to read file
			sc.nextLine();
			sc.nextLine();	//this line and the previous line skips the first 2 lines "x,y,z" and "0,0,0", as they aren't points
			Point3D current; // acts as container for each point read from the file
			while (sc.hasNext()){
				String point = sc.nextLine();
				String[] pointSTR = point.split(",");	//splits the string so the 3 coordinates are separated
				double x= Double.parseDouble(pointSTR[0]); 
				double y= Double.parseDouble(pointSTR[1]);
				double z= Double.parseDouble(pointSTR[2]); //this and last 2 lines convert each coordinate to double 
				current = new Point3D(x,y,z);	//redefines the "current" point using the read coordinates
				newpoints.add(current);  //adds current point to the list
			}
			sc.close();  //closes the scanner
			return newpoints;
		}catch(FileNotFoundException e){
			System.out.println("file not found");
		}
		return null; //acts as a contingency
	}

	public void save(String filename) {
		//try-catch block for handling writing to files
		try{
			File csv = new File(filename); //file to write to
			FileWriter writer = new FileWriter(csv); 
			writer.write("x,y,z,C,R,G,B\n");
			writer.write("0,0,0,0,0,0,0\n"); //this and last line manually writes in the necessary first 2 lines for visualization tool
			//writes each point to the file with its assigned cluster and distinct RGB values(also tied to its cluster)
			for(Point3D point:points){
				double color1 = (double)point.getClusterLabel()/(double)getNumberOfClusters(); //R value
				double color2 = (91*color1)%1; //G value
				double color3 = Math.abs(Math.cos(20*color1)); //B value
				if(point.getClusterLabel()==0){
					writer.write(""+point.getX()+","+point.getY()+","+point.getZ()+",0,0,0,0\n");
				} else{
					writer.write(""+point.getX()+","+point.getY()+","+point.getZ()+","+point.getClusterLabel()+","+color1+","+color2+","+color3+"\n");
				}
			}
			writer.close(); //closes filewriter
		}catch(IOException e){
			e.printStackTrace();
		}
	}

	//custom method to print the number of points per clusters and number of points designated as "Noise"
	public void clustersSize(){
		int[][] results = new int[getNumberOfClusters()+1][2]; //holds cluster labels and their corresponding number of points
		for(int i=0;i<results.length-1;i++){
			results[i][0]=i; //sets the cluster label to its corresponding index for convenience, 0 is for Noise
		}
		//each point, if noise, increments the noise count, otherwise increments its corresponding cluster
		for(Point3D point:points){
			if(point.getClusterLabel()==0){
				results[0][1]++;
			} else{
				results[point.getClusterLabel()][1]++;
			}
		}
		//prints each cluster and amount, starting from the largest
		for(int i=results.length-1;i>0;i--){
			System.out.println(i+": "+results[i][1]);
		}
		//prints number of Noise points
		System.out.println("Noise: "+results[0][1]);
	}

	//attributes nearby points to a shared cluster or as Noise if the minimum amount of points isn't reached  
	public void findClusters(){
		clusterCount=0;
		NearestNeighbors n = new NearestNeighbors(points); //acts as the full points list, but in a NearestNeighbor object for rangeQuery
		NearestNeighbors current; //acts as container for NearestNeighbor for a specific point
		Stack<Point3D> stack = new Stack<Point3D>(); //stack from Java API
		LinkedList<Point3D> tempList; // used for readability and effeciency, as to prevent constant usage of "current.getPoints()"
		Point3D tempPoint; //container for every point popped from stack
		for(Point3D point: points){
			if (point.getClusterLabel() != -1){continue;} //skips if the point is not undefined
			current = new NearestNeighbors((n.rangeQuery(eps,point)));
			tempList = current.getPoints();

			//assigns point as Noise if the amount of neighbors doesn't surpass or reach the minimum
			if(tempList.size()<minPts){
				point.setClusterLabel(0);
				continue;
			}
			clusterCount++; //increases cluster total, designating a new cluster
			point.setClusterLabel(clusterCount); //assigns current point to the new cluster
			while(tempList.size()!=0){
				stack.push(tempList.removeFirst()); //adds all points from tempList to the stack
			}
			while(!stack.empty()){
				tempPoint = stack.pop();
				if(tempPoint.getClusterLabel()==0){
					tempPoint.setClusterLabel(clusterCount); //if the point is Noise, then is now assigned as part of the current cluster
				}
				if (tempPoint.getClusterLabel() != -1){continue;} //skips if the current point is not undefined
				tempPoint.setClusterLabel(clusterCount); //if the point is undefined, then is now assigned as part of the current cluster
				current.setPoints(n.rangeQuery(eps,tempPoint)); // now searches for neighbors of current point
				tempList = current.getPoints();
				if(tempList.size()>=minPts){ //if amount reaches minimum, then the new list is added to the stack
					while(tempList.size()!=0){
						stack.push(tempList.removeFirst());
					}
				}
			}
		}
	}

	public static void main(String[] args){
		DBScan db = new DBScan(read(args[0])); //reads and stores the file's Points
		db.setEps(Double.parseDouble(args[1])); //assigns specified eps
		db.setMinPts(Double.parseDouble(args[2])); //assigns specified minPts
		db.findClusters(); //assigns each point to a cluster or as Noise
		db.save(args[0].substring(0,args[0].length()-4)+"_clusters_"+args[1]+"_"+args[2]+"_"+db.getNumberOfClusters()+".csv"); //saves new points to similarly-named file
		db.clustersSize(); //prints amount of points per cluster and points treated as Noise

	}

}