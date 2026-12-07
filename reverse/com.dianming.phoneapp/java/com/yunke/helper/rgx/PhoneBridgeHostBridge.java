package com.yunke.helper.rgx;
public final class PhoneBridgeHostBridge implements com.yunke.util.InjectHostBridge {
    public static final int $stable = 8;
    private volatile android.content.Context appContext;

    static PhoneBridgeHostBridge()
    {
        return;
    }

    public PhoneBridgeHostBridge()
    {
        return;
    }

    public static synthetic void a(kotlin.jvm.functions.Function2 p0, com.yunke.helper.rgx.PhoneBridgeHostBridge p1, String p2, com.yunke.phonebridge.sdk.inject.c p3)
    {
        com.yunke.helper.rgx.PhoneBridgeHostBridge.listener$lambda$0(p0, p1, p2, p3);
        return;
    }

    private final com.yunke.phonebridge.sdk.inject.d listener(kotlin.jvm.functions.Function2 p2)
    {
        return new com.yunke.helper.rgx.a(p2, this);
    }

    private static final void listener$lambda$0(kotlin.jvm.functions.Function2 p1, com.yunke.helper.rgx.PhoneBridgeHostBridge p2, String p3, com.yunke.phonebridge.sdk.inject.c p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$callback");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p4, "result");
        p1.invoke(p3, p2.toResult(p4));
        return;
    }

    private final com.yunke.phonebridge.sdk.inject.f sdkOrNull()
    {
        try {
            String v1_0 = this.appContext;
        } catch (String v1_2) {
            String v1_3 = v1_2.getMessage();
            String v2_1 = new StringBuilder();
            v2_1.append("---sdkOrNull---");
            v2_1.append(v1_3);
            com.yunke.util.j.c("PhoneBridgeHostBridge", v2_1.toString());
            return 0;
        }
        if (v1_0 != null) {
            return com.yunke.phonebridge.sdk.inject.f.l(v1_0);
        } else {
            return 0;
        }
    }

    private final com.yunke.util.InjectSdkHelper$InjectActionResult toResult(com.yunke.phonebridge.sdk.inject.c p5)
    {
        int v1 = p5.a();
        boolean v2 = p5.d();
        String v3 = p5.b();
        if (v3 == null) {
            v3 = "";
        }
        return new com.yunke.util.InjectSdkHelper$InjectActionResult(v1, v2, v3, p5.c());
    }

