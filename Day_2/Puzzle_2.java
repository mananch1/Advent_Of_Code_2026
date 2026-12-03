

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

class Puzzle_2{
    public static void main(String args[]) throws IOException{

        //declaring and creating the file input objects
        String filePath = "input2.txt";
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String st = br.readLine();

        int weights[][] = {
            {6,1,2,3,4,5},
            {5,6,1,2,3,4},
            {4,5,6,1,2,3},
            {3,4,5,6,1,2},
            {2,3,4,5,6,1},
            {1,2,3,4,5,6}
        };

        br.close();


        int[] map = new int[26];
        map['r'-'a'] = 0;
        map['o'-'a'] = 1;
        map['y'-'a'] = 2;
        map['g'-'a'] = 3;
        map['b'-'a'] = 4;
        map['v'-'a'] = 5;

        char cur = 'r';
        int ans = 0;
        for(char next : st.toCharArray()){
            //System.out.println("at "+cur+" moving to "+next+" cost "+weights[map[cur-'a']][map[next-'a']]);
            ans += weights[map[cur-'a']][map[next-'a']];
            cur = next;
        }
        
        System.out.println(ans);

        //part 2
        int[] count = new int[6];
        for(char ch : st.toCharArray()){
            count[map[ch-'a']]++;
        }

        int curIdx = map['r'-'a'];
        int ans2 = 0;
        for(int i = 0; i < st.length(); i++){
            int bestNext = -1;
            int maxDist = -1;
            for(int nextIdx = 0; nextIdx < 6; nextIdx++){
                if(count[nextIdx] > 0 && weights[curIdx][nextIdx] > maxDist){
                    maxDist = weights[curIdx][nextIdx];
                    bestNext = nextIdx;
                }
            }
            ans2 += maxDist;
            count[bestNext]--;
            curIdx = bestNext;
        }

        System.out.println(ans2);

    }
}