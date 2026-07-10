package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 3). */
public final class BankingStats {

    private BankingStats() {
    }

    public static int count(List<Banking> items) {
        return items == null ? 0 : items.size();
    }
}
