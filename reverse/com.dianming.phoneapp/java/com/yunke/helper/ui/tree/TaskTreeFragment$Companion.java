package com.yunke.helper.ui.tree;
public final class TaskTreeFragment$Companion {

    private TaskTreeFragment$Companion()
    {
        return;
    }

    public synthetic TaskTreeFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.helper.ui.tree.TaskTreeFragment a(String p4, String p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "dataKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        com.yunke.helper.ui.tree.TaskTreeFragment v1_2 = new com.yunke.helper.ui.tree.TaskTreeFragment();
        android.os.Bundle v2_1 = new android.os.Bundle();
        v2_1.putString("dataKey", p4);
        v2_1.putString("title", p5);
        v2_1.putBoolean("showUser", p6);
        v1_2.setArguments(v2_1);
        return v1_2;
    }
}
