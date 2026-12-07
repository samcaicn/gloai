package com.yunke.live.interaction.filter;
public final class BarrageFilterWords {
    public static final com.yunke.live.interaction.filter.BarrageFilterWords a;
    public static final kotlin.c b;
    public static final java.util.Set c;
    public static final kotlin.text.Regex d;

    static BarrageFilterWords()
    {
        com.yunke.live.interaction.filter.BarrageFilterWords.a = new com.yunke.live.interaction.filter.BarrageFilterWords();
        com.yunke.live.interaction.filter.BarrageFilterWords.b = kotlin.d.a(com.yunke.live.interaction.filter.BarrageFilterWords$forbidden$2.INSTANCE);
        String v3 = "私信";
        String v5 = "点击链接";
        com.yunke.live.interaction.filter.BarrageFilterWords.c = kotlin.collections.k0.h(new String[] {"加微信", "转人工"}));
        com.yunke.live.interaction.filter.BarrageFilterWords.d = new kotlin.text.Regex("https?://[\\w.-]+", kotlin.text.RegexOption.IGNORE_CASE);
        return;
    }

    private BarrageFilterWords()
    {
        return;
    }

    public final java.util.Set a()
    {
        return com.yunke.live.interaction.filter.BarrageFilterWords.c;
    }

    public final java.util.Set b()
    {
        return ((java.util.Set) com.yunke.live.interaction.filter.BarrageFilterWords.b.getValue());
    }

    public final kotlin.text.Regex c()
    {
        return com.yunke.live.interaction.filter.BarrageFilterWords.d;
    }
}
