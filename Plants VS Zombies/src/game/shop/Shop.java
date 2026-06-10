package game.shop;

import app.model.user.User;

import java.time.LocalTime;
import java.util.ArrayList;

public class Shop {

    private ArrayList<ShopItem> permanentItems;

    private DailyShopItem dailyItem;

    private LocalTime lastResetTime;

    public void buy(User user, ShopItem item) {

    }

    public void resetDailyItem() {
        // Reset Daily Item and set lastResetTime
    }

}
