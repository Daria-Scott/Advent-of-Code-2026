package Day1;
//Not sure what this means but vscode gave it to me when I made the file sooo
// I assume you are referring to the java.io.* ? If so, then you are importing everything 
// from the java io library, which is how you are reading in File. The same for util. the 
// astrisk * is called the wildcard character and reprsents "everything"
import java.io.*;
import java.util.*;

public class DayOnePartOne {
    public static void main(String[] args) {
        System.out.println("Wahoo");

        HashMap<Integer, Integer> counter = new HashMap();
        ArrayList<Integer> usedkeys=new ArrayList<>();
        //See! Look! I'm using a hashmap!
        //I think this is also like an appropriate usecase too
        //Key is the number, value is appearances 
        int dohickey=0;


        File i=new File("Day1/PartOneInput.txt");
        try(Scanner s = new Scanner(i)){
            //Integer.parseInt(s);
            int num;
            int[] winners={1, 1, 1};
            int[] winnersCounts={0, 0,0};

            int[] losers={1, 1, 1};
            int[] losersCounts={100, 100, 100};

            //int runnerupcount=10000;
            //int runnerup=1;


            while (s.hasNextLine()){
                dohickey++;
                num=Integer.parseInt(s.nextLine());


                if (counter.get(num)==null){
                    counter.put(num, 1);
                    usedkeys.add(num);
                }
                else{
                    //We dont need more than two duplicates
                    //if (dupes.get(nums[i]).size()<2){
                    //    dupes.get(nums[i]).add(i);
                    //}

                    counter.put(num, counter.get(num)+1);
                }

                //This is a stupid implementation but itll do
                int temp= counter.get(num);

                boolean doit=true;
                for (int a =0; a<3; a++){
                    if (num==winners[a]){
                        doit=false;
                        winnersCounts[a]=temp;

                    }
                }
                if (doit){
                    for (int a=0; a<3; a++){

                        if (temp>winnersCounts[a]){
                            winners[a]=num;
                            winnersCounts[a]=temp;
                            a=100000;
                        }

                    }
                }

                //-------------------------LOSERS------------------------------------
                //So like this is the majority of my part 2 code
                //I know the file says part 1 but hush 

                //for (int a =0; a<3; a++){
                //    if (num==winners[a]){
                //        losersCounts[a]=runnerupcount;
                //        losers[a]=runnerup;
                //        runnerupcount=

                //    }
                //}

                //doit=true;
                
                //for (int a=0; a<3; a++){

                //    if (temp<losersCounts[a]){
                //        losers[a]=num;
                //        losersCounts[a]=temp;
                //        a=100000;
                //        doit=false;
                //        }
                //    }
                
                //    if (doit){
                //        if (temp<runnerupcount){
                //            runnerupcount=temp;
                //            runnerup=num;
                //        }

                //    }

                //Sigh my fancy implementation doesnt work for this I guess I'll do some ekum bokum hurr durr code instead

                //I thought my fancy hashmap would let me get out of this
                //If I knew that I was going to end up here like a DOG then I'd have implemented my part 1 differently

            }
        
        for (int a =0; a<usedkeys.size(); a++){
            num=usedkeys.get(a);
            int temp=counter.get(num);
                    for (int b=0; b<3; b++){
                        if (temp<losersCounts[b]){
                            System.out.println("GUYSSS IM GETTING RID OF "+losersCounts[b]);
                            //Ah, that would be why
                            int banished=losers[b];
                            int banishedcount=losersCounts[b];
                            losersCounts[b]=temp;
                            losers[b]=num;
                            for (int c=0; c<3; c++){
                                if (banishedcount<losersCounts[c]){
                                    int banished2=losers[c];
                                    int baninishedcount2=losersCounts[c];
                                    losersCounts[c]=banishedcount;
                                    losers[c]=banished;
                                    

                                    for (int d=0; d<3; d++){
                                        if (baninishedcount2<losersCounts[d]){
                                        losersCounts[d]=baninishedcount2;
                                        losers[d]=banished2;

                                        }
                                    }

                                }
                            }

                            b=10000;
                        }
                    }

                }

        System.out.println("The winners are:");
        for (int a =0; a<3; a++){
            System.out.println(winners[a]+" With a count of: "+winnersCounts[a]);
        }

        int temp=1;
        System.out.println("\nThe losers are:");
        for (int a =0; a<3; a++){
            System.out.println(losers[a]+" With a count of: "+losersCounts[a]);
            temp=temp*losers[a];

        }
        System.out.println(dohickey);
        System.out.println("Also copy and paste this you bum "+ temp);


        }
        catch(FileNotFoundException e){
            System.out.println("Look it insists I deal with this error or it throws a hissyfit");
    

        }

        System.out.println("Welp, it survived that!");
    }
}
