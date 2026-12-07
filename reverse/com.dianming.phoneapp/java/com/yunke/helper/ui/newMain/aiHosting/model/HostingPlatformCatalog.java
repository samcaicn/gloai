package com.yunke.helper.ui.newMain.aiHosting.model;
public final class HostingPlatformCatalog {
    public static final com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformCatalog a;
    private static final java.util.List b;
    public static final int c;

    static HostingPlatformCatalog()
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformCatalog.a = new com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformCatalog();
        kotlin.Triple v1_1 = new kotlin.Triple("wechat", "微信", Integer.valueOf(2131231993));
        new kotlin.Triple("tiktok", "抖音", Integer.valueOf(2131231418));
        new kotlin.Triple("xhs", "小红书", Integer.valueOf(2131231997));
        new kotlin.Triple("tki", "TikTok", Integer.valueOf(2131231446));
        new kotlin.Triple("ks", "快手", Integer.valueOf(2131231569));
        new kotlin.Triple("qw", "企业微信", Integer.valueOf(2131232175));
        new kotlin.Triple("whatsapp", "WhatsApp", Integer.valueOf(2131232179));
        new kotlin.Triple("wechatv", "微信视频号", Integer.valueOf(2131232178));
        com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformCatalog.b = kotlin.collections.CollectionsKt.listOf(new kotlin.Triple[] {v1_1, new kotlin.Triple("ajk", "安居客", Integer.valueOf(2131232184))}));
        com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformCatalog.c = 8;
        return;
    }

    private HostingPlatformCatalog()
    {
        return;
    }

    public final java.util.List a()
    {
        return com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformCatalog.b;
    }

    public final int b(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        java.util.Iterator v0_2 = com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformCatalog.b.iterator();
        while (v0_2.hasNext()) {
            kotlin.Triple v1_0 = v0_2.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v1_0).getFirst(), p4)) {
            }
            kotlin.Triple v1_1 = ((kotlin.Triple) v1_0);
            if (v1_1 == null) {
                return 2131231993;
            } else {
                return ((Number) v1_1.getThird()).intValue();
            }
        }
        v1_0 = 0;
    }

    public final String c(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        String v0_4 = com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformCatalog.b.iterator();
        while (v0_4.hasNext()) {
            kotlin.Triple v1_0 = v0_4.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Triple) v1_0).getFirst(), p4)) {
            }
            kotlin.Triple v1_1 = ((kotlin.Triple) v1_0);
            if (v1_1 != null) {
                String v0_3 = ((String) v1_1.getSecond());
                if (v0_3 != null) {
                    return v0_3;
                }
            }
            return p4;
        }
        v1_0 = 0;
    }
}
