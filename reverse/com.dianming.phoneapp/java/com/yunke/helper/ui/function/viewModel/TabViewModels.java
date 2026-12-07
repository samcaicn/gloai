package com.yunke.helper.ui.function.viewModel;
public final class TabViewModels extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int g = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final androidx.lifecycle.MutableLiveData c;
    private final java.util.Map d;
    private final androidx.lifecycle.MutableLiveData e;
    private final androidx.lifecycle.MutableLiveData f;

    static TabViewModels()
    {
        return;
    }

    public TabViewModels()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new java.util.LinkedHashMap();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void a(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tabItem");
        com.yunke.helper.ui.function.viewModel.TabViewModels$getCount$2 v0_4 = new com.yunke.common.net.request.StatusTypeBody();
        String v1_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p4, 10));
        retrofit2.Call v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            v1_2.add(String.valueOf(((com.yunke.repository.model.TabItem) v4_1.next()).getId()));
        }
        v0_4.setTypes(v1_2);
        v0_4.setDate(com.blankj.utilcode.util.p1.c(com.blankj.utilcode.util.p1.K(), "yyyy-MM-dd"));
        com.yunke.common.net.d.witchNewWxz().z2(v0_4).enqueue(new com.yunke.helper.ui.function.viewModel.TabViewModels$getCount$2(this));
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

    public final void c(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "tabItem");
        if (!com.yunke.common.utils.b0.m()) {
            com.yunke.helper.ui.function.viewModel.TabViewModels$getFunctionNotVipStatus$2 v0_4 = com.yunke.common.net.d.with();
            String v1_5 = new com.yunke.common.net.request.BatchNonVipFunctionStatusBody();
            java.util.Date v2_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p5, 10));
            retrofit2.Call v5_1 = p5.iterator();
            while (v5_1.hasNext()) {
                v2_0.add(String.valueOf(((com.yunke.repository.model.TabItem) v5_1.next()).getId()));
            }
            v0_4.x0(v1_5.setFunction(v2_0).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date())).setQuery("1").setUse("1").setForward("1")).enqueue(new com.yunke.helper.ui.function.viewModel.TabViewModels$getFunctionNotVipStatus$2(this));
            return;
        } else {
            return;
        }
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.b;
    }

    public final com.yunke.repository.model.TabItem e(String p5)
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

    public final androidx.lifecycle.MutableLiveData f()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData g()
    {
        return this.f;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.a;
    }

    public final androidx.lifecycle.MutableLiveData i()
    {
        return this.c;
    }

    public final Object j(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tab");
        int v2_1 = this.d.get(p2);
        if (v2_1 == 0) {
            v2_1 = 0;
        }
        return v2_1;
    }

    public final void k(android.os.Bundle p5)
    {
        if (p5 != null) {
            java.util.List v5_2 = ((com.yunke.repository.model.HomeFunctionItem) p5.getParcelable("functionItem"));
            if (v5_2 != null) {
                androidx.lifecycle.MutableLiveData v1_4;
                androidx.lifecycle.MutableLiveData v1_7 = com.yunke.util.GsonUtils.a.d(v5_2);
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("----设置extras---");
                v2_1.append(v1_7);
                com.yunke.util.LogUtils.a.c(v2_1.toString());
                this.b.setValue(v5_2);
                com.yunke.repository.model.TabItem v0_2 = this.a;
                androidx.lifecycle.MutableLiveData v1_3 = ((com.yunke.repository.model.TabItem) kotlin.collections.CollectionsKt.firstOrNull(v5_2.getTabItem()));
                if (v1_3 == null) {
                    v1_4 = 0;
                } else {
                    v1_4 = v1_3.getType();
                }
                v0_2.setValue(v1_4);
                com.yunke.repository.model.TabItem v0_5 = ((com.yunke.repository.model.TabItem) kotlin.collections.CollectionsKt.firstOrNull(v5_2.getTabItem()));
                if (v0_5 != null) {
                    this.c.setValue(v0_5);
                }
                this.a(v5_2.getTabItem());
            }
        }
        return;
    }

    public final void l(String p2, Object p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tab");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "setting");
        this.d.put(p2, p3);
        return;
    }

    public final void m(String p4)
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
