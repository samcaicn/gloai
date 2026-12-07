package com.yunke.helper.ui.tree.viewModel;
public final class TaskTreeSearchViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int d = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final java.util.Set b;
    private final java.util.HashMap c;

    static TaskTreeSearchViewModel()
    {
        return;
    }

    public TaskTreeSearchViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new java.util.LinkedHashSet();
        this.c = new java.util.HashMap();
        return;
    }

    public final java.util.HashMap a()
    {
        return this.c;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.a;
    }

    public final java.util.Set c()
    {
        return this.b;
    }

    public final void d(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "keyword");
        com.yunke.common.net.d.C().i(new com.yunke.common.net.request.WxzTreeBody().keyword(p3).showUser(1).onlyUseAuth(1).productIds(kotlin.collections.CollectionsKt.listOf("wxz"))).enqueue(new com.yunke.helper.ui.tree.viewModel.TaskTreeSearchViewModel$search$1(this));
        return;
    }

    public final void e(boolean p3, com.yunke.common.net.entity.WxzTreeEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "entity");
        if (p3 == null) {
            if (this.b.contains(p4.getId())) {
                this.b.remove(p4.getId());
            }
            this.c.remove(p4.getId());
            return;
        } else {
            if (!this.b.contains(p4.getId())) {
                java.util.HashMap v3_4 = this.b;
                String v1_0 = p4.getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "entity.id");
                v3_4.add(v1_0);
            }
            java.util.HashMap v3_6 = this.c;
            String v1_1 = p4.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "entity.id");
            v3_6.put(v1_1, p4);
            return;
        }
    }
}
