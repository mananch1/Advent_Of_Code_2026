

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

class Puzzle_3{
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
                    int hori = j+1;
                    int vert = i+1;

                    while(vert < n && hori < m){
                        if(grid.get(vert).get(j) == '#' && grid.get(i).get(hori) == '#' && grid.get(vert).get(hori) == '#')
                            ans++;
                        hori++;
                        vert++;
                    }
                }
            }
        }

        System.out.println(ans);
        
    }
}