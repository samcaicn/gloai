package com.yunke.helper.ui.tree;
public final class TaskTreeFragment$nextDept$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.tree.TaskTreeFragment a;
    final synthetic android.widget.CheckBox b;
    final synthetic String c;
    final synthetic String d;
    final synthetic int e;

    TaskTreeFragment$nextDept$1(com.yunke.helper.ui.tree.TaskTreeFragment p1, android.widget.CheckBox p2, String p3, String p4, int p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        super.onError(p2);
        com.yunke.common.util.a.b(this.a.requireContext(), "加载异常");
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p9)
    {
        if (p9) {
            boolean v9_1 = p9.getData();
            if (v9_1) {
                com.yunke.helper.ui.tree.TaskTreeFragment v0 = this.a;
                com.yunke.helper.ui.tree.viewModel.TaskTreeViewModel v1_3 = this.b;
                String v2 = this.c;
                String v3 = this.d;
                if (v9_1.isEmpty()) {
                    com.yunke.helper.ui.tree.TaskTreeFragment.q(v0, v1_3, this.e);
                } else {
                    int v4_1;
                    int v4_0 = v0.getActivity();
                    if (!(v4_0 instanceof com.yunke.helper.ui.tree.TaskTreeActivity)) {
                        v4_1 = 0;
                    } else {
                        v4_1 = ((com.yunke.helper.ui.tree.TaskTreeActivity) v4_0);
                    }
                    if (v1_3.isChecked()) {
                        com.yunke.helper.ui.tree.viewModel.TaskTreeViewModel v1_1 = v9_1.iterator();
                        while (v1_1.hasNext()) {
                            com.yunke.common.net.entity.WxzTreeEntity v5_4 = ((com.yunke.common.net.entity.WxzTreeEntity) v1_1.next());
                            com.yunke.helper.ui.tree.viewModel.TaskTreeViewModel v6 = com.yunke.helper.ui.tree.TaskTreeFragment.p(v0);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "it");
                            v6.l(1, v5_4);
                        }
                    }
                    com.yunke.helper.ui.tree.TaskTreeFragment.p(v0).a(v2, v9_1);
                    if (v4_1 != 0) {
                        v4_1.L(v2, v3, com.yunke.helper.ui.tree.TaskTreeFragment.o(v0));
                        return;
                    }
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
        super.onFailure(p2, p3);
        com.yunke.common.util.a.b(this.a.requireContext(), "网络异常");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
