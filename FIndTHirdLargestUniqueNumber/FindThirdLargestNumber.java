import java.util.List;
import java.util.Arrays;
import java.util.Comparator;

public class FindThirdLargestNumber{
    public static void main(String args[]){
        List<Integer>l=Arrays.asList(1,4,4,6,9,8,12);
        int uniqueNumber=l.stream().distinct().sorted(Comparator.reverseOrder()).skip(2).findFirst().orElse(0);
        System.out.println("third largest unique number becomes :"+uniqueNumber);
    }
}
// distinct()->1,4,6,8,9,12
// after reverse: 12,9,8,6,4,1
// skip(2)->8 is third largest number .