

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

class Part_2{
    public static void main(String args[]) throws IOException{

        //declaring and creating the file input objects
        String filePath = "input3.txt";
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String st;

        List<List<Character>> grid = new ArrayList<>();

        int n = 0;
        int m = 0;
        while((st = br.readLine()) != null){
            
            char a[] = st.toCharArray();
            m = a.length;

            List<Character> line = new ArrayList<>();
            for(char x : a){
                line.add(x);
            }

            grid.add(line);
            n++;
        }
        br.close();

        int ans = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if((grid.get(i)).get(j) == '#')
                {
                    for(int k = i; k < n; k++){
                        for(int l = 0; l < m; l++){
                            if(k == i && l <= j) continue;
                            if((grid.get(k)).get(l) == '#'){
                                int[] edgeVector = new int[] {l-j,k-i};

                                if(isValid(i-edgeVector[0],j+edgeVector[1],grid) && isValid(k-edgeVector[0],l+edgeVector[1],grid))
                                    ans++;
                                
                                if(isValid(i+edgeVector[0],j-edgeVector[1],grid) && isValid(k+edgeVector[0],l-edgeVector[1],grid))
                                    ans++;
                            }
                        }
                    }
                }
            }
        }

        ans = ans/4;
        
        System.out.println(ans);
        
    }
    private static boolean isValid(int x,int y, List<List<Character>> grid){
        int n = grid.size();
        int m = grid.get(0).size();

        if(x >= 0 && y >= 0 && x < n && y < m){
            if(grid.get(x).get(y) == '#')
                return true;
        }
        return false;
    }
}