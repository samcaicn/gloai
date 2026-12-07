package com.yunke.helper.ui.tree;
public final class TaskTreeHierarchicalActivity$loadRootData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity a;

    TaskTreeHierarchicalActivity$loadRootData$1(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.P(this.a).n(0);
        com.yunke.common.util.a.b(this.a, "加载失败");
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p7)
    {
        android.widget.LinearLayout v7_1;
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.P(this.a).n(0);
        android.widget.LinearLayout v2 = 0;
        if (p7 == null) {
            v7_1 = 0;
        } else {
            android.widget.LinearLayout v7_9 = p7.getData();
            if (v7_9 == null) {
            } else {
                int v3_0 = this.a;
                if (v7_9.isEmpty()) {
                    android.widget.LinearLayout v7_2 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.M(v3_0);
                    if (v7_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v7_2 = 0;
                    }
                    v7_2.llEmpty.setVisibility(0);
                } else {
                    com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.N(v3_0).put("root", v7_9);
                    com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.L(v3_0, v7_9);
                    android.widget.LinearLayout v7_4 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.M(v3_0);
                    if (v7_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v7_4 = 0;
                    }
                    v7_4.llEmpty.setVisibility(8);
                }
                v7_1 = kotlin.Unit.INSTANCE;
            }
        }
        if (v7_1 == null) {
            android.widget.LinearLayout v7_7 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.M(this.a);
            if (v7_7 != null) {
                v2 = v7_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.llEmpty.setVisibility(0);
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.P(this.a).n(0);
        com.yunke.common.util.a.b(this.a, "网络异常");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
