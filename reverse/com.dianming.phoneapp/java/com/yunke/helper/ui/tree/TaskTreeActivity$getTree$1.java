package com.yunke.helper.ui.tree;
public final class TaskTreeActivity$getTree$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.tree.TaskTreeActivity a;

    TaskTreeActivity$getTree$1(com.yunke.helper.ui.tree.TaskTreeActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p1)
    {
        super.onError(p1);
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p4)
    {
        if ((p4 != null) && ((p4.getData() != null) && (p4.getData().size() > 0))) {
            androidx.fragment.app.FragmentTransaction v0_0 = com.yunke.helper.ui.tree.TaskTreeActivity.K(this.a);
            androidx.fragment.app.FragmentTransaction v4_1 = p4.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "body.data");
            v0_0.a("root_data_key", v4_1);
            this.a.getSupportFragmentManager().beginTransaction().replace(2131362831, com.yunke.helper.ui.tree.TaskTreeFragment.i.a("root_data_key", "组织架构", com.yunke.helper.ui.tree.TaskTreeActivity.J(this.a))).commit();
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
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
