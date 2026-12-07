package com.yunke.helper.ui.tree;
public final class TaskTreeHierarchicalDemo {
    public static final com.yunke.helper.ui.tree.TaskTreeHierarchicalDemo a;
    public static final int b;

    static TaskTreeHierarchicalDemo()
    {
        com.yunke.helper.ui.tree.TaskTreeHierarchicalDemo.a = new com.yunke.helper.ui.tree.TaskTreeHierarchicalDemo();
        return;
    }

    private TaskTreeHierarchicalDemo()
    {
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.tree.TaskTreeHierarchicalDemo p0, android.content.Context p1, boolean p2, java.util.List p3, kotlin.jvm.functions.Function1 p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 1;
        }
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        p0.b(p1, p2, p3, p4);
        return;
    }

    public final void a(android.content.Context p9, kotlin.jvm.functions.Function1 p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "callback");
        com.yunke.helper.ui.tree.TaskTreeHierarchicalDemo.c(this, p9, 0, 0, p10, 4, 0);
        return;
    }

    public final void b(android.content.Context p3, boolean p4, java.util.List p5, kotlin.jvm.functions.Function1 p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "callback");
        android.content.Intent v0_3 = new android.content.Intent(p3, com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity);
        v0_3.putExtra("showUser", p4);
        if (p5 != 0) {
            v0_3.putExtra("data", com.yunke.util.GsonUtils.a.d(p5));
        }
        if (!(p3 instanceof androidx.fragment.app.FragmentActivity)) {
            p3.startActivity(v0_3);
            return;
        } else {
            com.demon.core.DeMonActivityResult v3_2 = com.demon.corektx.ActivityResultApiKt.getActivityResult(((androidx.fragment.app.FragmentActivity) p3));
            if (v3_2 != null) {
                v3_2.c(v0_3, 0, new com.yunke.helper.ui.tree.TaskTreeHierarchicalDemo$startHierarchicalSelection$$inlined$forActivityResult$default$1(p6));
                return;
            } else {
                return;
            }
        }
    }

    public final void d(android.content.Context p9, kotlin.jvm.functions.Function1 p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "callback");
        com.yunke.helper.ui.tree.TaskTreeHierarchicalDemo.c(this, p9, 1, 0, p10, 4, 0);
        return;
    }

    public final void e(android.content.Context p2, java.util.List p3, kotlin.jvm.functions.Function1 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "preSelectedData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "callback");
        this.b(p2, 1, p3, p4);
        return;
    }
}
