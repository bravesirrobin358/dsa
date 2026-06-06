import java.util.List;
import java.util.ArrayList;

import java.io.*;  
import java.util.Scanner;
public class Exp3{
	public static void main(String[] args) throws FileNotFoundException, UnsupportedEncodingException {
		
    	for(int i=1; i<4;i++){
        	System.out.println("\nPoint Cloud " + i + " k-dtree");
        	long startTime = System.currentTimeMillis();
        	String[] params = new String[] {"Point_cloud_"+i+".csv","1.2","10"};
        	for(int q=0;q<args.length;q++){params[q]=args[q];}
        	List<Point3D> DB = DBScan.read(params[0]);
        	long doneReadTime = System.currentTimeMillis();
        	//No file name means no runtime
        	DBScan dbs = new DBScan(DB, true);
        	long nnTime = System.currentTimeMillis();
        	//setting epsilon
        	dbs.setEps(Double.parseDouble(params[1]));
        	//setting minpts
        	dbs.setMinPts(Integer.parseInt(params[2]));
        	//get the clusters
        	dbs.findClusters();
        	long postfindClusterTime = System.currentTimeMillis();
        	dbs.displayClusters();
        	long postdisplayClusterTime = System.currentTimeMillis();
        	//save the output
        	dbs.save(params[0].split("\\.")[0]+"_clusters_"+dbs.getEps()+"_"+dbs.getMinPts()+"_"+dbs.getNumberOfClusters()+".csv");
        	long endTime = System.currentTimeMillis();

        	System.out.println("File read runtime: " + (doneReadTime-startTime));
        	System.out.println("Nearest Neighbors runtime(tree creation for kd): " + (nnTime-doneReadTime));
        	System.out.println("find Clusters runtime: " + (postfindClusterTime-nnTime));
        	System.out.println("display Clusters runtime: " + (postdisplayClusterTime-postfindClusterTime));
        	System.out.println("save runtime: " + (endTime-postdisplayClusterTime));
        	System.out.println("Total runtime: " + (endTime-startTime));
    	}
	}
}