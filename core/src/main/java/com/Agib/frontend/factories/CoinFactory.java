package com.Agib.frontend.factories;

import com.Agib.frontend.Coin;
import com.Agib.frontend.pools.CoinPool;
import java.util.ArrayList;
import java.util.List;

public class CoinFactory {
    // [AA Part 6] Ubah jadi public final agar bisa diakses Strategy
    public final CoinPool coinPool;
    private List<Coin> activeCoins;

    public CoinFactory() {
        this.coinPool = new CoinPool();
        this.activeCoins = new ArrayList<>();
    }

    // Method teCoinPattern LAMA dihapus, karena digantikan Strategy

    public void releaseCoin(Coin coin) {
        activeCoins.remove(coin);
        coinPool.free(coin);
    }

    public void releaseAll() {
        for (Coin coin : activeCoins) {
            coinPool.free(coin);
        }
        activeCoins.clear();
    }

    public List<Coin> getActiveCoins() {
        return activeCoins;
    }
    public void addActiveCoins(java.util.List<Coin> coins) {
        this.activeCoins.addAll(coins);
    }
}
