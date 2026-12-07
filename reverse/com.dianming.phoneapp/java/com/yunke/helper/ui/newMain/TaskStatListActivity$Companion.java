package com.yunke.helper.ui.newMain;
public final class TaskStatListActivity$Companion {

    private TaskStatListActivity$Companion()
    {
        return;
    }

    public synthetic TaskStatListActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void a(android.content.Context p4, com.yunke.helper.ui.newMain.screen.TaskSection p5)
    {
        com.yunke.helper.ui.newMain.model.TaskStatSection v5_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "section");
        com.yunke.helper.ui.newMain.model.TaskStatSection v5_5 = com.yunke.helper.ui.newMain.TaskStatListActivity$Companion$WhenMappings.a[p5.ordinal()];
        if (v5_5 == 1) {
            v5_1 = com.yunke.helper.ui.newMain.model.TaskStatSection.e;
        } else {
            if (v5_5 == 2) {
                v5_1 = com.yunke.helper.ui.newMain.model.TaskStatSection.f;
            } else {
                if (v5_5 != 3) {
                    throw new kotlin.NoWhenBranchMatchedException();
                } else {
                    v5_1 = com.yunke.helper.ui.newMain.model.TaskStatSection.e;
                }
            }
        }
        p4.startActivity(new android.content.Intent(p4, com.yunke.helper.ui.newMain.TaskStatListActivity).putExtra("section", v5_1.name()));
        return;
    }
}
