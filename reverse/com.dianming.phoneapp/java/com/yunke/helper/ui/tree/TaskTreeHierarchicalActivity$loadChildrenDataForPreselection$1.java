package com.yunke.helper.ui.tree;
public final class TaskTreeHierarchicalActivity$loadChildrenDataForPreselection$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.tree.model.TreeNode a;
    final synthetic com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity b;
    final synthetic String c;

    TaskTreeHierarchicalActivity$loadChildrenDataForPreselection$1(com.yunke.helper.ui.tree.model.TreeNode p1, com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        com.yunke.util.LogUtils.a.c("预选节点加载子数据失败");
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p8)
    {
        com.yunke.util.LogUtils v0 = com.yunke.util.LogUtils.a;
        StringBuilder v1_4 = this.a.m().getName();
        String v2_5 = new StringBuilder();
        v2_5.append("预选节点网络请求成功: ");
        v2_5.append(v1_4);
        v0.c(v2_5.toString());
        if (p8 != null) {
            String v8_1 = p8.getData();
            if (v8_1 != null) {
                StringBuilder v1_2 = this.b;
                String v2_0 = this.c;
                com.yunke.helper.ui.tree.model.TreeNode v3_0 = this.a;
                String v4_0 = v8_1.size();
                String v5_1 = new StringBuilder();
                v5_1.append("预选节点获取到 ");
                v5_1.append(v4_0);
                v5_1.append(" 个子项");
                v0.c(v5_1.toString());
                String v4_3 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.N(v1_2);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "parentId");
                v4_3.put(v2_0, v8_1);
                if (!v8_1.isEmpty()) {
                    com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.K(v1_2, v3_0, v8_1);
                    if (v3_0.m().isChecked()) {
                        String v8_5 = v3_0.m().getName();
                        String v2_3 = new StringBuilder();
                        v2_3.append("父节点已预选，应用级联选择（预选网络）: ");
                        v2_3.append(v8_5);
                        v0.c(v2_3.toString());
                        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.S(v1_2, v3_0);
                    }
                    String v8_7 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.O(v1_2);
                    if (v8_7 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v8_7 = 0;
                    }
                    v8_7.expandNodeWithData(v3_0);
                    com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.V(v1_2);
                    com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.T(v1_2);
                    String v8_10 = v3_0.l().size();
                    StringBuilder v1_6 = new StringBuilder();
                    v1_6.append("预选级联完成，子节点数量: ");
                    v1_6.append(v8_10);
                    v0.c(v1_6.toString());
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
        com.yunke.util.LogUtils.a.c("预选节点网络异常");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
