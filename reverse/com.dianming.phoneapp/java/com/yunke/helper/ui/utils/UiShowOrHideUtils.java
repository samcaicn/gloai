package com.yunke.helper.ui.utils;
public final class UiShowOrHideUtils {
    public static final com.yunke.helper.ui.utils.UiShowOrHideUtils a;
    private static final java.util.Map b;
    private static final java.util.Set c;
    public static final int d;

    static UiShowOrHideUtils()
    {
        com.yunke.helper.ui.utils.UiShowOrHideUtils.a = new com.yunke.helper.ui.utils.UiShowOrHideUtils();
        kotlin.Pair v2 = kotlin.TuplesKt.to("自动打招呼", Integer.valueOf(174));
        kotlin.TuplesKt.to("发图文到好友", Integer.valueOf(6));
        kotlin.TuplesKt.to("群发助手", Integer.valueOf(4));
        kotlin.TuplesKt.to("发图文到群", Integer.valueOf(5));
        kotlin.TuplesKt.to("小程序到好友", Integer.valueOf(105));
        kotlin.TuplesKt.to("小程序到群组", Integer.valueOf(104));
        kotlin.TuplesKt.to("话术库", Integer.valueOf(191));
        kotlin.TuplesKt.to("群发好友", Integer.valueOf(156));
        kotlin.TuplesKt.to("群内好友", Integer.valueOf(1));
        kotlin.TuplesKt.to("清理未读消息", Integer.valueOf(21));
        kotlin.TuplesKt.to("客户资料", Integer.valueOf(54));
        kotlin.TuplesKt.to("智能分析", Integer.valueOf(189));
        int v0_28 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v2, kotlin.TuplesKt.to("辅助回复", Integer.valueOf(190))}));
        com.yunke.helper.ui.utils.UiShowOrHideUtils.b = v0_28;
        com.yunke.helper.ui.utils.UiShowOrHideUtils.c = kotlin.collections.CollectionsKt.toSet(v0_28.values());
        com.yunke.helper.ui.utils.UiShowOrHideUtils.d = 8;
        return;
    }

    private UiShowOrHideUtils()
    {
        return;
    }

    public static synthetic boolean b(com.yunke.helper.ui.utils.UiShowOrHideUtils p1, String p2, Integer p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        return p1.a(p2, p3);
    }

    public final boolean a(String p2, Integer p3)
    {
        if (((p2 == 0) || (kotlin.text.StringsKt.isBlank(p2))) && (p3 == null)) {
            throw new IllegalArgumentException("name 和 id 不能同时为空");
        } else {
            if (((p2 == 0) || ((kotlin.text.StringsKt.isBlank(p2)) || (!com.yunke.helper.ui.utils.UiShowOrHideUtils.b.containsKey(p2)))) && ((p3 == null) || (!com.yunke.helper.ui.utils.UiShowOrHideUtils.c.contains(p3)))) {
                this.c();
                return 1;
            } else {
                return 0;
            }
        }
    }

    public final void c()
    {
        android.app.Application v0 = com.yunke.helper.UiApp.mContext;
        if (v0 != null) {
            com.yunke.common.util.a.b(v0, "功能升级中，暂时无法使用，感谢您的理解和包容！");
            return;
        } else {
            return;
        }
    }
}
