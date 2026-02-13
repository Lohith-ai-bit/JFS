import java.util.Scanner;
public class Sinknodes {
public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the size");
    int n= sc.nextInt();
    int[][] graph= new int[n][n];
    System.out.println("Enter the value");
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){

            graph[i][j]=sc.nextInt();
        }
    }
    int zero_ctr=0;
    int sink_ctr=0;
    for (int k=0;k<n;k++){
        zero_ctr=0;
        for(int l=0;l<n;l++){
            if(graph[k][l]==0){
                zero_ctr++;
            }

        }
        if(zero_ctr==n){
            System.out.println("Sink node"+(k+1));
          sink_ctr++;
        }
    }
    System.out.println(sink_ctr);

}
}


//After compilation the java program produces the byte code and source code of the file is .class.