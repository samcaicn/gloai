package com.yunke.helper.script.util;
final class WeworkScriptUtil$z extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.script.util.WeworkScriptUtil$z a;

    static WeworkScriptUtil$z()
    {
        com.yunke.helper.script.util.WeworkScriptUtil$z.a = new com.yunke.helper.script.util.WeworkScriptUtil$z();
        return;
    }

    WeworkScriptUtil$z()
    {
        super(1);
        return;
    }

    public final Comparable a(com.yunke.rpa.uni.UiObject p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Integer.valueOf(p2.l().left);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.rpa.uni.UiObject) p1));
    }
}
