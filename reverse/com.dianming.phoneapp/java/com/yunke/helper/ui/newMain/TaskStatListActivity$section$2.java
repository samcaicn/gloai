package com.yunke.helper.ui.newMain;
final class TaskStatListActivity$section$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.TaskStatListActivity a;

    TaskStatListActivity$section$2(com.yunke.helper.ui.newMain.TaskStatListActivity p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final com.yunke.helper.ui.newMain.model.TaskStatSection a()
    {
        com.yunke.helper.ui.newMain.model.TaskStatSection v0_1 = this.a.getIntent();
        if (v0_1 != null) {
            com.yunke.helper.ui.newMain.model.TaskStatSection v0_3 = v0_1.getStringExtra("section");
            if (v0_3 != null) {
                com.yunke.helper.ui.newMain.model.TaskStatSection[] v1_1 = com.yunke.helper.ui.newMain.model.TaskStatSection.values();
                int v3 = 0;
                while (v3 < v1_1.length) {
                    int v4 = v1_1[v3];
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v4.name(), v0_3)) {
                        v3++;
                    }
                    if (v4 != 0) {
                        return v4;
                    }
                }
                v4 = 0;
            }
        }
        return com.yunke.helper.ui.newMain.model.TaskStatSection.e;
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
