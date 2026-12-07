package com.yunke.helper.ui.tree;
public final class TaskTreeHierarchicalDemo$startHierarchicalSelection$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic kotlin.jvm.functions.Function1 a;

    public TaskTreeHierarchicalDemo$startHierarchicalSelection$$inlined$forActivityResult$default$1(kotlin.jvm.functions.Function1 p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p3)
    {
        kotlin.jvm.functions.Function1 v3_1 = p3.getData();
        if (v3_1 != null) {
            kotlin.jvm.functions.Function1 v3_6 = v3_1.getStringExtra("data");
            if (v3_6 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "jsonData");
                if (v3_6.length() <= 0) {
                    this.a.invoke(kotlin.collections.CollectionsKt.emptyList());
                } else {
                    try {
                        kotlin.jvm.functions.Function1 v3_3 = new com.google.gson.Gson().fromJson(v3_6, new com.yunke.helper.ui.tree.TaskTreeHierarchicalDemo$startHierarchicalSelection$1$1$type$1().getType());
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "Gson().fromJson(jsonData, type)");
                        this.a.invoke(((java.util.List) v3_3));
                    } catch (Exception) {
                        this.a.invoke(kotlin.collections.CollectionsKt.emptyList());
                    }
                }
            }
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
