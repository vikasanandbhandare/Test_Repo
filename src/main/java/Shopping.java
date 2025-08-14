
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Shopping {

    // Prices in pence
    private static final int APPLE_PRICE = 35;
    private static final int BANANA_PRICE = 20;
    private static final int MELON_PRICE = 50;
    private static final int LIME_PRICE = 15;

    public static int calculateTotal(List<String> items) {
        if (items == null) {
            throw new IllegalArgumentException("Basket cannot be null");
        }

        // Count occurrences of each item
        Map<String, Integer> itemCount = new HashMap<>();
        for (String item : items) {
            if (item == null || item.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid item name");
            }

            // Ensure case-sensitive match
            switch (item) {
                case "Apple":
                case "Banana":
                case "Melon":
                case "Lime":
                    itemCount.put(item, itemCount.getOrDefault(item, 0) + 1);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown item: " + item);
            }
        }

        // Calculate total
        int total = 0;

        // Apples
        total += itemCount.getOrDefault("Apple", 0) * APPLE_PRICE;

        // Bananas
        total += itemCount.getOrDefault("Banana", 0) * BANANA_PRICE;

        // Melons (Buy One Get One Free)
        int melonCount = itemCount.getOrDefault("Melon", 0);
        total += ((melonCount / 2) + (melonCount % 2)) * MELON_PRICE;

        // Limes (3 for 2)
        int limeCount = itemCount.getOrDefault("Lime", 0);
        total += ((limeCount / 3) * 2 + (limeCount % 3)) * LIME_PRICE;

        return total;
    }
}
