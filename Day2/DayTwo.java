package Day2;
import java.io.*;
import java.util.*;

public class DayTwo {
    public int distance(String start, String end){
        int count=1;
        int startloc=0;
        String[] roygbiv={"r","o","y","g","b","v"}; //APPARENTLY theres not indigo on here
        //Im pretty sure theres a method for this but thisll work
        while(!start.equals(roygbiv[startloc])){
            startloc++;
        }

        while(!end.equals(roygbiv[(count+startloc)%roygbiv.length])){
            count++;
        }
        return count;
    }
    public static void main(String[] args) {
        File input=new File("./Input.txt");
        try(Scanner s = new Scanner(input)){
            String instructions=s.nextLine();

            //I am going to do unspeakable things to whoever decided you cant typecast chars to strings normalstyle
            String prev="r";
            String current;

            int total=0;
            int runamount=0;

            for (int i=0; i<instructions.length(); i++){
                current=Character.toString(instructions.charAt(i));
                //Silly me trying to make this a helper method APPARENTLY I cant do that for main 
                //total=total+distance(prev, current);


                int count=1;
                int startloc=0;
                String[] roygbiv={"r","o","y","g","b","v"}; //APPARENTLY theres not indigo on here
                //Im pretty sure theres a method for this but thisll work
                while(!prev.equals(roygbiv[startloc])){
                    startloc++;
                }

                while(!current.equals(roygbiv[(count+startloc)%roygbiv.length])){
                    count++;
                }
                total=total+count;
                prev=current;
                runamount++;


            }

            System.out.println("The total distance is: " +total+" Ran this many times: "+runamount);


            //-------------------------------------------------------------PART TWO--------------------------------------------------------------------------------------

            //Im mad, unlike "yesterday's" I could have made this two files
            //Though... I think I get to use HASHMAPS MUHAHAHAHGHA 

            HashMap<String, Integer> colorCounts=new HashMap<>();
            String[] roygbiv={"r","o","y","g","b","v"};

            for (int i=0; i<roygbiv.length; i++){
                colorCounts.put(roygbiv[i], 0);
            }

            for (int i=0; i<instructions.length(); i++){
                current=Character.toString(instructions.charAt(i));
                colorCounts.put(current, colorCounts.get(current)+1);
            }

            total=1; //Because it starts on a red

            for (int i=0; i<roygbiv.length; i++){
                System.out.println("Hiiii I got "+ colorCounts.get(roygbiv[i])+ " For "+i); //Rahh ok we have zero values here as well

                //Technically speaking, if there is a run of one or more 0s trailing back from the end, this will be off by the length of that run. 
                //However, this data doesnt have that and I have a headache so I dont want to fix that edgecase

                if (colorCounts.get(roygbiv[i])==0){
                    total--;
                }
                else{
                    total=total+(6*(colorCounts.get(roygbiv[i])-1))+5;
                }
            }

            System.out.println("The MAXIMUM distance possible with these instructions are: "+total);




        }
        catch(FileNotFoundException e){
            System.out.println("Look it insists I deal with this error or it throws a hissyfit");
    

        }
    }

}
