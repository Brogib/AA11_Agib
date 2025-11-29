package com.Agib.frontend.strategies;

import com.Agib.frontend.Coin;
import com.Agib.frontend.factories.CoinFactory;
import java.util.List;

public interface CoinPattern {

    List<Coin> spawn(CoinFactory factory, float groundTopY, float spawnX, float screenHeight);

    String getName();
}
