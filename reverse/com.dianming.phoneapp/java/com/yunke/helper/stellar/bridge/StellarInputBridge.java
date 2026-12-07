package com.yunke.helper.stellar.bridge;
public final class StellarInputBridge implements com.yunke.util.StellarHostBridge {
    public static final com.yunke.helper.stellar.bridge.StellarInputBridge$Companion c = None;
    public static final int d = 0;
    private static final String e = "StellarInputBridge";
    private static final long f = 80;
    private static final long g = 300;
    private static final int h;
    private static final kotlin.text.Regex i;
    private final kotlinx.coroutines.CoroutineScope a;
    private volatile android.content.Context b;

    static StellarInputBridge()
    {
        com.yunke.helper.stellar.bridge.StellarInputBridge.c = new com.yunke.helper.stellar.bridge.StellarInputBridge$Companion(0);
        com.yunke.helper.stellar.bridge.StellarInputBridge.d = 8;
        com.yunke.helper.stellar.bridge.StellarInputBridge.i = new kotlin.text.Regex("^[\\x20-\\x7E]*$");
        return;
    }

    public StellarInputBridge()
    {
        this.a = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getIO()));
        return;
    }

    private final void b(String p4, kotlin.jvm.functions.Function2 p5, String p6)
    {
        p5.invoke(p4, new com.yunke.util.InjectSdkHelper$InjectActionResult(0, 0, p6, 0));
        return;
    }

    private final String c(String p7)
    {
        if (com.yunke.helper.stellar.bridge.StellarInputBridge.i.matches(p7)) {
            String v7_1 = kotlin.text.StringsKt.replace$default(p7, "\'", "\'\\\'\'", 0, 4, 0);
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("\'");
            v0_2.append(v7_1);
            v0_2.append("\'");
            return v0_2.toString();
        } else {
            return 0;
        }
    }

    private final android.util.DisplayMetrics d()
    {
        android.util.DisplayMetrics v0_0 = this.b;
        if (v0_0 != null) {
            android.util.DisplayMetrics v0_1 = v0_0.getResources();
            if (v0_1 != null) {
                return v0_1.getDisplayMetrics();
            }
        }
        return 0;
    }

    private final boolean e(String p9, String p10, kotlin.jvm.functions.Function2 p11)
    {
        if (this.a()) {
            int v0_4 = new StringBuilder();
            v0_4.append("submit task=");
            v0_4.append(p9);
            v0_4.append(" cmd=");
            v0_4.append(p10);
            com.yunke.util.j.c("StellarInputBridge", v0_4.toString());
            kotlinx.coroutines.BuildersKt.launch$default(this.a, 0, 0, new com.yunke.helper.stellar.bridge.StellarInputBridge$b(p10, p9, p11, 0), 3, 0);
            return 1;
        } else {
            StringBuilder v10_2 = new StringBuilder();
            v10_2.append("submit 拒绝：Stellar 未连接或未授权, task=");
            v10_2.append(p9);
            com.yunke.util.j.c("StellarInputBridge", v10_2.toString());
            return 0;
        }
    }

    public boolean a()
    {
        return (com.yunke.helper.stellar.StellarManager.a.f().getValue() instanceof com.yunke.helper.stellar.StellarState$Connected);
    }

    public boolean clearAndInputText(String p4, String p5, kotlin.jvm.functions.Function2 p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "callback");
        String v0_8 = this.c(p5);
        if (v0_8 != null) {
            String v5_1 = new StringBuilder();
            v5_1.append("for i in $(seq 1 50); do input keyevent 67; done");
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append(" && input text ");
            v1_2.append(v0_8);
            v5_1.append(v1_2.toString());
            String v5_2 = v5_1.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "StringBuilder().apply(builderAction).toString()");
            return this.e(p4, v5_2, p6);
        } else {
            String v0_5 = new StringBuilder();
            v0_5.append("clearAndInputText 含非 ASCII 字符，第一版不支持: ");
            v0_5.append(p5);
            com.yunke.util.j.c("StellarInputBridge", v0_5.toString());
            this.b(p4, p6, "non-ascii text not supported yet");
            return 0;
        }
    }

    public boolean click(String p3, int p4, int p5, kotlin.jvm.functions.Function2 p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "callback");
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("input tap ");
        v0_3.append(p4);
        v0_3.append(" ");
        v0_3.append(p5);
        return this.e(p3, v0_3.toString(), p6);
    }

    public boolean doubleClick(String p4, int p5, int p6, kotlin.jvm.functions.Function2 p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "callback");
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("input tap ");
        v0_3.append(p5);
        v0_3.append(" ");
        v0_3.append(p6);
        v0_3.append(" && sleep 0.08 && input tap ");
        v0_3.append(p5);
        v0_3.append(" ");
        v0_3.append(p6);
        return this.e(p4, v0_3.toString(), p7);
    }

    public int getScreenHeight()
    {
        int v0_0 = this.d();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.heightPixels;
        }
    }

    public int getScreenWidth()
    {
        int v0_0 = this.d();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.widthPixels;
        }
    }

    public void init(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.b = p2.getApplicationContext();
        com.yunke.util.j.c("StellarInputBridge", "StellarInputBridge init");
        return;
    }

    public boolean inputText(String p3, String p4, kotlin.jvm.functions.Function2 p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        String v0_6 = this.c(p4);
        if (v0_6 != null) {
            String v4_1 = new StringBuilder();
            v4_1.append("input text ");
            v4_1.append(v0_6);
            return this.e(p3, v4_1.toString(), p5);
        } else {
            String v0_3 = new StringBuilder();
            v0_3.append("inputText 含非 ASCII 字符，第一版不支持: ");
            v0_3.append(p4);
            com.yunke.util.j.c("StellarInputBridge", v0_3.toString());
            this.b(p3, p5, "non-ascii text not supported yet");
            return 0;
        }
    }

    public boolean inputTextAt(String p3, int p4, int p5, String p6, kotlin.jvm.functions.Function2 p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "callback");
        String v0_3 = this.c(p6);
        if (v0_3 != null) {
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("input tap ");
            v6_1.append(p4);
            v6_1.append(" ");
            v6_1.append(p5);
            v6_1.append(" && sleep 0.2 && input text ");
            v6_1.append(v0_3);
            return this.e(p3, v6_1.toString(), p7);
        } else {
            String v4_5 = new StringBuilder();
            v4_5.append("inputTextAt 含非 ASCII 字符，第一版不支持: ");
            v4_5.append(p6);
            com.yunke.util.j.c("StellarInputBridge", v4_5.toString());
            this.b(p3, p7, "non-ascii text not supported yet");
            return 0;
        }
    }

    public boolean longClick(String p3, int p4, int p5, long p6, kotlin.jvm.functions.Function2 p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "callback");
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("input swipe ");
        v0_3.append(p4);
        v0_3.append(" ");
        v0_3.append(p5);
        v0_3.append(" ");
        v0_3.append(p4);
        v0_3.append(" ");
        v0_3.append(p5);
        v0_3.append(" ");
        v0_3.append(p6);
        return this.e(p3, v0_3.toString(), p8);
    }

    public boolean longClick(String p9, int p10, int p11, kotlin.jvm.functions.Function2 p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "callback");
        return this.longClick(p9, p10, p11, 500, p12);
    }

    public boolean pressKey(String p3, int p4, kotlin.jvm.functions.Function2 p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("input keyevent ");
        v0_3.append(p4);
        return this.e(p3, v0_3.toString(), p5);
    }

    public boolean pressKeyCombo(String p10, int[] p11, kotlin.jvm.functions.Function2 p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "keyCodes");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "callback");
        if (p11.length != 0) {
            return this.e(p10, kotlin.collections.ArraysKt.joinToString$default(p11, " && ", 0, 0, 0, 0, com.yunke.helper.stellar.bridge.StellarInputBridge$a.a, 30, 0), p12);
        } else {
            return 0;
        }
    }

    public void registerObserver()
    {
        return;
    }

    public boolean swipe(String p3, int p4, int p5, int p6, int p7, long p8, kotlin.jvm.functions.Function2 p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "callback");
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("input swipe ");
        v0_3.append(p4);
        v0_3.append(" ");
        v0_3.append(p5);
        v0_3.append(" ");
        v0_3.append(p6);
        v0_3.append(" ");
        v0_3.append(p7);
        v0_3.append(" ");
        v0_3.append(p8);
        return this.e(p3, v0_3.toString(), p10);
    }

    public boolean swipe(String p11, int p12, int p13, int p14, int p15, kotlin.jvm.functions.Function2 p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "callback");
        return this.swipe(p11, p12, p13, p14, p15, 300, p16);
    }

    public boolean swipePath(String p5, int[] p6, int[] p7, long p8, kotlin.jvm.functions.Function2 p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "xPoints");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "yPoints");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "callback");
        if ((p6.length != 0) && ((p7.length != 0) && (p6.length == p7.length))) {
            String v0_3 = kotlin.collections.ArraysKt.first(p6);
            int v1_1 = kotlin.collections.ArraysKt.first(p7);
            String v6_1 = kotlin.collections.ArraysKt.last(p6);
            int v7_1 = kotlin.collections.ArraysKt.last(p7);
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("input swipe ");
            v2_1.append(v0_3);
            v2_1.append(" ");
            v2_1.append(v1_1);
            v2_1.append(" ");
            v2_1.append(v6_1);
            v2_1.append(" ");
            v2_1.append(v7_1);
            v2_1.append(" ");
            v2_1.append(p8);
            return this.e(p5, v2_1.toString(), p10);
        } else {
            boolean v5_2 = p6.length;
            String v6_3 = p7.length;
            int v7_3 = new StringBuilder();
            v7_3.append("swipePath 参数非法: x=");
            v7_3.append(v5_2);
            v7_3.append(" y=");
            v7_3.append(v6_3);
            com.yunke.util.j.c("StellarInputBridge", v7_3.toString());
            return 0;
        }
    }

    public void unregisterObserver()
    {
        return;
    }
}
