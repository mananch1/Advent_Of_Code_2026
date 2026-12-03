

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

class Puzzle_1{
    public static void main(String args[]) throws IOException{

        //declaring and creating the file input objects
        String filePath = "input1.txt";
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String st;

        //creating the freqeucny map
        HashMap<Integer,Integer> freqMap = new HashMap<>();


        while((st = br.readLine()) != null){
            int x = Integer.parseInt(st);

            freqMap.put(x, freqMap.getOrDefault(x,0)+1);
        }
        br.close();


        //finding the most common inputs
        int first,second,third;
        first = second = third = -1;
        for(int x : freqMap.keySet()){
            if(freqMap.get(x) > freqMap.getOrDefault(first,0)){
                third = second;
                second = first;
                first = x;
            }
            else if(freqMap.get(x) > freqMap.getOrDefault(second,0)){
                third = second;
                second = x;
            }
            else if(freqMap.get(x) > freqMap.getOrDefault(third,0))
                third = x;
        }

        System.out.println("First is "+first+" with count "+freqMap.get(first));
        System.out.println("Second is "+second+" with count "+freqMap.get(second));
        System.out.println("Third is "+third+" with count "+freqMap.get(third));

        System.out.println("Multiplication is "+(first*second*third));

        //finding the least common inputs
        
        first = second = third = -1;
        for(int x : freqMap.keySet()){
            if(freqMap.get(x) < freqMap.getOrDefault(first,Integer.MAX_VALUE)){
                third = second;
                second = first;
                first = x;
            }
            else if(freqMap.get(x) < freqMap.getOrDefault(second,Integer.MAX_VALUE)){
                third = second;
                second = x;
            }
            else if(freqMap.get(x) < freqMap.getOrDefault(third,Integer.MAX_VALUE))
                third = x;
        }

        System.out.println("In terms of least counts");
        System.out.println("First is "+first+" with count "+freqMap.get(first));
        System.out.println("Second is "+second+" with count "+freqMap.get(second));
        System.out.println("Third is "+third+" with count "+freqMap.get(third));

        System.out.println("Multiplication is "+(first*second*third));
    }
}