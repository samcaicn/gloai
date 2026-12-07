package com.yunke.helper.ui.newMain.aiHosting;
public final class HostingModelChooseActivity$Companion {

    private HostingModelChooseActivity$Companion()
    {
        return;
    }

    public synthetic HostingModelChooseActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final android.content.Intent a(android.content.Context p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "robotType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "currentModelId");
        android.content.Intent v1_2 = new android.content.Intent(p4, com.yunke.helper.ui.newMain.aiHosting.HostingModelChooseActivity);
        v1_2.putExtra("robotType", p5);
        if ((!kotlin.text.StringsKt.isBlank(p6)) && (!kotlin.jvm.internal.Intrinsics.areEqual(p6, "null"))) {
            v1_2.putExtra("id", p6);
        }
        return v1_2;
    }
}
