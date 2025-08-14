import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ShoppingTest {

    private List<String> list(String... items) {
        return Arrays.asList(items);
    }

    @DataProvider(name = "validBaskets")
    public Object[][] validBaskets() {
        return new Object[][]{
                // 1. Single Items
                {list("Apple"), 35},
                {list("Banana"), 20},
                {list("Melon"), 50},
                {list("Lime"), 15},

                // 2. Melon BOGOF
                {list("Melon", "Melon"), 50},
                {list("Melon", "Melon", "Melon"), 100},
                {list("Melon", "Melon", "Melon", "Melon"), 100},

                // 3. Limes 3-for-2
                {list("Lime", "Lime", "Lime"), 30},
                {list("Lime", "Lime", "Lime", "Lime"), 45},
                {list("Lime", "Lime", "Lime", "Lime", "Lime", "Lime"), 60},

                // 4. Mixed baskets
                {list("Apple", "Banana", "Melon", "Lime"), 120},
                {list("Apple", "Apple", "Banana", "Melon", "Melon"), 140},
                {list("Apple", "Lime", "Lime", "Lime"), 65},
                {list("Melon", "Melon", "Lime", "Lime", "Lime"), 80},
                {list("Melon", "Melon", "Melon", "Lime", "Lime", "Lime", "Lime"), 145},

                // 5. Large quantities
                {Collections.nCopies(100, "Apple"), 3500},
                {Collections.nCopies(100, "Melon"), 2500},
                {Collections.nCopies(99, "Lime"), 990}
        };
    }

    @Test(dataProvider = "validBaskets")
    public void testValidBasketTotals(List<String> items, int expectedTotal) {
        int actualTotal = Shopping.calculateTotal(items);
        Assert.assertEquals(actualTotal, expectedTotal,
                "Total cost did not match for basket: " + items);
    }

    @DataProvider(name = "invalidBaskets")
    public Object[][] invalidBaskets() {
        return new Object[][]{
                {list("Apple", "UnknownItem")},
                {list("Melon", "melon")} // case sensitivity check
        };
    }

    @Test(dataProvider = "invalidBaskets", expectedExceptions = IllegalArgumentException.class)
    public void testInvalidItems(List<String> items) {
        Shopping.calculateTotal(items);
    }

    @Test
    public void testEmptyBasket() {
        int total = Shopping.calculateTotal(Collections.emptyList());
        Assert.assertEquals(total, 0, "Empty basket should cost 0p");
    }
}
