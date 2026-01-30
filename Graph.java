public class Graph {

    String[][] graph = new String[10][10];
    int nodeNum = 0;

    public void newNode(String A){
        if(nodeNum<10){
            graph[0][nodeNum+1]=A;
            graph[nodeNum+1][0]=A;
            nodeNum=nodeNum+1;
        }
        else{
            System.out.println("ERROR: maximum number of nodes");
        }
    }

    public void newEdge(){

    }
    public void nodeCount(){

    }
    public void nodeList(){

    }
    public void nodeExits(){

    }
    public void nodeInputs(){

    }
    public void weight(){

    }
    public void deleteNode(){

    }
    public void deleteEdge(){

    }

    public void printGraph(){
        System.out.println(graph);
    }

    public void fillGraph(){
        for(int i=0; i<11; i++){
            for(int j=0; j<11; j++){
                graph[i][j] = "-";
            }
        }
    }
}
