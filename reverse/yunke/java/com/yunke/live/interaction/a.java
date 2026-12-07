package com.yunke.live.interaction;
public final class a {
    public static final com.yunke.live.interaction.a a;
    public static final java.util.Set b;
    public static final java.util.Set c;
    public static final java.util.Set d;
    public static final java.util.Set e;
    public static final java.util.Map f;

    static a()
    {
        com.yunke.live.interaction.a.a = new com.yunke.live.interaction.a();
        kotlin.Pair v3 = "永不反弹";
        kotlin.Pair v5 = "绝对有效";
        kotlin.Pair v7 = "顶级配置";
        kotlin.Pair v9 = "无敌了";
        String v11 = "加微信";
        String v13 = "私信我";
        String v15 = "扫码进群";
        String v17 = "拼多多店铺";
        String v19 = "闲鱼店铺";
        String v21 = "下方链接";
        String v23 = "傻B";
        String v25 = "废物";
        String v27 = "滚出去";
        String v29 = "黑粉滚";
        String v31 = "喷子";
        String v33 = "赌博";
        String v35 = "稳赚";
        String v37 = "内幕消息";
        String v39 = "假货";
        String v41 = "高仿";
        String v43 = "退款";
        String v45 = "破解版";
        com.yunke.live.interaction.a.b = kotlin.collections.k0.h(new String[] {"全网第一", "辅助"}));
        v3 = "高仿";
        v5 = "山寨";
        v7 = "退款";
        v9 = "被骗";
        v11 = "坑人";
        v13 = "私下交易";
        v15 = "QQ交易";
        v17 = "红包";
        v19 = "最便宜";
        v21 = "免费拿";
        v23 = "夸大宣传";
        com.yunke.live.interaction.a.c = kotlin.collections.k0.h(new String[] {"假货", "欺骗消费者"}));
        v3 = "结局是";
        v5 = "下一集";
        v7 = "提前爆料";
        v9 = "小道消息";
        v11 = "带节奏";
        v13 = "互喷";
        v15 = "开撕";
        v17 = "脑残粉";
        v19 = "路人粉";
        v21 = "蹭热度";
        v23 = "炒作";
        com.yunke.live.interaction.a.d = kotlin.collections.k0.h(new String[] {"剧透", "水军"}));
        v3 = "营销";
        v5 = "卖货";
        v7 = "优惠券";
        v9 = "秒杀";
        v11 = "清仓";
        v13 = "点赞";
        v15 = "转发";
        v17 = "加群";
        v19 = "私信";
        v21 = "其他平台";
        v23 = "其他主播";
        v25 = "霸屏";
        com.yunke.live.interaction.a.e = kotlin.collections.k0.h(new String[] {"广告", "一直发"}));
        String v1_1 = kotlin.text.RegexOption.IGNORE_CASE;
        v3 = kotlin.f.a("wechat_pattern", new kotlin.text.Regex("(加|添|微|VX|vx|微信|威信|维信)[\\s]*[a-zA-Z0-9_\\-]{6,20}", v1_1));
        kotlin.f.a("qq_pattern", new kotlin.text.Regex("(加|添|QQ|qq|扣扣)[\\s]*[1-9][0-9]{5,10}", v1_1));
        kotlin.f.a("phone_pattern", new kotlin.text.Regex("1[3-9]\\d{9}", v1_1));
        kotlin.f.a("url_pattern", new kotlin.text.Regex("(https?://)?[\\w\\-]+(\\.[\\w\\-]+)+[\\w\\-.,@?^=%&:/~+#]*", v1_1));
        kotlin.f.a("repeat_pattern", new kotlin.text.Regex("(.)\\1{4,}"));
        kotlin.f.a("number_spam", new kotlin.text.Regex("^\\d{5,}$"));
        kotlin.f.a("emoji_spam", new kotlin.text.Regex("^[\\uD800-\\uDBFF\\uDC00-\\uDFFF]{5,}$"));
        com.yunke.live.interaction.a.f = kotlin.collections.e0.j(new kotlin.Pair[] {v3, kotlin.f.a("marketing_pattern", new kotlin.text.Regex("(限时|限量|秒杀|抢购|疯抢|疯抢中|手慢无|错过等一年)", v1_1))}));
        return;
    }

    private a()
    {
        return;
    }

    public final java.util.Map a()
    {
        return com.yunke.live.interaction.a.f;
    }

    public final java.util.Set b(com.yunke.live.interaction.LiveContentType p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "contentType");
        kotlin.NoWhenBranchMatchedException v0_9 = com.yunke.live.interaction.a$a.a[p1.ordinal()];
        if (v0_9 == 1) {
            return kotlin.collections.l0.j(com.yunke.live.interaction.a.b, com.yunke.live.interaction.a.c);
        } else {
            if (v0_9 == 2) {
                return kotlin.collections.l0.j(com.yunke.live.interaction.a.b, com.yunke.live.interaction.a.d);
            } else {
                if (v0_9 == 3) {
                    return kotlin.collections.l0.j(com.yunke.live.interaction.a.b, com.yunke.live.interaction.a.e);
                } else {
                    if (v0_9 != 4) {
                        kotlin.NoWhenBranchMatchedException v0_7 = new kotlin.NoWhenBranchMatchedException;
                        v0_7();
                        throw v0_7;
                    } else {
                        return com.yunke.live.interaction.a.b;
                    }
                }
            }
        }
    }

    public final kotlin.Pair c(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        kotlin.Pair v3_4 = com.yunke.live.interaction.a.f.entrySet().iterator();
        while (v3_4.hasNext()) {
            Object v0_0 = v3_4.next();
            if (((kotlin.text.Regex) ((java.util.Map$Entry) v0_0).getValue()).containsMatchIn(p4)) {
            }
            Object v0_1 = ((java.util.Map$Entry) v0_0);
            if (v0_1 == null) {
                return 0;
            } else {
                kotlin.Pair v3_2 = new kotlin.Pair;
                v3_2(v0_1.getKey(), v0_1.getValue());
                return v3_2;
            }
        }
        v0_0 = 0;
    }
}
