package Day4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DayFour {
    File input;
    String[] roygbiv={"r","o","y","g","b","v"};


    public DayFour(String path){
        input=new File(path);
    }

    public int barcode_print(){
        int count=0;

        //Every line is it's own barcode
        try(Scanner s = new Scanner(input)){
            while (s.hasNextLine()){
                String barcode=s.nextLine();
                barcode=barcode.replace("?", "-");
                //Its giving recursion, however, I do not care
                for (int i=1; i<=barcode.length(); i++){
                    String base = barcode.substring(0, i);
                    //System.out.println("Hi I'm "+barcode);
                    boolean doit=true;
                    for (int a =1; a<(int)barcode.length()/i; a++){
                        doit=true;
                        //? not implemented yet


                        while(base.indexOf('-')!=-1){
                            if(barcode.charAt(base.indexOf('-')+a*i)=='-'){
                                base=base.substring(0,base.indexOf('-'))+'A'+base.substring(base.indexOf('-')+1);
                            }
                            else{
                                base=base.substring(0,base.indexOf('-'))+barcode.charAt(base.indexOf('-')+a*i)+base.substring(base.indexOf('-')+1);
                            }
                        }
                        base=base.replace("A", "-");
                        //if (base.contains("-")){
                        //    String[] parts=base.split((String)"-"); //Stupid regex getting in my buisness
                        //    int currentindex=0;
                        //    for (int b=0; b<parts.length; b++){
                        //        currentindex=parts[b].length()+currentindex;
                        //        base=base.substring(0, currentindex)+barcode.substring((i*a)+currentindex, (i*a)+currentindex+1)+base.substring(currentindex+1);
                        //        //This should reassemble base without ?
                        //        System.out.println(base);
                        //    }


                        //}

                        String lookinat=barcode.substring((i*a), (i*(a+1)));


                        while(lookinat.indexOf('-')!=-1){
                            if(base.charAt(lookinat.indexOf('-'))=='-'){
                                lookinat=lookinat.substring(0,lookinat.indexOf('-'))+'A'+lookinat.substring(lookinat.indexOf('-')+1);
                            }
                            else{
                                lookinat=lookinat.substring(0,lookinat.indexOf('-'))+base.charAt(lookinat.indexOf('-'))+lookinat.substring(lookinat.indexOf('-')+1);
                            }
                        }
                        lookinat=lookinat.replace("A", "-");

                        //if (lookinat.contains("-")){
                        //    String[] parts=lookinat.split((String)"-"); //Stupid regex getting in my buisness
                        //    int currentindex=0;
                        //    for (int b=0; b<parts.length; b++){
                        //        currentindex=parts[b].length()+currentindex;
                        //        lookinat=lookinat.substring(0, currentindex)+base.substring(currentindex, currentindex+1)+lookinat.substring(currentindex+1);
                        //        //This should reassemble base without ?
                        //        System.out.println(lookinat);
                        //    }


                        //}

                        if (!lookinat.equals(base))
                        {
                            //System.out.println("INCORRENCT");
                            doit=false;
                            break;
                        }
                    }
                    //If prev made it through all its loops
                    if (doit){
                        //System.out.println(barcode+" And its looper is: "+ base);
                        if (barcode.length()%i==0){
                            count=count+i;
                            //System.out.println(barcode+" And its looper is: "+ base);
                            //System.out.println(barcode+ " SHOULD BE DONE");
                            break;
                        }
                        else{
                        String lookinat=barcode.substring(barcode.length()-(barcode.length()%i),barcode.length());


                        while(lookinat.indexOf('-')!=-1){
                            if(base.charAt(lookinat.indexOf('-'))=='-'){
                                lookinat=lookinat.substring(0,lookinat.indexOf('-'))+'A'+lookinat.substring(lookinat.indexOf('-')+1);
                            }
                            else{
                                lookinat=lookinat.substring(0,lookinat.indexOf('-'))+base.charAt(lookinat.indexOf('-'))+lookinat.substring(lookinat.indexOf('-')+1);
                            }
                        }
                        lookinat=lookinat.replace("A", "-");

                        while(base.indexOf('-')!=-1){
                            if(base.indexOf('-')>lookinat.length()-1||lookinat.charAt(base.indexOf('-'))=='-'){
                                base=base.substring(0,base.indexOf('-'))+'A'+base.substring(base.indexOf('-')+1);
                            }
                            else{
                                base=base.substring(0,base.indexOf('-'))+lookinat.charAt(base.indexOf('-'))+base.substring(base.indexOf('-')+1);
                            }
                        }
                        base=base.replace("A", "-");


                            if(base.substring(0, barcode.length()%i)
                            .equals(lookinat)){
                            //Barcode complete!
                            //System.out.println(barcode+" And its looper is: "+ base);
                            count=count+i;
                            //System.out.println(barcode+ " SHOULD BE DONE");
                            break;
                            }
                        }

                    }



                }
            }
        }
        catch(FileNotFoundException e){
            System.out.println("Look it insists I deal with this error or it throws a hissyfit");
        }


        return count;
    }

    public int big_ol_barcode(){
        int count=0;
        String barcode="";

        //Every line is it's own barcode
        try(Scanner s = new Scanner(input)){
            while (s.hasNextLine()){
                barcode=barcode+s.nextLine();
            }
            
        }
        catch(FileNotFoundException e){
            System.out.println("Look it insists I deal with this error or it throws a hissyfit");
        }

                //String barcode=s.nextLine();
                barcode=barcode.replace("?", "-");
                //Its giving recursion, however, I do not care
                for (int i=1; i<=barcode.length(); i++){
                    String base = barcode.substring(0, i);
                    //System.out.println("Hi I'm "+barcode);
                    boolean doit=true;
                    for (int a =1; a<(int)barcode.length()/i; a++){
                        doit=true;
                        //? not implemented yet


                        while(base.indexOf('-')!=-1){
                            if(barcode.charAt(base.indexOf('-')+a*i)=='-'){
                                base=base.substring(0,base.indexOf('-'))+'A'+base.substring(base.indexOf('-')+1);
                            }
                            else{
                                base=base.substring(0,base.indexOf('-'))+barcode.charAt(base.indexOf('-')+a*i)+base.substring(base.indexOf('-')+1);
                            }
                        }
                        base=base.replace("A", "-");
                        //if (base.contains("-")){
                        //    String[] parts=base.split((String)"-"); //Stupid regex getting in my buisness
                        //    int currentindex=0;
                        //    for (int b=0; b<parts.length; b++){
                        //        currentindex=parts[b].length()+currentindex;
                        //        base=base.substring(0, currentindex)+barcode.substring((i*a)+currentindex, (i*a)+currentindex+1)+base.substring(currentindex+1);
                        //        //This should reassemble base without ?
                        //        System.out.println(base);
                        //    }


                        //}

                        String lookinat=barcode.substring((i*a), (i*(a+1)));


                        while(lookinat.indexOf('-')!=-1){
                            if(base.charAt(lookinat.indexOf('-'))=='-'){
                                lookinat=lookinat.substring(0,lookinat.indexOf('-'))+'A'+lookinat.substring(lookinat.indexOf('-')+1);
                            }
                            else{
                                lookinat=lookinat.substring(0,lookinat.indexOf('-'))+base.charAt(lookinat.indexOf('-'))+lookinat.substring(lookinat.indexOf('-')+1);
                            }
                        }
                        lookinat=lookinat.replace("A", "-");

                        //if (lookinat.contains("-")){
                        //    String[] parts=lookinat.split((String)"-"); //Stupid regex getting in my buisness
                        //    int currentindex=0;
                        //    for (int b=0; b<parts.length; b++){
                        //        currentindex=parts[b].length()+currentindex;
                        //        lookinat=lookinat.substring(0, currentindex)+base.substring(currentindex, currentindex+1)+lookinat.substring(currentindex+1);
                        //        //This should reassemble base without ?
                        //        System.out.println(lookinat);
                        //    }


                        //}

                        if (!lookinat.equals(base))
                        {
                            //System.out.println("INCORRENCT");
                            doit=false;
                            break;
                        }
                    }
                    //If prev made it through all its loops
                    if (doit){
                        //System.out.println(barcode+" And its looper is: "+ base);
                        if (barcode.length()%i==0){
                            count=count+i;
                            //System.out.println(barcode+" And its looper is: "+ base);
                            //System.out.println(barcode+ " SHOULD BE DONE");
                            break;
                        }
                        else{
                        String lookinat=barcode.substring(barcode.length()-(barcode.length()%i),barcode.length());


                        while(lookinat.indexOf('-')!=-1){
                            if(base.charAt(lookinat.indexOf('-'))=='-'){
                                lookinat=lookinat.substring(0,lookinat.indexOf('-'))+'A'+lookinat.substring(lookinat.indexOf('-')+1);
                            }
                            else{
                                lookinat=lookinat.substring(0,lookinat.indexOf('-'))+base.charAt(lookinat.indexOf('-'))+lookinat.substring(lookinat.indexOf('-')+1);
                            }
                        }
                        lookinat=lookinat.replace("A", "-");

                        while(base.indexOf('-')!=-1){
                            if(base.indexOf('-')>lookinat.length()-1||lookinat.charAt(base.indexOf('-'))=='-'){
                                base=base.substring(0,base.indexOf('-'))+'A'+base.substring(base.indexOf('-')+1);
                            }
                            else{
                                base=base.substring(0,base.indexOf('-'))+lookinat.charAt(base.indexOf('-'))+base.substring(base.indexOf('-')+1);
                            }
                        }
                        base=base.replace("A", "-");


                            if(base.substring(0, barcode.length()%i)
                            .equals(lookinat)){
                            //Barcode complete!
                            //System.out.println(barcode+" And its looper is: "+ base);
                            count=count+i;
                            //System.out.println(barcode+ " SHOULD BE DONE");
                            break;
                            }
                        }

                    }



                }
            
        //}


        return count;
    }


    public static void main(String[] args) {
        System.out.println("Yipie");
        DayFour questionless= new DayFour("Day4\\Questionless.txt");
        DayFour questionable= new DayFour("Day4\\Questionable.txt");


        System.out.println("This should be 11... I think: "+questionless.barcode_print());
        System.out.println("This should be 14... I think: "+questionable.barcode_print());

        DayFour lookinfor= new DayFour("Day4\\input.txt");
        System.out.println("The value that I have gotten for the input if: "+lookinfor.barcode_print());
        System.out.println("The value that I have gotten for the input if: "+lookinfor.big_ol_barcode());
    }

}
