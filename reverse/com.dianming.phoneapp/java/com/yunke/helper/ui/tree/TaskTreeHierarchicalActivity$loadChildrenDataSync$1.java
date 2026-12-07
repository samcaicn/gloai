package com.yunke.helper.ui.tree;
public final class TaskTreeHierarchicalActivity$loadChildrenDataSync$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity a;
    final synthetic String b;
    final synthetic com.yunke.helper.ui.tree.model.TreeNode c;

    TaskTreeHierarchicalActivity$loadChildrenDataSync$1(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p1, String p2, com.yunke.helper.ui.tree.model.TreeNode p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p1)
    {
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p6)
    {
        if (p6 != null) {
            java.util.List v6_1 = p6.getData();
            if (v6_1 != null) {
                com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity v0 = this.a;
                boolean v1_1 = this.b;
                com.yunke.helper.ui.tree.model.TreeNode v2 = this.c;
                java.util.Map v3 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.N(v0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "parentId");
                v3.put(v1_1, v6_1);
                if (!v6_1.isEmpty()) {
                    com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.K(v0, v2, v6_1);
                }
            }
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
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
