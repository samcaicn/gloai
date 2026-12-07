package com.yunke.helper.ui.newMain.aiHosting;
public final class HostingPlatformSettingActivity$Companion {

    private HostingPlatformSettingActivity$Companion()
    {
        return;
    }

    public synthetic HostingPlatformSettingActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final android.content.Intent a(android.content.Context p5, String p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "occlusionStatus");
        android.content.Intent v2_1 = new android.content.Intent(p5, com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity);
        v2_1.putExtra("platform", p6);
        if ((p7 != null) && (!kotlin.text.StringsKt.isBlank(p7))) {
            v2_1.putExtra("msgReplyConfigs", p7);
        }
        v2_1.putExtra("occlusionStatus", p8);
        return v2_1;
    }
}
