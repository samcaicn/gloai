package com.yunke.helper.ui.function.viewModel;
public final class FunctionSendMessageViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int g = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.LiveData d;
    private final java.util.Map e;
    private final androidx.lifecycle.MutableLiveData f;

    static FunctionSendMessageViewModel()
    {
        return;
    }

    public FunctionSendMessageViewModel()
    {
        androidx.lifecycle.MutableLiveData v0_5 = new androidx.lifecycle.MutableLiveData();
        this.a = v0_5;
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = v0_5;
        this.e = new java.util.LinkedHashMap();
        this.f = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void a(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tabItem");
        com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel$getCount$2 v0_4 = new com.yunke.common.net.request.StatusTypeBody();
        String v1_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p4, 10));
        retrofit2.Call v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            v1_2.add(String.valueOf(((com.yunke.repository.model.TabItem) v4_1.next()).getId()));
        }
        v0_4.setTypes(v1_2);
        v0_4.setDate(com.blankj.utilcode.util.p1.c(com.blankj.utilcode.util.p1.K(), "yyyy-MM-dd"));
        com.yunke.common.net.d.witchNewWxz().z2(v0_4).enqueue(new com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel$getCount$2(this));
        return;
    }

    public final int b(com.yunke.repository.model.TabItem p9)
    {
        String v0_2 = ((java.util.Map) this.f.getValue());
        if (v0_2 == null) {
            com.yunke.util.LogUtils.a.c("---it---nnnnnnnn");
            return 0;
        } else {
            int v5_0;
            String v3_1 = com.yunke.util.GsonUtils.a.d(v0_2);
            Integer v4 = 0;
            if (p9 == 0) {
                v5_0 = 0;
            } else {
                v5_0 = Integer.valueOf(p9.getId());
            }
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("---it---");
            v6_1.append(v3_1);
            v6_1.append("----itemTab?.id--");
            v6_1.append(v5_0);
            com.yunke.util.LogUtils.a.c(v6_1.toString());
            if (p9 != 0) {
                v4 = Integer.valueOf(p9.getId());
            }
            int v9_4 = ((Integer) v0_2.get(String.valueOf(v4)));
            if (v9_4 == 0) {
                return 0;
            } else {
                return v9_4.intValue();
            }
        }
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.b;
    }

    public final com.yunke.repository.model.TabItem d(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "tab");
        java.util.Iterator v0_4 = ((com.yunke.repository.model.HomeFunctionItem) this.b.getValue());
        Object v1 = 0;
        if (v0_4 != null) {
            java.util.Iterator v0_5 = v0_4.getTabItem();
            if (v0_5 != null) {
                java.util.Iterator v0_1 = v0_5.iterator();
                while (v0_1.hasNext()) {
                    Object v2_1 = v0_1.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TabItem) v2_1).getType(), p5)) {
                        v1 = v2_1;
                        break;
                    }
                }
                v1 = ((com.yunke.repository.model.TabItem) v1);
            }
        }
        return v1;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.f;
    }

    public void extras(android.os.Bundle p5)
    {
        super.extras(p5);
        if (p5 != null) {
            java.util.List v5_3 = ((com.yunke.repository.model.HomeFunctionItem) p5.getParcelable("functionItem"));
            if (v5_3 != null) {
                Object v1_0 = com.yunke.util.GsonUtils.a.d(v5_3);
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("----设置extras---");
                v2_1.append(v1_0);
                com.yunke.util.LogUtils.a.c(v2_1.toString());
                this.b.setValue(v5_3);
                this.a.setValue(((com.yunke.repository.model.TabItem) kotlin.collections.CollectionsKt.first(v5_3.getTabItem())).getType());
                this.c.setValue(kotlin.collections.CollectionsKt.first(v5_3.getTabItem()));
                this.a(v5_3.getTabItem());
            }
        }
        return;
    }

    public final androidx.lifecycle.LiveData f()
    {
        return this.d;
    }

    public final androidx.lifecycle.MutableLiveData g()
    {
        return this.c;
    }

    public final Object h(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tab");
        int v2_1 = this.e.get(p2);
        if (v2_1 == 0) {
            v2_1 = 0;
        }
        return v2_1;
    }

    public final void i(String p2, Object p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tab");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "setting");
        this.e.put(p2, p3);
        return;
    }

    public final void j(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tabString");
        this.a.setValue(p4);
        java.util.Iterator v0_6 = ((com.yunke.repository.model.HomeFunctionItem) this.b.getValue());
        if (v0_6 != null) {
            java.util.Iterator v0_1 = v0_6.getTabItem();
            if (v0_1 != null) {
                java.util.Iterator v0_2 = v0_1.iterator();
                while (v0_2.hasNext()) {
                    com.yunke.repository.model.TabItem v1_1 = v0_2.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TabItem) v1_1).getType(), p4)) {
                    }
                    com.yunke.repository.model.TabItem v1_2 = ((com.yunke.repository.model.TabItem) v1_1);
                    if (v1_2 != null) {
                        this.c.setValue(v1_2);
                    }
                }
                v1_1 = 0;
            }
        }
        return;
    }
}
