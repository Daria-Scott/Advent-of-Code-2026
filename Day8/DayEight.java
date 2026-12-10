package Day8;

public class DayEight {
    String seed;
    int start;
    int length;

    public DayEight(String pass_seed, int pass_start, int pass_length){
        seed=pass_seed;
        start=pass_start;
        length=pass_length;
    }

    public String password_gen(){
        String output=seed;
        int count = 1;

        while (output.length()<start+length){
            String grabber=output.substring(count-1, count+count-1);
            //I think there may be a string reversal method but whatever I'll just do this
            for (int i=0; i<grabber.length(); i++){
                output=output+grabber.substring(grabber.length()-i-1, grabber.length()-i);
            }
            count++;
            //System.out.println(output);

        }


        return output.substring(start-1, start+length-1);
    }

    public String password_gen_obnoxious(long additional, int chunks_len){
        String output=seed;
        int count = 1;

        long total_length=output.length();
        int chunks_in=0;

        //while (total_length<additional+start+length){
            //This takes a horrendeously long time to run I suspect that this is not what they wanted me to do

            //So I did the math, and at the rate this is going this would take several days nonstop to run. I ran this for more than an hour and I/m at 99999662700063/100000000000000
            //Oh no its worse than I thought lmao
            //As is itd take 35 years to run (Like yeah I could have moved more of my compute over the vscode to make it faster or something)
            //That is HILLARIOUSLY bad
            //Sigh I guess I'll write a real algorythm


            // while (output.length()<chunks_len*2){
            //     String grabber=output.substring(count-1-(chunks_len*chunks_in), count+count-1-(chunks_len*chunks_in));
            //     //I think there may be a string reversal method but whatever I'll just do this
            //     for (int i=0; i<grabber.length(); i++){
            //         output=output+grabber.substring(grabber.length()-i-1, grabber.length()-i);
            //     }
            //     count++;
            //     //System.out.println(output);
            

            //}
        //     output=output.substring(chunks_len-1);
        //     total_length=total_length+chunks_len;
        //     System.out.println("I am "+(additional+start+length-total_length)+" Away...");
        // }


        //round up sqrt((location-seed.length)2)=The loop number to get to that number (I think)
        //Thats like calculus or whatever

        //Okay but like what does that accomplish

        //Like I mean I could recuse over this but I dont think thatd accomplish anything

        


        return output.substring(start-1, start+length-1);
    }

    public long find_me(long  whereat, int loop, int n_lastime){
        if (whereat<=seed.length()||loop>10){
            return whereat; //Because we index from zero
        }

        int n = (int)Math.ceil(Math.sqrt(2*(whereat-seed.length()))); //WHY WOULD YOU EVER MAKE MATH.CEIL RETURN A DOUBLE

        int displacement= (int)((.5*Math.pow(n, 2))-whereat);

        //System.out.println("Prev location "+ (long)(n+displacement));
        //Seems legit


        System.out.println("loop: "+n);

        if (n-1<seed.length()){
            String temp="";
            for (int i=0; i<seed.length(); i++){
                temp=temp+seed.substring(seed.length()-i-1, seed.length()-i);
            }
            //return (seed+temp).substring(n-1, n-1+n-1+1).length();
            return n-1;
        }

        //when it hits the part where it referneces the original string is where it fails. I think.


        //System.out.println((long)(n+displacement));
        return find_me((long)((n)-displacement), loop+1, n);


        //return 0L;

    }

    public static void main(String[] args) {
        System.out.println("Hazah");
        DayEight test= new DayEight("abcde", 60, 8);
        DayEight input = new DayEight("krdhjtcf", 1589, 16);

        System.out.println("e: "+((int)test.find_me(100000000000060L, 0,100)));
        System.out.println("d: "+((int)test.find_me(100000000000061L, 0,100)));
        System.out.println("e: "+((int)test.find_me(100000000000062L, 0,100)));
        System.out.println("b: "+((int)test.find_me(100000000000063L, 0,100)));
        System.out.println("c: "+((int)test.find_me(100000000000064L, 0,100)));
        System.out.println("a: "+((int)test.find_me(100000000000065L, 0,100)));
        System.out.println("a: "+((int)test.find_me(100000000000066L, 0,100)));
        System.out.println("c: "+((int)test.find_me(100000000000067L, 0,100)));

        //??


        //System.out.println("This should be dceacbed: "+test.password_gen_obnoxious(100000000000000L, 100000));
        //System.out.println("Password: "+input.password_gen());


    }

}
