package ontap;

import java.util.List;
import java.util.stream.Collectors;

public class Bai6{
    public static void main(String[] args) {
        List<String> drinks= List.of("Cà phê", "Trà đào", "Bạc xỉu", "Matcha");
        List<String> result = drinks
                .stream()
                .filter(drink-> drink.toLowerCase().contains("a"))
                .collect(Collectors.toList());
        System.out.println(result);
    }

}
