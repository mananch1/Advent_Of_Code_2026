

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


class Puzzle_4{
    public static void main(String args[]) throws IOException{

        //declaring and creating the file input objects
        String filePath = "input4.txt";
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String st;
        String full = "";

        int ans = 0;
        while((st = br.readLine()) != null){
            full = full + st;
            char a[] = st.toCharArray();
            int n = a.length;

            
            for(int len = 1; len <= n; len++){
                char pref[] = new char[len];
                for(int i = 0; i < len; i++){
                    pref[i] = a[i];
                }

                boolean works = true;
                for(int i = 0; i < n; i++){
                    int idx = i % len;
                    if(a[i] != '?'){
                        if(pref[idx] == '?'){
                            pref[idx] = a[i];
                        }
                        else if(pref[idx] != a[i]){
                            works = false;
                            break;
                        }
                    }
                }

                if(works){
                    ans += len;
                    break;
                }
            }
        }

        br.close();
        System.out.println(ans);

        char a[] = full.toCharArray();
        int n = a.length;
        ans = 0;

        for(int len = 1; len <= n; len++){
            char pref[] = new char[len];
            for(int i = 0; i < len; i++){
                pref[i] = a[i];
            }

            boolean works = true;
            for(int i = 0; i < n; i++){
                int idx = i % len;
                if(a[i] != '?'){
                    if(pref[idx] == '?'){
                        pref[idx] = a[i];
                    }
                    else if(pref[idx] != a[i]){
                        works = false;
                        break;
                    }
                }
            }

            if(works){
                ans += len;
                break;
            }
        }

        System.out.println(ans);

    }
}
