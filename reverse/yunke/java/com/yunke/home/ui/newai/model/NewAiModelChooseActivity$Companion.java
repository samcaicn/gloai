package com.yunke.home.ui.newai.model;
public final class NewAiModelChooseActivity$Companion {

    private NewAiModelChooseActivity$Companion()
    {
        return;
    }

    public synthetic NewAiModelChooseActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic void start$default(com.yunke.home.ui.newai.model.NewAiModelChooseActivity$Companion p0, android.content.Context p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.start(p1, p2);
        return;
    }

    public final void start(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.newai.model.NewAiModelChooseActivity);
        if (p3 != null) {
            v1_1.putExtra("selected_model_id", p3);
        }
        p2.startActivity(v1_1);
        return;
    }
}
