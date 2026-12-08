package Day5;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class Day5 {
    File input;
    HashMap<Integer, Integer> gotten;
    String[] buttons;

    public Day5(String path){
        input=new File(path);

        //Hopefully thisll help get the crud off the stack

        try(Scanner s = new Scanner(input)){
            buttons=s.nextLine().split(" ");
            //current_sum=push_all_buttons_screenspace(0, buttons, 0, buttonpress, current_sum);

        }
        catch(FileNotFoundException e){
            System.out.println("Look it insists I deal with this error or it throws a hissyfit");
        }
        //return current_sum;
    }

    public int stupid_microwave(int buttonpress){
        int current_sum=0;
        gotten=new HashMap<>();

        try(Scanner s = new Scanner(input)){
            String[] buttons=s.nextLine().split(" ");
            current_sum=push_all_buttons(0, buttons, 0, buttonpress, current_sum);

        }
        catch(FileNotFoundException e){
            System.out.println("Look it insists I deal with this error or it throws a hissyfit");
        }
        return current_sum;
    }

    //Argggg this is entrappment are you going to make me do recursion? Because obvs part two is gonna be "Ohhh now we press 10000 buttons"
    public int push_all_buttons(int current_num, String[] buttons, int current_loop, int max_loop, int summy){
        int current_sum=summy;

        //Update the number at the start to allow for stopping before max buttonpresses
         if (gotten.get(current_num)==null){
            current_sum=current_sum+current_num;
            gotten.put(current_num, 0); //This hashmap doesnt like even need a value I dont care
            System.out.println("Cool Unique number I just found!: "+current_num);
        }

        if (current_loop>=max_loop){
            return current_sum;
        }

        for (int i=0; i<buttons.length; i++){

            //Simply [A]
            if (buttons[i].length()==3){
                if (current_num==0){
                    //int number=Integer.valueOf(buttons[i].substring(1, 2));

                    //Overwriting this should be fine because I am passing it in 
                    current_sum=push_all_buttons(Integer.valueOf(buttons[i].substring(1,2)), buttons, current_loop+1, max_loop, current_sum);
                }
                else{
                    current_sum=push_all_buttons(Integer.valueOf(current_num+buttons[i].substring(1,2)), buttons, current_loop+1, max_loop, current_sum);
                }

            }

            //[*A]
            if (buttons[i].substring(1, 2).equals("*")){
                current_sum=push_all_buttons(current_num*Integer.valueOf(buttons[i].substring(2, 3)), buttons, current_loop+1, max_loop, current_sum);
            }

            //[/A]
            if (buttons[i].substring(1, 2).equals("/")){
                current_sum=push_all_buttons((int)current_num/Integer.valueOf(buttons[i].substring(2, 3)), buttons, current_loop+1, max_loop, current_sum);
            }

            if (buttons[i].substring(2, 3).equals("-")){
                //String temp=(""+current_num).replace(buttons[i].charAt(0), buttons[i].charAt(3));

                //System.out.println("Okay, this command, "+buttons[i]+ " Has changed "+current_num+ " to "+Integer.valueOf((""+current_num).replace(buttons[i].charAt(0), buttons[i].charAt(3))));
                current_sum=push_all_buttons(Integer.valueOf((""+current_num).replace(buttons[i].charAt(1), buttons[i].charAt(4))), buttons, current_loop+1, max_loop, current_sum);
            }

            if (buttons[i].equals("[oct]")){
                //APPARENTLY java has an octal conversion function so I dont have to write this myself. Wahoo!
                current_sum=push_all_buttons((int)Integer.valueOf(Integer.toOctalString(current_num)), buttons, current_loop+1, max_loop, current_sum);

            }

            if (buttons[i].equals("[bksp]")){
                current_sum=push_all_buttons((int)current_num/10, buttons, current_loop+1, max_loop, current_sum);
            }
            //Have I like... tested this? 

            //...
            //...
            //...

            //...no...
            //We are going to hope that it works and doesnt crash my computer mmmmkay

            //Okay that like worked shockingly well
            //I'm just missing 89


        }

        return current_sum;
    }



    //Dangit. I *almost* guessed part two right <--Wasnt even close

    public int stupid_microwave_screenspace(int buttonpress){
        int current_sum=0;
        gotten=new HashMap<>();

        try(Scanner s = new Scanner(input)){
            String[] buttons=s.nextLine().split(" ");
            current_sum=push_all_buttons_screenspace(0, current_sum, 0);

        }
        catch(FileNotFoundException e){
            System.out.println("Look it insists I deal with this error or it throws a hissyfit");
        }
        return current_sum;
    }

    public int push_all_buttons_screenspace(int current_num, int summy, int current_loop){
        int current_sum=summy;

        //HOLY BALLS IT ACTUALLY NEEDS TO LOOP THAT MANY TIMES???? NO WONDER I WAS GETTING A STACK OVERFLOW
        if (current_num>9999){//||current_loop>2600){
            return current_sum;
        }

        //Update the number at the start to allow for stopping before max buttonpresses
         if (gotten.get(current_num)==null){
            current_sum=current_sum+current_num;
            gotten.put(current_num, 0); //This hashmap doesnt like even need a value I dont care
            //System.out.println("Cool Unique number I just found!: "+current_num);
        }

        for (int i=0; i<buttons.length; i++){

            //Simply [A]
            if (buttons[i].length()==3){
                if (current_num==0){
                    //int number=Integer.valueOf(buttons[i].substring(1, 2));

                    //Overwriting this should be fine because I am passing it in 

                    int thingy=Integer.valueOf(buttons[i].substring(1,2));

                    if (thingy!=current_num&(gotten.get(thingy)==null ||thingy>current_num)){
                    current_sum=push_all_buttons_screenspace(Integer.valueOf(buttons[i].substring(1,2)), current_sum, current_loop+1);}
                }
                else{
                    int thingy=Integer.valueOf(current_num+buttons[i].substring(1,2));
                    if (thingy!=current_num&(gotten.get(thingy)==null ||thingy>current_num)){
                    current_sum=push_all_buttons_screenspace(Integer.valueOf(current_num+buttons[i].substring(1,2)), current_sum, current_loop+1);}
                }

            }

            //[*A]
            if (buttons[i].substring(1, 2).equals("*")){
                int thingy=current_num*Integer.valueOf(buttons[i].substring(2, 3));
                if (thingy!=current_num&(gotten.get(thingy)==null ||thingy>current_num)){
                current_sum=push_all_buttons_screenspace(current_num*Integer.valueOf(buttons[i].substring(2, 3)), current_sum, current_loop+1);
                }
            }

            //[/A]
            if (buttons[i].substring(1, 2).equals("/")){
                int thingy=(int)current_num/Integer.valueOf(buttons[i].substring(2, 3));
                if (thingy!=current_num&(gotten.get(thingy)==null ||thingy>current_num)){
                current_sum=push_all_buttons_screenspace((int)current_num/Integer.valueOf(buttons[i].substring(2, 3)), current_sum, current_loop+1);
                }
            }

            if (buttons[i].substring(2, 3).equals("-")){
                //String temp=(""+current_num).replace(buttons[i].charAt(0), buttons[i].charAt(3));

                //System.out.println("Okay, this command, "+buttons[i]+ " Has changed "+current_num+ " to "+Integer.valueOf((""+current_num).replace(buttons[i].charAt(0), buttons[i].charAt(3))));
                int thingy=Integer.valueOf((""+current_num).replace(buttons[i].charAt(1), buttons[i].charAt(4)));
                if (thingy!=current_num&(gotten.get(thingy)==null ||thingy>current_num)){
                current_sum=push_all_buttons_screenspace(Integer.valueOf((""+current_num).replace(buttons[i].charAt(1), buttons[i].charAt(4))), current_sum, current_loop+1);
                }
            }

            if (buttons[i].equals("[oct]")){
                //APPARENTLY java has an octal conversion function so I dont have to write this myself. Wahoo!
                int thingy=(int)Integer.valueOf(Integer.toOctalString(current_num));
                if (thingy!=current_num&(gotten.get(thingy)==null ||thingy>current_num)){
                current_sum=push_all_buttons_screenspace((int)Integer.valueOf(Integer.toOctalString(current_num)), current_sum, current_loop+1);
                }

            }

            if (buttons[i].equals("[bksp]")){
                int thingy=(int)current_num/10;
                if (thingy!=current_num&(gotten.get(thingy)==null ||thingy>current_num)){
                current_sum=push_all_buttons_screenspace((int)current_num/10, current_sum, current_loop+1);
                }
            }
            //ya girl is getting a stack overflow but tbh this should be fine
            //Okay nevermind it is NOT fine

        }

        return current_sum;
    }



    public static void main(String[] args) {
        System.out.println("Yahooo");
        Day5 known= new Day5("Day5\\KnownMicrowave.txt");
        //Changing this to an absolute path because screw me 
        //Day5 known= new Day5(".\\KnownMicrowave.txt");

        //System.out.println("This should be 4268: "+known.stupid_microwave(3));
        System.out.println("This should be 35332647: "+known.stupid_microwave_screenspace(3));



        Day5 input= new Day5("Day5\\input.txt");
        //System.out.println("Value From Input: "+input.stupid_microwave(3));
        System.out.println("Value From Input: "+input.stupid_microwave_screenspace(3));




        //I AM SO MAD I NEEDED TO MAKE A LAUNCH.JSON FILE IN ORDER TO GIVE THIS STACK ENOUGH MEMORY FOR THIS ARGGGGGGGGGGG
    }

}
