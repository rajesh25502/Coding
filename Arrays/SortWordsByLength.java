package Arrays;
import java.util.*;
public class SortWordsByLength {
    public String sortByLength(String str)
    {

        //String str="i at am fully available for work";
        String[] words=str.split(" ");
        //Arrays.sort(words,(A,B)->A.length()-B.length());
		/*
		String result = Arrays.stream(input.split("\\s+"))
                .sorted(Comparator.comparingInt(String::length))
                .reduce((a, b) -> a + " " + b)
                .orElse("");
                */
        //Arrays.sort(words,Comparator.comparingInt(String::length));
        Arrays.sort(words,(A,B)->
                {
                    int compareVal=Integer.compare(A.length(),B.length());
                    if(compareVal==0)
                    {
                        return A.compareToIgnoreCase(B);
                    }
                    return compareVal;
                }
        );
		/*
		String result = Arrays.stream(input.split("\\s+"))
        .sorted(Comparator.comparingInt(String::length)
                .thenComparing(String::compareToIgnoreCase))
        .reduce((a, b) -> a + " " + b)
        .orElse("");
        */
        return Arrays.toString(words);
    }
}

