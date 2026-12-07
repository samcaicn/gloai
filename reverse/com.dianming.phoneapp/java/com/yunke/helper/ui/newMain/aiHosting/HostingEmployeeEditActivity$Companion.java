package com.yunke.helper.ui.newMain.aiHosting;
public final class HostingEmployeeEditActivity$Companion {

    private HostingEmployeeEditActivity$Companion()
    {
        return;
    }

    public synthetic HostingEmployeeEditActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic android.content.Intent b(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity$Companion p9, android.content.Context p10, String p11, String p12, String p13, boolean p14, boolean p15, boolean p16, int p17, Object p18)
    {
        boolean v8;
        if ((p17 & 64) == 0) {
            v8 = p16;
        } else {
            v8 = 0;
        }
        return p9.a(p10, p11, p12, p13, p14, p15, v8);
    }

    public final android.content.Intent a(android.content.Context p4, String p5, String p6, String p7, boolean p8, boolean p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "robotName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "robotType");
        android.content.Intent v1_0 = new android.content.Intent(p4, com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity);
        v1_0.putExtra("chooseRobotId", p5);
        v1_0.putExtra("chooseRobotName", p6);
        v1_0.putExtra("robotType", p7);
        v1_0.putExtra("onlyOne", p8);
        v1_0.putExtra("isOther", p9);
        v1_0.putExtra("isCreate", p10);
        return v1_0;
    }
}
