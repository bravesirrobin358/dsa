//Author: Yannick Vaillancourt
//Student#: 300226628
import java.util.List;
import java.util.ArrayList;

import java.io.*;  
import java.util.Scanner;
public class Exp3{
	public static void main(String[] args) throws FileNotFoundException, UnsupportedEncodingException {
		
    	for(int i=1; i<4;i++){//repeats the process for each of the 3 point cloud files
        	System.out.println("\nPoint Cloud " + i + " k-dtree");//prints the current file and the method used
        	long startTime = System.currentTimeMillis(); //start time
        	String[] params = new String[] {"Point_cloud_"+i+".csv","1.2","10"};//default values for the scan
        	for(int q=0;q<args.length;q++){params[q]=args[q];}//applies custom values from the user for the tests
        	List<Point3D> DB = DBScan.read(params[0]);//reads from the given filename
        	long doneReadTime = System.currentTimeMillis();//signifies the conclusion of reading the file
        	DBScan dbs = new DBScan(DB, true);//Initializes the DBScan, specifying true tells the DBScan to use the KD method
        	long nnTime = System.currentTimeMillis();
        	//setting epsilon
        	dbs.setEps(Double.parseDouble(params[1]));
        	//setting minpts
        	dbs.setMinPts(Integer.parseInt(params[2]));
        	//get the clusters
        	dbs.findClusters();
        	long postfindClusterTime = System.currentTimeMillis();//signifies the conclusion of finding the clusters
        	dbs.displayClusters();
        	long postdisplayClusterTime = System.currentTimeMillis();//signifies the conclusion of displaying the clusters
        	//save the output
        	dbs.save(params[0].split("\\.")[0]+"_clusters_"+dbs.getEps()+"_"+dbs.getMinPts()+"_"+dbs.getNumberOfClusters()+".csv");
        	long endTime = System.currentTimeMillis();//signifies the conclusion of the DBScan in its entirety

        	System.out.println("File read runtime: " + (doneReadTime-startTime));//prints the time taken to read the file
        	System.out.println("Nearest Neighbors runtime(tree creation for kd): " + (nnTime-doneReadTime));//prints the time for the 
        	//construction of the nearest neighbors(more relevant for the construction of the KD tree if applicable)
        	System.out.println("find Clusters runtime: " + (postfindClusterTime-nnTime));//prints the time taken to find the clusters
        	System.out.println("display Clusters runtime: " + (postdisplayClusterTime-postfindClusterTime));//prints the time taken to display the clusters
        	System.out.println("save runtime: " + (endTime-postdisplayClusterTime));//prints the time taken to save the file
        	System.out.println("Total runtime: " + (endTime-startTime));//prints the time taken for the entire DBScan
    	}

    	for(int i=1; i<4;i++){//repeats the process for each of the 3 point cloud files
        	System.out.println("\nPoint Cloud " + i + " k-dtree");//prints the current file and the method used
        	long startTime = System.currentTimeMillis(); //start time
        	String[] params = new String[] {"Point_cloud_"+i+".csv","1.2","10"};//default values for the scan
        	for(int q=0;q<args.length;q++){params[q]=args[q];}//applies custom values from the user for the tests
        	List<Point3D> DB = DBScan.read(params[0]);//reads from the given filename
        	long doneReadTime = System.currentTimeMillis();//signifies the conclusion of reading the file
        	DBScan dbs = new DBScan(DB, false);//Initializes the DBScan, specifying false tells the DBScan to use the linear method
        	long nnTime = System.currentTimeMillis();
        	//setting epsilon
        	dbs.setEps(Double.parseDouble(params[1]));
        	//setting minpts
        	dbs.setMinPts(Integer.parseInt(params[2]));
        	//get the clusters
        	dbs.findClusters();
        	long postfindClusterTime = System.currentTimeMillis();//signifies the conclusion of finding the clusters
        	dbs.displayClusters();
        	long postdisplayClusterTime = System.currentTimeMillis();//signifies the conclusion of displaying the clusters
        	//save the output
        	dbs.save(params[0].split("\\.")[0]+"_clusters_"+dbs.getEps()+"_"+dbs.getMinPts()+"_"+dbs.getNumberOfClusters()+".csv");
        	long endTime = System.currentTimeMillis();//signifies the conclusion of the DBScan in its entirety

        	System.out.println("File read runtime: " + (doneReadTime-startTime));//prints the time taken to read the file
        	System.out.println("Nearest Neighbors runtime(tree creation for kd): " + (nnTime-doneReadTime));//prints the time for the 
        	//construction of the nearest neighbors(more relevant for the construction of the KD tree if applicable)
        	System.out.println("find Clusters runtime: " + (postfindClusterTime-nnTime));//prints the time taken to find the clusters
        	System.out.println("display Clusters runtime: " + (postdisplayClusterTime-postfindClusterTime));//prints the time taken to display the clusters
        	System.out.println("save runtime: " + (endTime-postdisplayClusterTime));//prints the time taken to save the file
        	System.out.println("Total runtime: " + (endTime-startTime));//prints the time taken for the entire DBScan
	}
}