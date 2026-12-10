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
                            // if (instructions.get(line[0])==null){
                                needs_fixed.add(line[0]);
                                instructions.put(line[0], line.clone());
                            // }
                            // else{
                                //  dire.add(line.clone());
                            //  }
                        }
                    }

                    if (line[3].equals("from")){
                        if (coords.get(line[4])!=null){
                            String[] movement = line[2].split(",");

                            int xcoord=0;
                            int ycoord=0;

                            if (movement[0].substring(0, 1).equals("+")) {
                                xcoord=coords.get(line[4])[0]+Integer.valueOf(movement[0].substring(1, movement[0].length()));
                                //System.out.println(Integer.valueOf(movement[0].substring(1, movement[0].length())));
                            }

                            if (movement[0].substring(0, 1).equals("-")) {
                                xcoord=coords.get(line[4])[0]-Integer.valueOf(movement[0].substring(1, movement[0].length()));
                                //System.out.println(Integer.valueOf(movement[0].substring(1, movement[0].length())));
                            }

                            if (movement[1].substring(0, 1).equals("+")) {
                                ycoord=coords.get(line[4])[1]+Integer.valueOf(movement[1].substring(1, movement[1].length()));
                                //System.out.println(Integer.valueOf(movement[1].substring(1, movement[1].length())));
                            }

                            if (movement[1].substring(0, 1).equals("-")) {
                                ycoord=coords.get(line[4])[1]-Integer.valueOf(movement[1].substring(1, movement[1].length()));
                                //System.out.println(Integer.valueOf(movement[1].substring(1, movement[1].length())));
                            }

                            int[] temp={xcoord, ycoord};
                            coords.put(line[0], temp);
                            //System.out.println(line[0]+" is at ("+temp[0]+", "+temp[1]+")");

                        }
                         else{
                            // if (instructions.get(line[0])==null){
                                needs_fixed.add(line[0]);
                                instructions.put(line[0], line.clone());
                            // }
                            // else{
                            //     dire.add(line.clone());

                            // }
                            //mmmmmmmmmmmmmmmm so it wasnt pointer crap
                            //It was a parenthases order of operations error...
                        }
                    
                }
            }

            //System.out.println(needs_fixed);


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

                    if (coords.get(line[0])==null) {
                        if (line[2].equals("at")) {
                            int[] temp={Integer.valueOf(line[3].split(",")[0]), Integer.valueOf(line[3].split(",")[1])};
                            coords.put(line[0], temp);
                            needs_fixed.remove(needs_fixed.indexOf(retained.get(i)));
                            //System.out.println(line[0]+" is at ("+temp[0]+", "+temp[1]+")");
                        }

                        if (line[2].equals("between")){
                            if (coords.get(line[3])!=null & coords.get(line[5])!=null){
                                int[] temp={(coords.get(line[3])[0]+coords.get(line[5])[0])/2, (coords.get(line[3])[1]+coords.get(line[5])[1])/2};
                                coords.put(line[0], temp);
                                needs_fixed.remove(needs_fixed.indexOf(retained.get(i)));
                                //System.out.println(line[0]+" is at ("+temp[0]+", "+temp[1]+")");

                            }
                        }

                        if (line[3].equals("from")){
                            if (coords.get(line[4])!=null){
                                String[] movement = line[2].split(",");

                                int xcoord=0;
                                int ycoord=0;

                                if (movement[0].substring(0, 1).equals("+")) {
                                    xcoord=coords.get(line[4])[0]+Integer.valueOf(movement[0].substring(1, movement[0].length()));
                                    //System.out.println(Integer.valueOf(movement[0].substring(1, movement[0].length())));
                                    //System.out.println(coords.get(line[4])[0]);
                                }

                                if (movement[0].substring(0, 1).equals("-")) {
                                    xcoord=coords.get(line[4])[0]-Integer.valueOf(movement[0].substring(1, movement[0].length()));
                                    //System.out.println(Integer.valueOf(movement[0].substring(1, movement[0].length())));
                                    //System.out.println(coords.get(line[4])[0]);
                                }

                                if (movement[1].substring(0, 1).equals("+")) {
                                    ycoord=coords.get(line[4])[1]+Integer.valueOf(movement[1].substring(1, movement[1].length()));
                                    //System.out.println(Integer.valueOf(movement[1].substring(1, movement[1].length())));
                                    //System.out.println(coords.get(line[4])[1]);
                                }

                                if (movement[1].substring(0, 1).equals("-")) {
                                    ycoord=coords.get(line[4])[1]-Integer.valueOf(movement[1].substring(1, movement[1].length()));
                                    //System.out.println(Integer.valueOf(movement[1].substring(1, movement[1].length())));
                                    //System.out.println(coords.get(line[4])[1]);
                                }

                                int[] temp={xcoord, ycoord};
                                coords.put(line[0], temp);
                                needs_fixed.remove(needs_fixed.indexOf(retained.get(i)));
                                //System.out.println(line[0]+" is at ("+temp[0]+", "+temp[1]+")");

                        }
                    } 
                    
                    // else
                    // {
                    // //     //System.out.println("Trying!");
                    //     if (line[2].equals("between")){
                    //         if (coords.get(line[3])==null & coords.get(line[5])==null){
                    // //             //System.out.println("Theyre both null..");
                    //             break;
                    //         }
                    //         if (coords.get(line[3])!=null & coords.get(line[5])==null){
                    //             int xaxis= coords.get(line[0])[0]+(coords.get(line[0])[0]-coords.get(line[3])[0]);
                    //             int yaxis= coords.get(line[0])[1]+(coords.get(line[0])[1]-coords.get(line[3])[1]);
                    //             int[] temp={xaxis, yaxis};

                    //             coords.put(line[5], temp);
                    //             needs_fixed.remove(needs_fixed.indexOf(retained.get(i)));
                    //         }
                    //         if (coords.get(line[3])==null & coords.get(line[5])!=null){
                    //             int xaxis= coords.get(line[0])[0]+(coords.get(line[0])[0]-coords.get(line[5])[0]);
                    //             int yaxis= coords.get(line[0])[1]+(coords.get(line[0])[1]-coords.get(line[5])[1]);
                    //             int[] temp={xaxis, yaxis};

                    //             coords.put(line[3], temp);
                    //             needs_fixed.remove(needs_fixed.indexOf(retained.get(i)));
                    // //             System.out.println("Reversed "+ line[3]);
                    //         }
                    //     }

                    //     if (line[3].equals("from")){
                    // //         //System.out.println("Hey its subtraction!");
                    //             String[] movement = line[2].split(",");

                    //             int xcoord=0;
                    //             int ycoord=0;

                    //             if (movement[0].substring(0, 1).equals("+")) {
                    //                 xcoord=coords.get(line[0])[0]-Integer.valueOf(movement[0].substring(1, movement[0].length()));
                    // //                 //System.out.println(Integer.valueOf(movement[0].substring(1, movement[0].length())));
                    // //                 //System.out.println(coords.get(line[4])[0]);
                    //             }

                    //             if (movement[0].substring(0, 1).equals("-")) {
                    //                 xcoord=coords.get(line[0])[0]+Integer.valueOf(movement[0].substring(1, movement[0].length()));
                    // //                 //System.out.println(Integer.valueOf(movement[0].substring(1, movement[0].length())));
                    // //                 //System.out.println(coords.get(line[4])[0]);
                    //             }

                    //             if (movement[1].substring(0, 1).equals("+")) {
                    //                 ycoord=coords.get(line[0])[1]-Integer.valueOf(movement[1].substring(1, movement[1].length()));
                    // //                 //System.out.println(Integer.valueOf(movement[1].substring(1, movement[1].length())));
                    // //                 //System.out.println(coords.get(line[4])[1]);
                    //             }

                    //             if (movement[1].substring(0, 1).equals("-")) {
                    //                 ycoord=coords.get(line[0])[1]+Integer.valueOf(movement[1].substring(1, movement[1].length()));
                    // //                 //System.out.println(Integer.valueOf(movement[1].substring(1, movement[1].length())));
                    // //                 //System.out.println(coords.get(line[4])[1]);
                    //             }

                    //             int[] temp={xcoord, ycoord};
                    //             coords.put(line[4], temp);
                    //             needs_fixed.remove(needs_fixed.indexOf(retained.get(i)));
                    // //             //System.out.println(line[0]+" is at ("+temp[0]+", "+temp[1]+")");
                    // //             System.out.println("Reversed "+line[4]);

                    //     }



                    // }
                }

                }
                //System.out.println("Resolved this cycle: "+(retained.size()-needs_fixed.size()));
                //-------------------------------------------------------------------------------------------------------------------\
                // for (int i = 0; i < dire_retained.size(); i++) {
                //     String[] line=dire_retained.get(i);
                //     if (coords.get(line[0])!=null){
                //     if (line[2].equals("between")){
                //          if (coords.get(line[0])!=null){
                //             if (coords.get(line[3])!=null & coords.get(line[5])!=null){
                //                 dire.remove(dire.indexOf(dire_retained.get(i)));
                //     //             //System.out.println("Theyre both null..");
                //                 break;
                //             }

                //             if (coords.get(line[3])==null & coords.get(line[5])==null){
                //                 //System.out.println("Theyre both null..");
                //                 break;
                //             }
                //             if (coords.get(line[3])!=null & coords.get(line[5])==null){
                //                 int xaxis= coords.get(line[0])[0]+(coords.get(line[0])[0]-coords.get(line[3])[0]);
                //                 int yaxis= coords.get(line[0])[1]+(coords.get(line[0])[1]-coords.get(line[3])[1]);
                //                 int[] temp={xaxis, yaxis};

                //                 coords.put(line[5], temp);
                //                 dire.remove(dire.indexOf(dire_retained.get(i)));
                //             }
                //             if (coords.get(line[3])==null & coords.get(line[5])!=null){
                //                 int xaxis= coords.get(line[0])[0]+(coords.get(line[0])[0]-coords.get(line[5])[0]);
                //                 int yaxis= coords.get(line[0])[1]+(coords.get(line[0])[1]-coords.get(line[5])[1]);
                //                 int[] temp={xaxis, yaxis};

                //                 coords.put(line[3], temp);
                //                 dire.remove(dire.indexOf(dire_retained.get(i)));
                //                 System.out.println("Reversed "+ line[3]);
                //             }
                //         }
                //         }

                //         if (line[3].equals("from")){
                //             //System.out.println("Hey its subtraction!");
                //                 String[] movement = line[2].split(",");

                //                 int xcoord=0;
                //                 int ycoord=0;

                //                 if (coords.get(line[0])!=null){

                //                 if (movement[0].substring(0, 1).equals("+")) {
                //                     xcoord=coords.get(line[0])[0]-Integer.valueOf(movement[0].substring(1, movement[0].length()));
                //                     //System.out.println(Integer.valueOf(movement[0].substring(1, movement[0].length())));
                //                     //System.out.println(coords.get(line[4])[0]);
                //                 }

                //                 if (movement[0].substring(0, 1).equals("-")) {
                //                     xcoord=coords.get(line[0])[0]+Integer.valueOf(movement[0].substring(1, movement[0].length()));
                //                     //System.out.println(Integer.valueOf(movement[0].substring(1, movement[0].length())));
                //                     //System.out.println(coords.get(line[4])[0]);
                //                 }

                //                 if (movement[1].substring(0, 1).equals("+")) {
                //                     ycoord=coords.get(line[0])[1]-Integer.valueOf(movement[1].substring(1, movement[1].length()));
                //                     //System.out.println(Integer.valueOf(movement[1].substring(1, movement[1].length())));
                //                     //System.out.println(coords.get(line[4])[1]);
                //                 }

                //                 if (movement[1].substring(0, 1).equals("-")) {
                //                     ycoord=coords.get(line[0])[1]+Integer.valueOf(movement[1].substring(1, movement[1].length()));
                //                     //System.out.println(Integer.valueOf(movement[1].substring(1, movement[1].length())));
                //                     //System.out.println(coords.get(line[4])[1]);
                //                 }
                //             }

                //                 int[] temp={xcoord, ycoord};
                //                 coords.put(line[4], temp);
                //                 dire.remove(dire.indexOf(dire_retained.get(i)));
                //                 //System.out.println(line[0]+" is at ("+temp[0]+", "+temp[1]+")");
                //                 System.out.println("Reversed "+line[4]);

                //         }
                //     }
                //     else {
                //         if (line[2].equals("at")) {
                //             int[] temp={Integer.valueOf(line[3].split(",")[0]), Integer.valueOf(line[3].split(",")[1])};
                //             coords.put(line[0], temp);
                //             dire.remove(dire.indexOf(dire_retained.get(i)));
                //             //System.out.println(line[0]+" is at ("+temp[0]+", "+temp[1]+")");
                //         }

                //         if (line[2].equals("between")){
                //             if (coords.get(line[3])!=null & coords.get(line[5])!=null){
                //                 int[] temp={(coords.get(line[3])[0]+coords.get(line[5])[0])/2, (coords.get(line[3])[1]+coords.get(line[5])[1])/2};
                //                 coords.put(line[0], temp);
                //                 dire.remove(dire.indexOf(dire_retained.get(i)));
                //                 //System.out.println(line[0]+" is at ("+temp[0]+", "+temp[1]+")");

                //             }
                //         }

                //         if (line[3].equals("from")){
                //             if (coords.get(line[4])!=null){
                //                 String[] movement = line[2].split(",");

                //                 int xcoord=0;
                //                 int ycoord=0;

                //                 if (movement[0].substring(0, 1).equals("+")) {
                //                     xcoord=coords.get(line[4])[0]+Integer.valueOf(movement[0].substring(1, movement[0].length()));
                //                     //System.out.println(Integer.valueOf(movement[0].substring(1, movement[0].length())));
                //                     //System.out.println(coords.get(line[4])[0]);
                //                 }

                //                 if (movement[0].substring(0, 1).equals("-")) {
                //                     xcoord=coords.get(line[4])[0]-Integer.valueOf(movement[0].substring(1, movement[0].length()));
                //                     //System.out.println(Integer.valueOf(movement[0].substring(1, movement[0].length())));
                //                     //System.out.println(coords.get(line[4])[0]);
                //                 }

                //                 if (movement[1].substring(0, 1).equals("+")) {
                //                     ycoord=coords.get(line[4])[1]+Integer.valueOf(movement[1].substring(1, movement[1].length()));
                //                     //System.out.println(Integer.valueOf(movement[1].substring(1, movement[1].length())));
                //                     //System.out.println(coords.get(line[4])[1]);
                //                 }

                //                 if (movement[1].substring(0, 1).equals("-")) {
                //                     ycoord=coords.get(line[4])[1]-Integer.valueOf(movement[1].substring(1, movement[1].length()));
                //                     //System.out.println(Integer.valueOf(movement[1].substring(1, movement[1].length())));
                //                     //System.out.println(coords.get(line[4])[1]);
                //                 }

                //                 int[] temp={xcoord, ycoord};
                //                 coords.put(line[0], temp);
                //                 dire.remove(dire.indexOf(dire_retained.get(i)));
                //                 //System.out.println(line[0]+" is at ("+temp[0]+", "+temp[1]+")");

                //         }
                //     } }
                    

                // }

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
        if (coords.get("X")!=null){
        //System.out.println(coords.get("X")[0]);
        //System.out.println(coords.get("X")[1]);
        System.out.println("it says x isnt null");
        }

        return coords.get("SHOVEL");
    }

    public static void main(String[] args) {
        DaySeven real=new DaySeven("Day7\\input.txt");
        DaySeven test= new DaySeven("Day7\\test.txt");

        int[] testresult=test.find_shovel();
        int[] result=real.find_shovel();


        System.out.println("This should be 10185,137970: "+testresult[0]+", "+ testresult[1]);
        System.out.println("Shovel Location: "+result[0]+", "+ result[1]);
    }

}
