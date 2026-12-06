package Day3;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Collectors;

public class DayThree {
    //Today's grand goal is to not write some of the worst code of my life unlike yesterday
    File input;
    ArrayList<ArrayList<Integer>> xaxis=new ArrayList<ArrayList<Integer>>();
    ArrayList<ArrayList<Integer>> yaxis=new ArrayList<ArrayList<Integer>>();
    ArrayList<ArrayList<Boolean>> wholegrid=new ArrayList<ArrayList<Boolean>>();

    public DayThree(String path){
        input=new File(path);
        ReinitTrees();
    }

    private void ReinitTrees(){
        xaxis=new ArrayList<ArrayList<Integer>>();
        yaxis=new ArrayList<ArrayList<Integer>>();
        int yindex=-1;
        try(Scanner s = new Scanner(input)){
            while (s.hasNextLine()){
                String currentline=s.nextLine();
                yindex++;
                yaxis.add(new ArrayList<Integer>());
                wholegrid.add(new ArrayList<>());

                for (int i=0; i<currentline.length(); i++){
                    if (yindex==0){
                        xaxis.add(new ArrayList<Integer>());
                    }
                    String current=Character.toString(currentline.charAt(i));
                    wholegrid.get(yindex).add(current.equals("#"));
                    if (current.equals("#")){
                        xaxis.get(i).add(yindex);
                        yaxis.get(yindex).add(i);
                    }



                }
            }

            //Tests

            //System.out.println("X-wise test");
            //for (int i=0; i<xaxis.size(); i++) {
            //    for (int a=0; a<xaxis.get(i).size(); a++){
            //The x and y are swapped for this output message
            //        System.out.println("Tree at: ("+i+", "+xaxis.get(i).get(a)+")");
            //    }
            //}

            //System.out.println("Y-wise test");
            //for (int i=0; i<yaxis.size(); i++) {
            //    for (int a=0; a<yaxis.get(i).size(); a++){
            //The x and y are swapped for this output message
            //        System.out.println("Tree at: ("+yaxis.get(i).get(a)+", "+i+")");
            //    }
            //}

        }
        catch(FileNotFoundException e){
            System.out.println("Look it insists I deal with this error or it throws a hissyfit");
        }

    }

    public int CountSquares(){
        int count=0;


        //We will be REMOVING completed trees from the following lists
        //ArrayList<ArrayList<Integer>> xaxiscopy=new ArrayList<ArrayList<Integer>>(xaxis);
        //ArrayList<ArrayList<Integer>> yaxiscopy=new ArrayList<ArrayList<Integer>>(yaxis);

        //This method could and probably should be written recursivley but I dont want to

        for (int i=0; i<xaxis.size(); i++){
            for (int a=0; a<xaxis.get(i).size(); a++){
                //Valid horizontal corners to the down (so that we dont get repeats)
                for (int b=a+1; b<xaxis.get(i).size(); b++){
                    //Valid vertical corners right (So that we dont get repeats)
                    for (int c=i+1; c<xaxis.size(); c++) {
                        if (xaxis.get(c).contains(xaxis.get(i).get(b))& xaxis.get(c).contains(xaxis.get(i).get(a))){
                        //if (true){
                            //System.out.println(yaxis.get(c));
                            //System.out.println(xaxis.get(b));


                            //OH WAIT ITS GOT TO BE A *SQUARE* not a RECTANGLE
                            //Reading comprehension here baby
                            //Coulda made my life easier but whatever I can do a quick check here
                            if (xaxis.get(i).get(a)-xaxis.get(i).get(b)==i-c){
                                //This log message is formatted incorrectly, it can and will lie to you
                                //System.out.println("I think that that ("+i+", "+xaxis.get(i).get(a)+"), ("+i+", "+xaxis.get(i).get(b)+"), ("+c+", "
                                //+ xaxis.get(i).get(b)+"), ("+c+ ", "+xaxis.get(i).get(a)+") is a square");
                                count++;
                            }
                        }
                        
                    }
                }
            }

            }
            return count;

        }


