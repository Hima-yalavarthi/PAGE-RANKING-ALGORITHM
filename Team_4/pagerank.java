//package project;
import java.util.*;
import java.io.*;

public class pagerank{

    public int path[][] = new int[10][10];
    public double pagerank[] = new double[10];

    public void calc(double totalNodes){
        double InitialPageRank;
        double OutgoingLinks = 0.0;
        double DampingFactor = 0.85;
        double TempPageRank[] = new double[10];
        int ExternalNodeNumber;
        int InternalNodeNumber;
        int k = 1; //for traversal
        int iter_step = 1;

        InitialPageRank = 1 / totalNodes; //the initialised pagerank values
        System.out.println("Total number of nodes: "+totalNodes+"\t and the initial page rank for all the nodes is: "+InitialPageRank);

        /*
         * this for loop initializes the page rank for all the nodes as "1/N"
         * N -> # of nodes
         */
        for(k = 1;k<=totalNodes;k++){
            this.pagerank[k] = InitialPageRank;
        } 
        
        System.out.printf("\n Initial PageRank Values , 0th Step \n");
        for (k = 1; k <= totalNodes; k++) {
         System.out.printf(" Page Rank of " + k + " is :\t" + this.pagerank[k] + "\n");
        }
      
        while (iter_step <= 2) // Iterations
        {
         // Store the PageRank for All Nodes in Temporary Array 
         for (k = 1; k <= totalNodes; k++) {
          TempPageRank[k] = this.pagerank[k];
          this.pagerank[k] = 0;
         }
      
         for (InternalNodeNumber = 1; InternalNodeNumber <= totalNodes; InternalNodeNumber++) {
          for (ExternalNodeNumber = 1; ExternalNodeNumber <= totalNodes; ExternalNodeNumber++) {
           if (this.path[ExternalNodeNumber][InternalNodeNumber] == 1) {
            k = 1;
            OutgoingLinks = 0; // Count the Number of Outgoing Links for each ExternalNodeNumber
            while (k <= totalNodes) {
             if (this.path[ExternalNodeNumber][k] == 1) {
              OutgoingLinks = OutgoingLinks + 1; // Counter for Outgoing Links
             }
             k = k + 1;
            }
            // PageRank calculation    
            this.pagerank[InternalNodeNumber] += TempPageRank[ExternalNodeNumber] * (1 / OutgoingLinks);
           }
          }
         }
      
         System.out.printf("\n After " + iter_step + " iterations \n");
      
         for (k = 1; k <= totalNodes; k++)
          System.out.printf(" Page Rank of " + k + " is :\t" + this.pagerank[k] + "\n");
         
          iter_step = iter_step + 1;//moving to the next iteration
        }//end of the while loop that calculates the summation of (rank(P_i)/# of outgoing links from P_i)
        
        /*
         * here, we add the damping factor
         * the damping factor represents the probability that "a random surfer" will go to that webpage or article
         */
        for (k = 1; k <= totalNodes; k++) {
         this.pagerank[k] = (1 - DampingFactor) + DampingFactor * this.pagerank[k];
        }
      
        // Displaying the Final PageRank values
        System.out.printf("\n Final Page Rank : \n");
        for (k = 1; k <= totalNodes; k++) {
         System.out.printf(" Page Rank of " + k + " is :\t" + this.pagerank[k] + "\n");
        }
      //ending calc() method
       }
       
       public static void main(String args[]) {
        int nodes, i, j, cost;
        Scanner in = new Scanner(System.in);//Scanner object to take user input
        System.out.println("Enter the Number of WebPages \n");
        nodes = in .nextInt();//taking the input for the above question
        pagerank p = new pagerank();//create an instance of this class to take the matrix input and calculate the pagerank
        System.out.println("Enter the Adjacency Matrix with 1->PATH & 0->NO PATH Between two WebPages: \n");
        for (i = 1; i <= nodes; i++)
         for (j = 1; j <= nodes; j++) {
          p.path[i][j] = in .nextInt();
          if (j == i)
           p.path[i][j] = 0;
         }
        p.calc(nodes);
      
       }

}