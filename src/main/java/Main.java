import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<TransactionImpl> tractions = Arrays.asList(new TransactionImpl(100,"Payment"),
                new TransactionImpl(101, "Transfer"), new TransactionImpl(100, "payment"));


        List<Integer> duplicateId = tractions.stream().collect(Collectors.groupingBy(TransactionImpl::getId,
                Collectors.counting())).entrySet().stream()
                .filter(entry -> entry.getValue()>1).map(Map.Entry::getKey)
                .collect(Collectors.toList());

        System.out.println("Duplicate Id: " + duplicateId);
    }
}
