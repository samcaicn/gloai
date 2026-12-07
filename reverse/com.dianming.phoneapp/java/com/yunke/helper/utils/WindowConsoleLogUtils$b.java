package com.yunke.helper.utils;
final class WindowConsoleLogUtils$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.utils.WindowConsoleLogUtils$b a;

    static WindowConsoleLogUtils$b()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils$b.a = new com.yunke.helper.utils.WindowConsoleLogUtils$b();
        return;
    }

    WindowConsoleLogUtils$b()
    {
        super(0);
        return;
    }

    public final androidx.localbroadcastmanager.content.LocalBroadcastManager a()
    {
        androidx.localbroadcastmanager.content.LocalBroadcastManager v0_1 = androidx.localbroadcastmanager.content.LocalBroadcastManager.getInstance(com.yunke.helper.UiApp.mContext);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getInstance(UiApp.mContext)");
        return v0_1;
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
