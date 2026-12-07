package com.yunke.rpa.capture;
public final class ScreenCaptureService$Companion {

    private ScreenCaptureService$Companion()
    {
        return;
    }

    public synthetic ScreenCaptureService$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void a(android.content.Context p7, String p8, String p9, android.graphics.Rect p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "friendPhoneRemark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "nikeName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "rect");
        android.content.Intent v3_1 = new android.content.Intent();
        v3_1.setClass(p7, com.yunke.rpa.capture.ScreenCaptureService);
        v3_1.putExtra("type", 2);
        v3_1.putExtra("friendPhoneRemark", p8);
        v3_1.putExtra("nikeName", p9);
        v3_1.putExtra("rect", p10);
        p7.startService(v3_1);
        return;
    }

    public final void b(android.content.Context p6, android.graphics.Rect p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "rect");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model");
        android.content.Intent v2_1 = new android.content.Intent();
        v2_1.setClass(p6, com.yunke.rpa.capture.ScreenCaptureService);
        v2_1.putExtra("type", 4);
        v2_1.putExtra("rect", p7);
        v2_1.putExtra("model", p8);
        p6.startService(v2_1);
        return;
    }

    public final void c(android.content.Context p8, String p9, String p10, String p11, android.graphics.Rect p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "wechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "friendsWechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "rect");
        android.content.Intent v4_1 = new android.content.Intent();
        v4_1.setClass(p8, com.yunke.rpa.capture.ScreenCaptureService);
        v4_1.putExtra("type", 1);
        v4_1.putExtra("userId", p9);
        v4_1.putExtra("wechatId", p10);
        v4_1.putExtra("friendsWechatId", p11);
        v4_1.putExtra("rect", p12);
        p8.startService(v4_1);
        return;
    }

    public final void d(android.content.Context p17, android.graphics.Rect p18, String p19, String p20, int p21, int p22, String p23, String p24, String p25, int p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "rect");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "cusId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "cusWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "cusWxNickName");
        android.content.Intent v13_1 = new android.content.Intent();
        v13_1.setClass(p17, com.yunke.rpa.capture.ScreenCaptureService);
        v13_1.putExtra("type", 3);
        v13_1.putExtra("rect", p18);
        v13_1.putExtra("key", p19);
        v13_1.putExtra("cusId", p20);
        v13_1.putExtra("doStatus", p21);
        v13_1.putExtra("cusStatus", p22);
        v13_1.putExtra("userWxId", p23);
        v13_1.putExtra("cusWxId", p24);
        v13_1.putExtra("cusWxNickName", p25);
        v13_1.putExtra("cusIsFriend", p26);
        p17.startService(v13_1);
        return;
    }

    public final void e(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        p3.startService(new android.content.Intent(p3, com.yunke.rpa.capture.ScreenCaptureService));
        return;
    }
}
