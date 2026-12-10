package Day7;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class DaySeven {
    File input;
    HashMap<String, int[]> coords;
    


    public DaySeven(String path){
        input=new File(path);
        coords=new HashMap<>();
    }

    public int[] find_shovel(){
        ArrayList<String> needs_fixed=new ArrayList<>();
        HashMap<String, String[]> instructions = new HashMap<>();
        ArrayList<String[]> dire= new ArrayList<>();
        HashMap<String, ArrayList<String>> alias= new HashMap<>();

        try(Scanner s = new Scanner(input)){
            while (s.hasNextLine()){
                String[] line = s.nextLine().split(" ");
                //0 is our key
                //1 is not helpful
                //2=="at" or "between"
                //if 3=="From" then it's displacement

                    if (line[2].equals("at")) {
                        int[] temp={Integer.valueOf(line[3].split(",")[0]), Integer.valueOf(line[3].split(",")[1])};
                        coords.put(line[0], temp);
                        //System.out.println(line[0]+" is at ("+temp[0]+", "+temp[1]+")");
                    }

                    if (line[2].equals("between")){
                        if (coords.get(line[3])!=null & coords.get(line[5])!=null){
                            int[] temp={(coords.get(line[3])[0]+coords.get(line[5])[0])/2, (coords.get(line[3])[1]+coords.get(line[5])[1])/2};
                            coords.put(line[0], temp);
                            //System.out.println(line[0]+" is at ("+temp[0]+", "+temp[1]+")");

                        }
                        else{
                            if (instructions.get(line[0])==null){
                                needs_fixed.add(line[0]);
                                instructions.put(line[0], line.clone());
                            }
                            else{
                                dire.add(line.clone());
                            }
                        }
                    }

                    if (line[3].equals("from")){
                        if (coords.get(line[4])!=null){
                            String[] movement = line[2].split(",");

                            int xcoord=0;
                            int ycoord=0;

                            if (movement[0].substring(0, 1).equals("+")) {
                                xcoord=coords.get(line[4])[0]+Integer.valueOf(movement[0].substring(1, movement[0].length()));
                            }

                            if (movement[0].substring(0, 1).equals("-")) {
                                xcoord=coords.get(line[4])[0]-Integer.valueOf(movement[0].substring(1, movement[0].length()));
                            }

                            if (movement[1].substring(0, 1).equals("+")) {
                                ycoord=coords.get(line[4])[1]+Integer.valueOf(movement[1].substring(1, movement[1].length()));
                            }

                            if (movement[1].substring(0, 1).equals("-")) {
                                ycoord=coords.get(line[4])[1]-Integer.valueOf(movement[1].substring(1, movement[1].length()));
                            }

                            int[] temp={xcoord, ycoord};
                            coords.put(line[0], temp);

                        }
                         else{
                             if (instructions.get(line[0])==null){
                                needs_fixed.add(line[0]);
                                instructions.put(line[0], line.clone());
                             }
                             else{
                                 dire.add(line.clone());

                            }
                            //mmmmmmmmmmmmmmmm so it wasnt pointer crap
                            //It was a parenthases order of operations error...
                        }
                    
                }
            }

            //System.out.println(needs_fixed);

            for (int i = 0; i < needs_fixed.size(); i++) {
                for (int a=i+1; a <needs_fixed.size(); a++){
                    if (instructions.get(needs_fixed.get(a)).length==instructions.get(needs_fixed.get(i)).length&instructions.get(needs_fixed.get(a))[2].equals(instructions.get(needs_fixed.get(i))[2])){
                        //System.out.println("Alias Canidate!");

                        //From
                        if (instructions.get(needs_fixed.get(a)).length==5){
                            if (instructions.get(needs_fixed.get(a))[0].equals(instructions.get(needs_fixed.get(i))[0])){
                                if (alias.get(instructions.get(needs_fixed.get(a))[4])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(instructions.get(needs_fixed.get(i))[4]);
                                    alias.put(instructions.get(needs_fixed.get(a))[4], temp);
                                }
                                else{
                                    alias.get(instructions.get(needs_fixed.get(a))[4]).add(instructions.get(needs_fixed.get(i))[4]);
                                }

                                if (alias.get(instructions.get(needs_fixed.get(i))[4])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(instructions.get(needs_fixed.get(a))[4]);
                                    alias.put(instructions.get(needs_fixed.get(i))[4], temp);
                                }
                                else{
                                    alias.get(instructions.get(needs_fixed.get(i))[4]).add(instructions.get(needs_fixed.get(a))[4]);
                                }
                            }

                            if (instructions.get(needs_fixed.get(a))[4].equals(instructions.get(needs_fixed.get(i))[4])){
                                if (alias.get(needs_fixed.get(a))==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(needs_fixed.get(i));
                                    alias.put(needs_fixed.get(a), temp);
                                }
                                else{
                                    alias.get(needs_fixed.get(a)).add(needs_fixed.get(i));
                                }

                                if (alias.get(needs_fixed.get(i))==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(needs_fixed.get(a));
                                    alias.put(needs_fixed.get(i), temp);
                                }
                                else{
                                    alias.get(needs_fixed.get(i)).add(needs_fixed.get(a));
                                }
                            }

                        }


                        //Between (todo)
                        if (instructions.get(needs_fixed.get(a)).length==6){

                            //3 and 5
                            if (instructions.get(needs_fixed.get(a))[3].equals(instructions.get(needs_fixed.get(i))[3])&instructions.get(needs_fixed.get(a))[5].equals(instructions.get(needs_fixed.get(i))[5])){
                                if (alias.get(needs_fixed.get(a))==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(needs_fixed.get(i));
                                    alias.put(needs_fixed.get(a), temp);
                                }
                                else{
                                    alias.get(needs_fixed.get(a)).add(needs_fixed.get(i));
                                }

                                if (alias.get(needs_fixed.get(i))==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(needs_fixed.get(a));
                                    alias.put(needs_fixed.get(i), temp);
                                }
                                else{
                                    alias.get(needs_fixed.get(i)).add(needs_fixed.get(a));
                                }
                            }


                            //0 and 5
                            if (instructions.get(needs_fixed.get(a))[0].equals(instructions.get(needs_fixed.get(i))[0])&instructions.get(needs_fixed.get(a))[5].equals(instructions.get(needs_fixed.get(i))[5])){
                                if (alias.get(instructions.get(needs_fixed.get(a))[3])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(instructions.get(needs_fixed.get(i))[3]);
                                    alias.put(instructions.get(needs_fixed.get(a))[3], temp);
                                }
                                else{
                                    alias.get(instructions.get(needs_fixed.get(a))[3]).add(instructions.get(needs_fixed.get(i))[3]);
                                }

                                if (alias.get(instructions.get(needs_fixed.get(i))[3])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(instructions.get(needs_fixed.get(a))[3]);
                                    alias.put(instructions.get(needs_fixed.get(i))[3], temp);
                                }
                                else{
                                    alias.get(instructions.get(needs_fixed.get(i))[3]).add(instructions.get(needs_fixed.get(a))[3]);
                                }
                            }
                            
                            //0 and 3
                            if (instructions.get(needs_fixed.get(a))[0].equals(instructions.get(needs_fixed.get(i))[0])&instructions.get(needs_fixed.get(a))[3].equals(instructions.get(needs_fixed.get(i))[3])){
                                if (alias.get(instructions.get(needs_fixed.get(a))[5])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(instructions.get(needs_fixed.get(i))[5]);
                                    alias.put(instructions.get(needs_fixed.get(a))[5], temp);
                                }
                                else{
                                    alias.get(instructions.get(needs_fixed.get(a))[5]).add(instructions.get(needs_fixed.get(i))[5]);
                                }

                                if (alias.get(instructions.get(needs_fixed.get(i))[5])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(instructions.get(needs_fixed.get(a))[5]);
                                    alias.put(instructions.get(needs_fixed.get(i))[5], temp);
                                }
                                else{
                                    alias.get(instructions.get(needs_fixed.get(i))[5]).add(instructions.get(needs_fixed.get(a))[5]);
                                }
                            }


                        }


                    }
                }
            }

            for (int i = 0; i < dire.size(); i++) {
                for (int a=i+1; a <dire.size(); a++){
                    if (dire.get(a).length==dire.get(i).length&dire.get(a)[2].equals(dire.get(i)[2])){
                        //System.out.println("Alias Canidate!");

                        //From
                        if (dire.get(a).length==5){
                            if (dire.get(a)[0].equals(dire.get(i)[0])){
                                if (alias.get(dire.get(a)[4])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(dire.get(i)[4]);
                                    alias.put(dire.get(a)[4], temp);
                                }
                                else{
                                    alias.get(dire.get(a)[4]).add(dire.get(i)[4]);
                                }

                                if (alias.get(dire.get(i)[4])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(dire.get(a)[4]);
                                    alias.put(dire.get(i)[4], temp);
                                }
                                else{
                                    alias.get(dire.get(i)[4]).add(dire.get(a)[4]);
                                }
                            }

                            if (dire.get(a)[4].equals(dire.get(i)[4])){
                                if (alias.get(dire.get(a)[0])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(dire.get(i)[0]);
                                    alias.put(dire.get(a)[0], temp);
                                }
                                else{
                                    alias.get(dire.get(a)[0]).add(dire.get(i)[0]);
                                }

                                if (alias.get(dire.get(i)[0])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(dire.get(a)[0]);
                                    alias.put(dire.get(i)[0], temp);
                                }
                                else{
                                    alias.get(dire.get(i)[0]).add(dire.get(a)[0]);
                                }
                            }

                        }


                        //Between (todo)
                        if (dire.get(a).length==6){

                            //3 and 5
                            if (dire.get(a)[3].equals(dire.get(i)[3])&dire.get(a)[5].equals(dire.get(i)[5])){
                                if (alias.get(dire.get(a)[0])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(dire.get(i)[0]);
                                    alias.put(dire.get(a)[0], temp);
                                }
                                else{
                                    alias.get(dire.get(a)[0]).add(dire.get(i)[0]);
                                }

                                if (alias.get(dire.get(i)[0])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(dire.get(a)[0]);
                                    alias.put(dire.get(i)[0], temp);
                                }
                                else{
                                    alias.get(dire.get(i)[0]).add(dire.get(a)[0]);
                                }
                            }


                            //0 and 5
                            if (dire.get(a)[0].equals(dire.get(i)[0])&dire.get(a)[5].equals(dire.get(i)[5])){
                                if (alias.get(dire.get(a)[3])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(dire.get(i)[3]);
                                    alias.put(dire.get(a)[3], temp);
                                }
                                else{
                                    alias.get(dire.get(a)[3]).add(dire.get(i)[3]);
                                }

                                if (alias.get(dire.get(i)[3])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(dire.get(a)[3]);
                                    alias.put(dire.get(i)[3], temp);
                                }
                                else{
                                    alias.get(dire.get(i)[3]).add(dire.get(a)[3]);
                                }
                            }
                            
                            //0 and 3
                            if (dire.get(a)[0].equals(dire.get(i)[0])&dire.get(a)[3].equals(dire.get(i)[3])){
                                if (alias.get(dire.get(a)[5])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(dire.get(i)[5]);
                                    alias.put(dire.get(a)[5], temp);
                                }
                                else{
                                    alias.get(dire.get(a)[5]).add(dire.get(i)[5]);
                                }

                                if (alias.get(dire.get(i)[5])==null){
                                    ArrayList<String> temp=new ArrayList<>();
                                    temp.add(dire.get(a)[5]);
                                    alias.put(dire.get(i)[5], temp);
                                }
                                else{
                                    alias.get(dire.get(i)[5]).add(dire.get(a)[5]);
                                }
                            }


                        }


                    }
                }
            }


            //Loop till you can see the shovel
            while(coords.get("SHOVEL")==null){//||coords.get("X")==null){
                ArrayList<String> retained=new ArrayList<>(needs_fixed);
                ArrayList<String[]> dire_retained = new ArrayList<>(dire); 
                for (int i=0; i<retained.size(); i++){
                    String[] line = instructions.get(retained.get(i));

                    //for (int b = 0; b < line.length; b++) {
                    //    System.out.print(line[b]);
                    //}
                    //System.out.println("");
                    ArrayList<String> identities= new ArrayList<>();
                    if (alias.get(line[0])!=null){
                        identities =alias.get(line[0]);
                    }
                    identities.add(line[0]);

                    for (int z=0; z<identities.size(); z++){

                    if (coords.get(identities.get(z))==null) {
                        if (line[2].equals("at")) {
                            int[] temp={Integer.valueOf(line[3].split(",")[0]), Integer.valueOf(line[3].split(",")[1])};
                            coords.put(identities.get(z), temp);
                            needs_fixed.remove(needs_fixed.indexOf(retained.get(i)));
                        }

                        if (line[2].equals("between")){
                            if (coords.get(line[3])!=null & coords.get(line[5])!=null){
                                int[] temp={(coords.get(line[3])[0]+coords.get(line[5])[0])/2, (coords.get(line[3])[1]+coords.get(line[5])[1])/2};
                                coords.put(identities.get(z), temp);
                                needs_fixed.remove(needs_fixed.indexOf(retained.get(i)));

                            }
                        }

                        if (line[3].equals("from")){
                            if (coords.get(line[4])!=null){
                                String[] movement = line[2].split(",");

                                int xcoord=0;
                                int ycoord=0;

                                if (movement[0].substring(0, 1).equals("+")) {
                                    xcoord=coords.get(line[4])[0]+Integer.valueOf(movement[0].substring(1, movement[0].length()));
                                }

                                if (movement[0].substring(0, 1).equals("-")) {
                                    xcoord=coords.get(line[4])[0]-Integer.valueOf(movement[0].substring(1, movement[0].length()));
                                }

                                if (movement[1].substring(0, 1).equals("+")) {
                                    ycoord=coords.get(line[4])[1]+Integer.valueOf(movement[1].substring(1, movement[1].length()));
                                }

                                if (movement[1].substring(0, 1).equals("-")) {
                                    ycoord=coords.get(line[4])[1]-Integer.valueOf(movement[1].substring(1, movement[1].length()));
                                }

                                int[] temp={xcoord, ycoord};
                                coords.put(identities.get(z), temp);
                                needs_fixed.remove(needs_fixed.indexOf(retained.get(i)));

                        }
                    } 
                    
                    else
                    {
                    // //     //System.out.println("Trying!");
                         if (line[2].equals("between")){
                            if (coords.get(identities.get(z))!=null&coords.get(line[3])!=null&coords.get(line[5])!=null) {
                             //   needs_fixed.remove(needs_fixed.indexOf(retained.get(i)));
                             //This seems to throw an error. I guess I must have already cheked for that above..?
                            }

                            else if (coords.get(identities.get(z))!=null &coords.get(line[3])!=null){
                                int xaxis=coords.get(line[3])[0]+(2*(coords.get(identities.get(z))[0]-coords.get(line[3])[0]));
                                int yaxis=coords.get(line[3])[1]+(2*(coords.get(identities.get(z))[1]-coords.get(line[3])[1]));

                                int[] temp= {xaxis, yaxis};
                                coords.put(line[5], temp);
                                needs_fixed.remove(needs_fixed.indexOf(retained.get(i)));
                            }
                            else if (coords.get(identities.get(z))!=null &coords.get(line[5])!=null){
                                int xaxis=coords.get(line[5])[0]-(2*(coords.get(identities.get(z))[0]-coords.get(line[5])[0]));
                                int yaxis=coords.get(line[5])[1]-(2*(coords.get(identities.get(z))[1]-coords.get(line[5])[1]));

                                int[] temp= {xaxis, yaxis};
                                coords.put(line[3], temp);
                                needs_fixed.remove(needs_fixed.indexOf(retained.get(i)));
                            }

                         }

                         if (line[3].equals("from")){
                            if (coords.get(identities.get(z))!=null){
                                String[] movement = line[2].split(",");

                                int xcoord=0;
                                int ycoord=0;

                                if (movement[0].substring(0, 1).equals("+")) {
                                    xcoord=coords.get(identities.get(z))[0]-Integer.valueOf(movement[0].substring(1, movement[0].length()));
                                }

                                if (movement[0].substring(0, 1).equals("-")) {
                                    xcoord=coords.get(identities.get(z))[0]+Integer.valueOf(movement[0].substring(1, movement[0].length()));
                                }

                                if (movement[1].substring(0, 1).equals("+")) {
                                    ycoord=coords.get(identities.get(z))[1]-Integer.valueOf(movement[1].substring(1, movement[1].length()));
                                }

                                if (movement[1].substring(0, 1).equals("-")) {
                                    ycoord=coords.get(identities.get(z))[1]+Integer.valueOf(movement[1].substring(1, movement[1].length()));
                                }

                                int[] temp={xcoord, ycoord};
                                coords.put(line[4], temp);
                                needs_fixed.remove(needs_fixed.indexOf(retained.get(i)));
                                
                            }

                        }



                    }
                }

                if (coords.get(identities.get(z))!=null){
                    for (int a =z; a<identities.size(); a++){
                        if (coords.get(identities.get(a))==null){
                            coords.put(identities.get(a), coords.get(identities.get(z)));
                        }
                    }

                }
                }
                }
                //System.out.println("Resolved this cycle: "+(retained.size()-needs_fixed.size()));
                //-------------------------------------------------------------------------------------------------------------------\
                for (int i = 0; i < dire_retained.size(); i++) {
                    String[] line=dire_retained.get(i);
                        if (line[2].equals("between")){
                            if (coords.get(line[0])!=null&coords.get(line[3])!=null&coords.get(line[5])!=null) {
                             //   needs_fixed.remove(needs_fixed.indexOf(retained.get(i)));
                             //This seems to throw an error. I guess I must have already cheked for that above..?
                            }

                            else if (coords.get(line[0])!=null &coords.get(line[3])!=null){
                                int xaxis=coords.get(line[3])[0]+(2*(coords.get(line[0])[0]-coords.get(line[3])[0]));
                                int yaxis=coords.get(line[3])[1]+(2*(coords.get(line[0])[1]-coords.get(line[3])[1]));

                                int[] temp= {xaxis, yaxis};
                                coords.put(line[5], temp);
                                dire.remove(dire.indexOf(dire_retained.get(i)));
                            }
                            else if (coords.get(line[0])!=null &coords.get(line[5])!=null){
                                int xaxis=coords.get(line[5])[0]-(2*(coords.get(line[0])[0]-coords.get(line[5])[0]));
                                int yaxis=coords.get(line[5])[1]-(2*(coords.get(line[0])[1]-coords.get(line[5])[1]));

                                int[] temp= {xaxis, yaxis};
                                coords.put(line[3], temp);
                                dire.remove(dire.indexOf(dire_retained.get(i)));
                            }

                         }

                         if (line[3].equals("from")){
                            if (coords.get(line[0])!=null){
                                String[] movement = line[2].split(",");

                                int xcoord=0;
                                int ycoord=0;

                                if (movement[0].substring(0, 1).equals("+")) {
                                    xcoord=coords.get(line[0])[0]-Integer.valueOf(movement[0].substring(1, movement[0].length()));
                                }

                                if (movement[0].substring(0, 1).equals("-")) {
                                    xcoord=coords.get(line[0])[0]+Integer.valueOf(movement[0].substring(1, movement[0].length()));
                                }

                                if (movement[1].substring(0, 1).equals("+")) {
                                    ycoord=coords.get(line[0])[1]-Integer.valueOf(movement[1].substring(1, movement[1].length()));
                                }

                                if (movement[1].substring(0, 1).equals("-")) {
                                    ycoord=coords.get(line[0])[1]+Integer.valueOf(movement[1].substring(1, movement[1].length()));
                                }

                                int[] temp={xcoord, ycoord};
                                coords.put(line[4], temp);
                                dire.remove(dire.indexOf(dire_retained.get(i)));
                                
                            }

                        }
                    

                }
        //                 System.out.println("========Needs fixed======");
        // for (int i=0; i<needs_fixed.size(); i++){
        //      for (int a=0; a<instructions.get(needs_fixed.get(i)).length; a++){
        //          System.out.print(instructions.get(needs_fixed.get(i))[a]+" ");
        //      }
        //      System.out.println("");
        //  }

        //  System.out.println("=============Dire=========");
        // for (int i=0; i<dire.size(); i++){
        //      for (int a=0; a<dire.get(i).length; a++){
        //          System.out.print(dire.get(i)[a]+" ");
        //      }
        //      System.out.println("");
        //  }

                //System.out.println("Resolved this cycle: "+(retained.size()-needs_fixed.size()));
                //System.out.println("DIRE Resolved this cycle: "+(dire_retained.size()-dire.size()));
                //System.out.println(dire.size());
                //System.out.println(retained.size());
                //System.out.println(dire.get(0)[0]);
            }
            

        }
        catch(FileNotFoundException e){
            System.out.println("Look it insists I deal with this error or it throws a hissyfit");
        }
        //if (coords.get("X")!=null){
        //System.out.println(coords.get("X")[0]);
        //System.out.println(coords.get("X")[1]);
        //System.out.println("it says x isnt null");
        //}

        return coords.get("SHOVEL");
    }

    public static void main(String[] args) {
        DaySeven real=new DaySeven("Day7\\input.txt");
        //DaySeven test= new DaySeven("Day7\\test.txt");

        //int[] testresult=test.find_shovel();
        int[] result=real.find_shovel();


        //System.out.println("This should be 10185,137970: "+testresult[0]+", "+ testresult[1]);
        System.out.println("Shovel Location: "+result[0]+", "+ result[1]);
    }

}
