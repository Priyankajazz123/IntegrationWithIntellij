package String;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FindDuplicateCharacter {
    public static void main(String[] args) {
        String str="automation";
        Map<Character,Integer> map=new HashMap<>();
        for(int i=0;i<str.length();i++){
            if(map.containsKey(str.charAt(i))){
                map.put(str.charAt(i),map.get(str.charAt(i))+1);
            }
            else{
                map.put(str.charAt(i),1);
            }
        }
        for(Map.Entry<Character,Integer> entry:map.entrySet()){
            if(entry.getValue()>1){
                System.out.println(entry.getKey()+" is has occured "+ entry.getValue()+" times");
            }
        }


        //Using for loop
        Set<Character> set=new HashSet<>();
        for(int i=0;i<str.length()-1;i++){
            for(int j=i+1;j<str.length();j++){
                if(str.charAt(i)==str.charAt(j)){
                    set.add(str.charAt(i));
                }
            }
        }
        System.out.println(set);


        //Using AsCII value
        int[] charCount= new int[256];
        str=str.toLowerCase();
        for(int i=0;i<str.length();i++){
            charCount[str.charAt(i)]++;
        }
        for(int i=0;i<charCount.length;i++){
            if(charCount[i]>1){
                System.out.println((char)i +" occurs "+charCount[i]+" times");
            }
        }

    }
}
