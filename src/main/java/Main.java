import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        Integer[] numbs = {1,3,5,7,3,2,1,1,5,3,2};

        Map<Integer, Integer> map = toMap(numbs);

        System.out.println(map);
    }
    public static <T> Map<T, Integer> toMap(T[] inpArray){
        if (inpArray.length == 0){
            throw new IllegalArgumentException("Входной массив пуст, метод не может работать с пустым массивом");
        }

        Map<T, Integer> outMap = new HashMap<>();

        for (int i=0; i<inpArray.length; i++){
            if (outMap.containsKey(inpArray[i])){
                outMap.compute(inpArray[i], (k,v)->v+1);
            continue;}
            outMap.put(inpArray[i], 1);
        }
        return outMap;
    }
}