    public int CountRotatedSquares(){
        int count=0;

        //Unfoutunatley, I need to redo my whole algo 

        ArrayList<ArrayList<Integer>> xaxiscopy=new ArrayList<ArrayList<Integer>>(xaxis);
        //ArrayList<ArrayList<Integer>> yaxiscopy=new ArrayList<ArrayList<Integer>>(yaxis);
        //ArrayList<ArrayList<Integer>> yaxiscopy=(ArrayList)yaxis.clone(); //I THOUGHT the above did this

        ArrayList<ArrayList<Integer>> yaxiscopy=new ArrayList<>();
        ArrayList<ArrayList<Boolean>> wholegridcopy=new ArrayList<ArrayList<Boolean>>(wholegrid);

        //Crashing out
        for (int i=0; i<yaxis.size();i++){
            yaxiscopy.add(new ArrayList<>());
            for (int x=0;x<yaxis.get(i).size();x++) {
                yaxiscopy.get(i).add(yaxis.get(i).get(x));
            }
        }

        boolean deletify=false;


        for (int i=0; i<yaxis.size(); i++){
            for (int x=0; x<yaxis.get(i).size(); x++){
                //System.out.println("Looping");
                if (yaxiscopy.get(i).indexOf((Integer)yaxis.get(i).get(x))!=-1){
                    yaxiscopy.get(i).remove(yaxiscopy.get(i).indexOf((Integer)yaxis.get(i).get(x))); //This will be done after we do this NEXT loopcycle so this will prevent dupes
                    wholegridcopy.get(i).set(yaxis.get(i).get(x),false);
                    //System.out.println(wholegridcopy); 
                }
                
                for (int a=0; a<yaxiscopy.size(); a++){
                    for (int b=0; b<yaxiscopy.get(a).size(); b++){
                        deletify=false;
                        int rise=i-a; 
                        //System.out.println(a+" "+b+" "+i+" "+x);
                        //System.out.println(yaxis.get(i));
                        int run=yaxis.get(i).get(x)-yaxiscopy.get(a).get(b);
                        if (wholegridcopy.get(0).size()<yaxis.get(i).get(x)+rise& yaxis.get(i).get(x)+rise>-1
                            & yaxiscopy.get(a).get(b)+rise<wholegridcopy.get(0).size() & yaxiscopy.get(a).get(b)+rise>-1
                        & i-run<wholegridcopy.size() &i-run>-1
                        & a-run<wholegridcopy.size() &a-run>-1){
                                                    //System.out.println("First clear!");
                            if(wholegridcopy.get(i-run).get(yaxis.get(i).get(x)+rise)& wholegridcopy.get(a-run).get(yaxis.get(a).get(b)+rise)){
                                count++;
                                System.out.println(a+" "+b+" "+i+" "+x);
                                deletify=true;
                            }

                        }
                        if (yaxis.get(i).get(x)-rise>-1& yaxis.get(i).get(x)-rise<wholegridcopy.get(0).size()& 
                        yaxiscopy.get(a).get(b)-rise>-1 & yaxiscopy.get(a).get(b)-rise<wholegridcopy.get(0).size()
                        & i+run>-1&i+run<wholegridcopy.size()  
                        & a+run>-1 &a+run<wholegridcopy.size()
                    ){
                        //System.out.println("First clear!");
                            if(wholegridcopy.get(i+run).get(yaxis.get(i).get(x)-rise)& wholegridcopy.get(a+run).get(yaxis.get(a).get(b)-rise)){
                                count++;
                                //System.out.println(a+" "+b+" "+i+" "+x);
                                deletify=true;
                            }

                        }
                    //if (deletify){ 
                    //    yaxiscopy.get(a).remove(b);
                    //}
                    }
                }

            }
        }


        return count;
    }


    public static void main(String[] args) {
        DayThree real=new DayThree("Day3\\Input.txt");
        //System.out.println("For the Input file, I have gotten: "+real.CountSquares()+" Squares");
        System.out.println("For the Input file, I have gotten: "+real.CountRotatedSquares()+" Squares");

        //Tests
        DayThree testOne=new DayThree("Day3\\OneSquare.txt");
        DayThree testTwo=new DayThree("Day3\\TwoSquare.txt");
        DayThree testThirty=new DayThree("Day3\\ThirtySquare.txt");

        //System.out.println("This should be 1: " +testOne.CountSquares());
        //System.out.println("This should be 2: " +testTwo.CountSquares());
        //System.out.println("This should be 30: " +testThirty.CountRotatedSquares());

        DayThree testrot =new DayThree("Day3\\OneRotSquare.txt");
        DayThree testrot5 =new DayThree("Day3\\FiveRot.txt");
        DayThree testrot6 =new DayThree("Day3\\SixRot.txt");
        DayThree testrot196 =new DayThree("Day3\\OneNinetySixRot.txt");
        DayThree testrot6_2= new DayThree("Day3\\SixNormalStyle.txt");
        System.out.println("This should be 1: " +testrot.CountRotatedSquares());
        System.out.println("This should be 5: " +testrot5.CountRotatedSquares());
        System.out.println("This should be 6: " +testrot6.CountRotatedSquares());
        System.out.println("This should ALSO be 6: " +testrot6_2.CountRotatedSquares());
        System.out.println("This should be 196: " +testrot196.CountRotatedSquares());



        System.out.println();
    }

}
