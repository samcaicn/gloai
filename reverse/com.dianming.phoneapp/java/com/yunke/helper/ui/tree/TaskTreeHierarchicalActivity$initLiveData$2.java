package com.yunke.helper.ui.tree;
final class TaskTreeHierarchicalActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity a;

    TaskTreeHierarchicalActivity$initLiveData$2(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p7)
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.M(this.a);
        com.yunke.helper.ui.databinding.ActivityTaskTreeHierarchicalBinding v1 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        int v3_1;
        androidx.recyclerview.widget.RecyclerView v0_5 = v0_2.llLoading;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p7, "isLoading");
        int v4 = 8;
        if (!p7.booleanValue()) {
            v3_1 = 8;
        } else {
            v3_1 = 0;
        }
        v0_5.setVisibility(v3_1);
        androidx.recyclerview.widget.RecyclerView v0_3 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.M(this.a);
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (!p7.booleanValue()) {
            v4 = 0;
        }
        v1.recyclerView.setVisibility(v4);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
