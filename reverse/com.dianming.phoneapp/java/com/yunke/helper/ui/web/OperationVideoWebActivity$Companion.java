package com.yunke.helper.ui.web;
public final class OperationVideoWebActivity$Companion {

    private OperationVideoWebActivity$Companion()
    {
        return;
    }

    public synthetic OperationVideoWebActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void a(android.app.Activity p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskKey");
        android.content.Intent v2_1 = new android.content.Intent(p5, com.yunke.helper.ui.web.OperationVideoWebActivity);
        v2_1.putExtra("title", p6);
        v2_1.putExtra("taskKey", p7);
        p5.startActivity(v2_1);
        return;
    }
}
