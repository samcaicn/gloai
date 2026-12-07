package com.yunke.rpa.capture;
public final class ScreenCaptureRequest {
    public static final com.yunke.rpa.capture.ScreenCaptureRequest$Companion b;
    private static com.yunke.rpa.capture.ScreenCaptureRequest c;
    private com.yunke.rpa.capture.ScreenCaptureIntent a;

    static ScreenCaptureRequest()
    {
        com.yunke.rpa.capture.ScreenCaptureRequest.b = new com.yunke.rpa.capture.ScreenCaptureRequest$Companion(0);
        return;
    }

    public ScreenCaptureRequest()
    {
        return;
    }

    public static final synthetic com.yunke.rpa.capture.ScreenCaptureRequest a()
    {
        return com.yunke.rpa.capture.ScreenCaptureRequest.c;
    }

    public static final synthetic void b(com.yunke.rpa.capture.ScreenCaptureRequest p0)
    {
        com.yunke.rpa.capture.ScreenCaptureRequest.c = p0;
        return;
    }

    public final void c(android.content.Context p2, String p3, String p4, android.graphics.Rect p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "friendPhoneRemark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "nikeName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "rect");
        com.yunke.rpa.capture.ScreenCaptureService.e.a(p2, p3, p4, p5);
        return;
    }

    public final void d(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        com.yunke.rpa.capture.ScreenCaptureService.e.e(p2);
        return;
    }

    public final void e(android.content.Context p2, android.graphics.Rect p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "rect");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        com.yunke.rpa.capture.ScreenCaptureService.e.b(p2, p3, p4);
        return;
    }

    public final void f(android.content.Context p13, android.graphics.Rect p14, String p15, String p16, int p17, int p18, String p19, String p20, String p21, int p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "rect");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "cusId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "cusWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "cusWxNickName");
        com.yunke.rpa.capture.ScreenCaptureService.e.d(p13, p14, p15, p16, p17, p18, p19, p20, p21, p22);
        return;
    }

    public final void g(android.content.Context p8, String p9, String p10, String p11, android.graphics.Rect p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "wechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "friendsWechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "rect");
        com.yunke.rpa.capture.ScreenCaptureService.e.c(p8, p9, p10, p11, p12);
        return;
    }

    public final com.yunke.rpa.capture.ScreenCaptureIntent h()
    {
        return this.a;
    }

    public final boolean i(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        com.yunke.rpa.capture.ScreenCaptureRequestActivity$Companion v0_1 = this.a;
        if (v0_1 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            if (v0_1.f() == -1) {
                return 1;
            }
        }
        com.yunke.rpa.capture.ScreenCaptureRequestActivity.a.a(p3);
        return 0;
    }

    public final boolean j()
    {
        int v0_0 = this.a;
        if (v0_0 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            if (v0_0.f() == -1) {
                return 1;
            }
        }
        return 0;
    }

    public final void k(com.yunke.rpa.capture.ScreenCaptureIntent p1)
    {
        this.a = p1;
        return;
    }
}
