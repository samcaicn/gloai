package com.yunke.live.interaction;
public final class c {
    public static final com.yunke.live.interaction.c a;
    public static final java.util.Set b;
    public static final java.util.Set c;
    public static final java.util.Set d;

    static c()
    {
        com.yunke.live.interaction.c.a = new com.yunke.live.interaction.c();
        String v3 = "好物";
        String v5 = "种草";
        String v7 = "秒杀";
        String v9 = "优惠";
        String v11 = "促销";
        String v13 = "下单";
        String v15 = "链接";
        String v17 = "宝贝";
        String v19 = "库存";
        String v21 = "满减";
        String v23 = "红包";
        String v25 = "正品";
        com.yunke.live.interaction.c.b = kotlin.collections.k0.h(new String[] {"带货", "换季"}));
        v3 = "明星";
        v5 = "影视";
        v7 = "电视剧";
        v9 = "追星";
        v11 = "音乐会";
        v13 = "电竞";
        v15 = "互动";
        v17 = "唱歌";
        v19 = "表演";
        com.yunke.live.interaction.c.c = kotlin.collections.k0.h(new String[] {"娱乐", "颜值"}));
        v3 = "教学";
        v5 = "学习";
        v7 = "培训";
        v9 = "分享";
        v11 = "技巧";
        v13 = "攻略";
        v15 = "方法";
        v17 = "职场";
        v19 = "提升";
        v21 = "读书";
        v23 = "历史";
        com.yunke.live.interaction.c.d = kotlin.collections.k0.h(new String[] {"知识", "管理"}));
        return;
    }

    private c()
    {
        return;
    }

    public final com.yunke.live.interaction.LiveContentType a(com.yunke.api.live.model.LiveInfo p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "liveInfo");
        return com.yunke.live.interaction.LiveContentType.E_COMMERCE;
    }

    public final com.yunke.live.interaction.FilterStrength b(com.yunke.live.interaction.LiveContentType p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "contentType");
        kotlin.NoWhenBranchMatchedException v0_6 = com.yunke.live.interaction.c$a.a[p1.ordinal()];
        if (v0_6 == 1) {
            return com.yunke.live.interaction.FilterStrength.STRICT;
        } else {
            if (v0_6 == 2) {
                return com.yunke.live.interaction.FilterStrength.MODERATE;
            } else {
                if (v0_6 == 3) {
                    return com.yunke.live.interaction.FilterStrength.LENIENT;
                } else {
                    if (v0_6 != 4) {
                        kotlin.NoWhenBranchMatchedException v0_4 = new kotlin.NoWhenBranchMatchedException;
                        v0_4();
                        throw v0_4;
                    } else {
                        return com.yunke.live.interaction.FilterStrength.MODERATE;
                    }
                }
            }
        }
    }
}
