package com.yunke.live.interaction.filter;
public abstract synthetic class BarrageFilterManager$a {
    public static final synthetic int[] a;

    static BarrageFilterManager$a()
    {
        int[] v0_2 = new int[com.yunke.live.interaction.FilterStrength.values().length];
        com.yunke.live.interaction.FilterStrength.LENIENT.ordinal()[int v1_4] = 1;
        com.yunke.live.interaction.FilterStrength.MODERATE.ordinal()[int v1_0] = 2;
        try {
            com.yunke.live.interaction.FilterStrength.STRICT.ordinal()[int v1_2] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.live.interaction.filter.BarrageFilterManager$a.a = v0_2;
        return;
    }
}
