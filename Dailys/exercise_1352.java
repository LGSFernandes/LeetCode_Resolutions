import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class ProductOfNumbers {
    private List<Integer> prefix;

    public ProductOfNumbers() {
        prefix = new ArrayList<>();
        prefix.add(1);
    }

    public void add(int num) {
        if (num == 0) {
            prefix.clear();
            prefix.add(1);
        } else {
            int product = prefix.get(prefix.size() - 1) * num;
            prefix.add(product);
        }
    }

    public int getProduct(int k) {
        int size = prefix.size();

        if (k >= size) {
            return 0;
        }

        return prefix.get(size - 1) / prefix.get(size - 1 - k);
    }
}


public class exercise_1352 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ProductOfNumbers product = new ProductOfNumbers();

        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            String operation = scanner.next();

            if (operation.equals("add")) {
                int num = scanner.nextInt();
                product.add(num);
            } else if (operation.equals("getProduct")) {
                int k = scanner.nextInt();
                System.out.println(product.getProduct(k));
            }
        }

        scanner.close();
    }
}