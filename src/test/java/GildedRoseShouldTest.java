import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GildedRoseShouldTest {

    private GildedRose app;
    private Item[] items;

    @BeforeEach
    public void setUp() {
        items = new Item[] {
            new Item("+5 Dexterity Vest", 10, 20),
            new Item("Aged Brie", 2, 0),
            new Item("Aged Brie", 1, 1),
            new Item("Elixir of the Mongoose", 5, 7),
            new Item("Sulfuras, Hand of Ragnaros", 0, 80),
            new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20),
            new Item("Conjured Mana Cake", 3, 6)
        };
        app = new GildedRose(items);
    }

    @Test
    public void updateTest() {
        Item[] resultItems = new Item[]{
            new Item("+5 Dexterity Vest", 9, 19),
            new Item("Aged Brie", 1, 1),
            new Item("Aged Brie", 0, 2),
            new Item("Elixir of the Mongoose", 4, 6),
            new Item("Sulfuras, Hand of Ragnaros", 0, 80),
            new Item("Backstage passes to a TAFKAL80ETC concert", 14, 21),
            new Item("Conjured Mana Cake", 2, 4)
        };
        app.updateQuality();
        for (int i = 0; i < items.length; i++) {
            System.out.println("Testing item: " + app.items[i].name);
            System.out.println("Expected - sellIn: " + resultItems[i].sellIn + ", quality: " + resultItems[i].quality);
            System.out.println("Actual   - sellIn: " + app.items[i].sellIn + ", quality: " + app.items[i].quality);
            assertEquals(resultItems[i].name, app.items[i].name);
            assertEquals(resultItems[i].sellIn, app.items[i].sellIn);
            assertEquals(resultItems[i].quality, app.items[i].quality);
           
        }
    }
}