    public boolean clearAndInputText(String p2, String p3, kotlin.jvm.functions.Function2 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "callback");
        com.yunke.phonebridge.sdk.inject.f v0_3 = this.sdkOrNull();
        if (v0_3 == null) {
            return 0;
        } else {
            return v0_3.g(p2, this.listener(p4), p3);
        }
    }

    public boolean click(String p2, int p3, int p4, kotlin.jvm.functions.Function2 p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        com.yunke.phonebridge.sdk.inject.f v0_2 = this.sdkOrNull();
        if (v0_2 == null) {
            return 0;
        } else {
            return v0_2.h(p2, this.listener(p5), p3, p4);
        }
    }

    public boolean deleteAndInputText(String p2, int p3, String p4, kotlin.jvm.functions.Function2 p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        com.yunke.phonebridge.sdk.inject.f v0_3 = this.sdkOrNull();
        if (v0_3 == null) {
            return 0;
        } else {
            return v0_3.i(p2, this.listener(p5), p3, p4);
        }
    }

    public boolean deleteText(String p2, int p3, kotlin.jvm.functions.Function2 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "callback");
        com.yunke.phonebridge.sdk.inject.f v0_2 = this.sdkOrNull();
        if (v0_2 == null) {
            return 0;
        } else {
            return v0_2.j(p2, this.listener(p4), p3);
        }
    }

    public boolean doubleClick(String p2, int p3, int p4, kotlin.jvm.functions.Function2 p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        com.yunke.phonebridge.sdk.inject.f v0_2 = this.sdkOrNull();
        if (v0_2 == null) {
            return 0;
        } else {
            return v0_2.k(p2, this.listener(p5), p3, p4);
        }
    }

    public int getScreenHeight()
    {
        int v0_0 = this.sdkOrNull();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.m();
        }
    }

    public int getScreenWidth()
    {
        int v0_0 = this.sdkOrNull();
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.o();
        }
    }

    public boolean hasInjectPermission()
    {
        try {
            String v1_1 = this.sdkOrNull();
        } catch (String v1_2) {
            String v1_3 = v1_2.getMessage();
            String v2_2 = new StringBuilder();
            v2_2.append("hasInjectPermission error: ");
            v2_2.append(v1_3);
            com.yunke.util.j.c("PhoneBridgeHostBridge", v2_2.toString());
            return 0;
        }
        if (v1_1 == null) {
            return 0;
        } else {
            return v1_1.p();
        }
    }

    public void init(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.appContext = p2.getApplicationContext();
        com.yunke.phonebridge.sdk.inject.f v2_2 = this.sdkOrNull();
        if (v2_2 != null) {
            v2_2.A();
        }
        return;
    }

    public boolean inputText(String p2, String p3, kotlin.jvm.functions.Function2 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "callback");
        com.yunke.phonebridge.sdk.inject.f v0_3 = this.sdkOrNull();
        if (v0_3 == null) {
            return 0;
        } else {
            return v0_3.q(p2, this.listener(p4), p3);
        }
    }

    public boolean inputTextAt(String p8, int p9, int p10, String p11, kotlin.jvm.functions.Function2 p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "callback");
        com.yunke.phonebridge.sdk.inject.f v1 = this.sdkOrNull();
        if (v1 == null) {
            return 0;
        } else {
            return v1.r(p8, this.listener(p12), p9, p10, p11);
        }
    }

    public boolean longClick(String p9, int p10, int p11, long p12, kotlin.jvm.functions.Function2 p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "callback");
        com.yunke.phonebridge.sdk.inject.f v1 = this.sdkOrNull();
        if (v1 == null) {
            return 0;
        } else {
            return v1.t(p9, this.listener(p14), p10, p11, p12);
        }
    }

    public boolean longClick(String p2, int p3, int p4, kotlin.jvm.functions.Function2 p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "callback");
        com.yunke.phonebridge.sdk.inject.f v0_2 = this.sdkOrNull();
        if (v0_2 == null) {
            return 0;
        } else {
            return v0_2.s(p2, this.listener(p5), p3, p4);
        }
    }

    public boolean pinch(String p12, int p13, int p14, float p15, float p16, long p17, kotlin.jvm.functions.Function2 p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "callback");
        com.yunke.phonebridge.sdk.inject.f v2 = this.sdkOrNull();
        if (v2 == null) {
            return 0;
        } else {
            return v2.v(p12, this.listener(p19), p13, p14, p15, p16, p17);
        }
    }

    public boolean pinch(String p9, int p10, int p11, float p12, float p13, kotlin.jvm.functions.Function2 p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "callback");
        com.yunke.phonebridge.sdk.inject.f v1 = this.sdkOrNull();
        if (v1 == null) {
            return 0;
        } else {
            return v1.u(p9, this.listener(p14), p10, p11, p12, p13);
        }
    }

    public boolean pressKey(String p2, int p3, kotlin.jvm.functions.Function2 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "callback");
        com.yunke.phonebridge.sdk.inject.f v0_2 = this.sdkOrNull();
        if (v0_2 == null) {
            return 0;
        } else {
            return v0_2.w(p2, this.listener(p4), p3);
        }
    }

    public boolean pressKeyCombo(String p2, int[] p3, kotlin.jvm.functions.Function2 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "keyCodes");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "callback");
        com.yunke.phonebridge.sdk.inject.f v0_3 = this.sdkOrNull();
        if (v0_3 == null) {
            return 0;
        } else {
            return v0_3.x(p2, this.listener(p4), p3);
        }
    }

    public void registerObserver()
    {
        com.yunke.phonebridge.sdk.inject.f v0 = this.sdkOrNull();
        if (v0 != null) {
            v0.A();
        }
        return;
    }

    public boolean swipe(String p12, int p13, int p14, int p15, int p16, long p17, kotlin.jvm.functions.Function2 p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "callback");
        com.yunke.phonebridge.sdk.inject.f v2 = this.sdkOrNull();
        if (v2 == null) {
            return 0;
        } else {
            return v2.F(p12, this.listener(p19), p13, p14, p15, p16, p17);
        }
    }

    public boolean swipe(String p9, int p10, int p11, int p12, int p13, kotlin.jvm.functions.Function2 p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "callback");
        com.yunke.phonebridge.sdk.inject.f v1 = this.sdkOrNull();
        if (v1 == null) {
            return 0;
        } else {
            return v1.E(p9, this.listener(p14), p10, p11, p12, p13);
        }
    }

    public boolean swipePath(String p9, int[] p10, int[] p11, long p12, kotlin.jvm.functions.Function2 p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "xPoints");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "yPoints");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "callback");
        com.yunke.phonebridge.sdk.inject.f v1 = this.sdkOrNull();
        if (v1 == null) {
            return 0;
        } else {
            return v1.G(p9, this.listener(p14), p10, p11, p12);
        }
    }

    public void unregisterObserver()
    {
        com.yunke.phonebridge.sdk.inject.f v0 = this.sdkOrNull();
        if (v0 != null) {
            v0.H();
        }
        return;
    }
}
