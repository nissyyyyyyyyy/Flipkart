import java.util.*;

public class FlipkartHashIndex {

    public static void main(String[] args) {

        int[] prices = {
                11800,12300,12900,13500,
                14100,14700,15400,16200
        };

        // Hash Index
        HashMap<Integer, String> hashIndex = new HashMap<>();

        for(int price : prices){
            hashIndex.put(price, "Product");
        }

        int lo = 12000;
        int hi = 14800;

        // B+ Tree style range scan
        int btreeCount = 0;

        for(int price : prices){
            if(price >= lo && price <= hi){
                btreeCount++;
            }
        }

        // Hash Index lookup
        int hashCount = 0;

        for(int price = lo; price <= hi; price++){
            if(hashIndex.containsKey(price)){
                hashCount++;
            }
        }

        System.out.println("Range : " + lo + " - " + hi);
        System.out.println("B+ Tree Matches : " + btreeCount);
        System.out.println("Hash Index Matches : " + hashCount);

        if(hashCount < 50)
            System.out.println("Hash Index is better for very small ranges.");
        else
            System.out.println("B+ Tree is better for large range scans.");
    }
}
