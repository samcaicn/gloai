package com.yunke.helper.ui.newMain.aiHosting;
public final class HostingEmployeeChooseActivity$Companion {

    private HostingEmployeeChooseActivity$Companion()
    {
        return;
    }

    public synthetic HostingEmployeeChooseActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic android.content.Intent b(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity$Companion p6, android.content.Context p7, String p8, String p9, String p10, boolean p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = "";
        }
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        return p6.a(p7, p8, p9, p10, p11);
    }

    public final android.content.Intent a(android.content.Context p3, String p4, String p5, String p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "currentRobotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "currentRobotType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "currentRobotName");
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity);
        if (!kotlin.text.StringsKt.isBlank(p4)) {
            v0_1.putExtra("robotId", p4);
            v0_1.putExtra("robotType", p5);
            if (!kotlin.text.StringsKt.isBlank(p6)) {
                v0_1.putExtra("robotName", p6);
            }
        }
        if (p7) {
            v0_1.putExtra("onlyChoose", 1);
        }
        return v0_1;
    }
}
