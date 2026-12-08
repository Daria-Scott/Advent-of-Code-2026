package Day6;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class DaySix {
    File input;
    HashMap<String, ArrayList<String>> lights;
    HashMap<String, Integer> sharing;
    int wander;


    public DaySix(String path){
        input=new File(path);
    }

    public String untangle(){
        lights=new HashMap<>();
        ArrayList<String> possCorners=new ArrayList<String>();
        //This probably has a graph traversal implementation thats better but I think I should be able to do this with a fauxgraph
        try(Scanner s = new Scanner(input)){
            while (s.hasNextLine()){
                String[] connections=s.nextLine().split(",");
                if (lights.get(connections[0].split("-")[0])==null){
                    lights.put(connections[0].split("-")[0], new ArrayList<>());
                }
                if (lights.get(connections[0].split("-")[1])==null){
                    lights.put(connections[0].split("-")[1], new ArrayList<>());
                }
                
                //Add it if not already there
                if (lights.get(connections[0].split("-")[0]).indexOf(connections[0].split("-")[1])==-1) {
                    lights.get(connections[0].split("-")[0]).add(connections[0].split("-")[1]);
                    if (lights.get(connections[0].split("-")[0]).size()==2){
                        possCorners.add(connections[0].split("-")[0]);
                    }
                    else if (possCorners.indexOf(connections[0].split("-")[0])!=0){
                        possCorners.remove(connections[0].split("-")[0]);
                    }
                }

                if (lights.get(connections[0].split("-")[1]).indexOf(connections[0].split("-")[0])==-1) {
                    lights.get(connections[0].split("-")[1]).add(connections[0].split("-")[0]);
                    if (lights.get(connections[0].split("-")[1]).size()==2){
                        possCorners.add(connections[0].split("-")[1]);
                    }
                    else if (possCorners.indexOf(connections[0].split("-")[1])!=0){
                        possCorners.remove(connections[0].split("-")[1]);
                    }
                }

                for (int i=1; i<connections.length; i++){
                    //Add if it doesnt exist
                    if (lights.get(connections[i])==null){
                        lights.put(connections[i], new ArrayList<>());
                    }  

                    //Direction one
                    if (lights.get(connections[0].split("-")[0]).indexOf(connections[i])==-1) {
                        lights.get(connections[0].split("-")[0]).add(connections[i]);
                        if (lights.get(connections[0].split("-")[0]).size()==2){
                            possCorners.add(connections[0].split("-")[0]);
                        }
                        else if (possCorners.indexOf(connections[0].split("-")[0])!=0){
                            possCorners.remove(connections[0].split("-")[0]);
                        }
                    }

                    //Direction 2

                    if (lights.get(connections[i]).indexOf(connections[0].split("-")[0])==-1) {
                        lights.get(connections[i]).add(connections[0].split("-")[0]);
                        if (lights.get(connections[i]).size()==2){
                            possCorners.add(connections[i]);
                        }
                        else if (possCorners.indexOf(connections[i])!=0){
                            possCorners.remove(connections[i]);
                        }
                    }
                }
                
            }
        }


        catch(FileNotFoundException e){
            System.out.println("Look it insists I deal with this error or it throws a hissyfit");
        }


        for (int i=0; i<possCorners.size(); i++){
            if (lights.get(possCorners.get(i)).size()!=2){
                possCorners.remove(i);

            }
        }

        //Okay like lowkey giving dikstras does that work
        //Okay so yes and no
        //I should do the depth first search thingy instead
        //What we want to do, is to move along the edge of the graph (nodes with 3 connectiond) starting from one corner until we hit another
        //And record how long that takes us. 
        //THEN we go to the halfway point of both edges, calc the height of the halfway point of the other edge (We dont know if its sqare)
        //And find the point that both midpoints can get to in their allotted number of edges without doubling back. THIS SHOULD BE THE CENTER

        System.out.println(possCorners);

        HashMap<String, Integer> visitied=new HashMap<>();
        String location=possCorners.get(0);
        int traveled1=0;

        while (possCorners.indexOf(location)==-1||possCorners.indexOf(location)==0){
            ArrayList<String> neighbors=lights.get(location);
            //System.out.println(neighbors);
            traveled1++;
            for (int i = 0; i < neighbors.size(); i++) {
                if ((lights.get(neighbors.get(i)).size()==3||lights.get(neighbors.get(i)).size()==2)&visitied.get(neighbors.get(i))==null){
                    visitied.put(location, 0);
                    location=neighbors.get(i);
                    break;
                }
            }
        }
        System.out.println("In the first direction, I traveled: "+traveled1);

        location=possCorners.get(0);
        int traveled2=0;

        while (possCorners.indexOf(location)==-1||possCorners.indexOf(location)==0){
            ArrayList<String> neighbors=lights.get(location);
            traveled2++;
            for (int i = 0; i < neighbors.size(); i++) {
                if ((lights.get(neighbors.get(i)).size()==3||lights.get(neighbors.get(i)).size()==2)&visitied.get(neighbors.get(i))==null){
                    visitied.put(location, 0);
                    location=neighbors.get(i);
                    break;
                }
            }
        }

        System.out.println("In the Second direction, I traveled: "+traveled2);




        //Is this a little redundant? Like yeah
        visitied=new HashMap<>();
        location=possCorners.get(0);
        int traveled=0;

        while (traveled<(traveled1-1)){
            ArrayList<String> neighbors=lights.get(location);
            //System.out.println(neighbors);
            traveled++;
            for (int i = 0; i < neighbors.size(); i++) {
                if ((lights.get(neighbors.get(i)).size()==3)&visitied.get(neighbors.get(i))==null){
                    visitied.put(location, 0);
                    //System.out.println("I got something!");
                    location=neighbors.get(i);
                    break;
                }
            }
            visitied.put(location, 0);
        }
        String midpoint1=location;

        location=possCorners.get(0);
        traveled=0;
        //Starts at 0
        while (traveled<(traveled2-1)){
            ArrayList<String> neighbors=lights.get(location);
            //System.out.println(neighbors);
            traveled++;
            for (int i = 0; i < neighbors.size(); i++) {
                if ((lights.get(neighbors.get(i)).size()==3)&visitied.get(neighbors.get(i))==null){
                    //System.out.println("I got something!");
                    visitied.put(location, 0);
                    location=neighbors.get(i);
                    break;
                }
            }
        }

        String midpoint2=location;
        System.out.println("Out midpoints are: "+midpoint1+", "+midpoint2);

        //I am hopefully not going to overflow my stack again via bad code so we are gonna do this
        sharing=new HashMap<>();
        wander=0;
        ArrayList<String> midpoint1_reached=possible_endings(midpoint1, 0, (traveled2/2), new ArrayList<String>(), new HashMap<String, Integer>());


        sharing=new HashMap<>();
        wander=0;
        ArrayList<String> midpoint2_reached=possible_endings(midpoint2, 0, (traveled1/2), new ArrayList<String>(), new HashMap<String, Integer>());

        System.out.println(midpoint1_reached);
        System.out.println(midpoint2_reached);
        for (int i = 0; i < midpoint1_reached.size(); i++) {
            if (midpoint2_reached.indexOf(midpoint1_reached.get(i))!=-1){
                System.out.println("THE CHOSEN ONE IS "+midpoint1_reached.get(i));
            }
            
        }

        return "Yeahhhhhhh I got nuthin";
    }
    //pfft I guess Ive got to recurse again
    public ArrayList<String> possible_endings(String location, int loop, int max_loop, ArrayList<String> reached_prev, HashMap<String, Integer> visited){
        ArrayList<String> reached=reached_prev;
        //sharing.put(location, 0);
        HashMap<String, Integer> visited_local=new HashMap<>(visited);
        visited_local.put(location, 0);
        //System.out.println(""+loop+" Outta "+max_loop);
        wander++;

        if (loop>=max_loop){
            if (reached.indexOf(location)==-1){
            reached.add(location);
            }
        //System.out.println("I added something");}
            //System.out.println(reached);
            return reached;
        }

        ArrayList<String> neighbors=lights.get(location);
            for (int i = 0; i < neighbors.size(); i++) {
                if (visited_local.get(neighbors.get(i))==null){//&wander<=Integer.MAX_VALUE){
                    possible_endings(neighbors.get(i), loop+1, max_loop, reached, visited_local);
                }
            }
        //System.out.println("I hit this thing!");
        return reached;


        //Isnt Working

    }
    
    public static void main(String[] args) {
        System.out.println("Weheeeahaaaahaaaaaaaaaaaaaaaaa");
        DaySix testeramator = new DaySix("Day6\\Sample.txt");
        System.out.println(testeramator.untangle());

        DaySix real=new DaySix("Day6\\input.txt");
        System.out.println(real.untangle());
    }

}
