package com.yunke.helper.ui.function.viewModel;
public final class FunctionOnlyViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int r = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.MutableLiveData d;
    private final androidx.compose.runtime.MutableState e;
    private final androidx.compose.runtime.MutableState f;
    private final androidx.compose.runtime.MutableState g;
    private final androidx.compose.runtime.snapshots.SnapshotStateMap h;
    private final androidx.compose.runtime.MutableState i;
    private final androidx.compose.runtime.MutableState j;
    private final androidx.compose.runtime.MutableState k;
    private final androidx.compose.runtime.MutableState l;
    private final androidx.compose.runtime.MutableState m;
    private final androidx.compose.runtime.MutableState n;
    private final androidx.compose.runtime.MutableState o;
    private final androidx.compose.runtime.MutableState p;
    private final androidx.compose.runtime.MutableState q;

    static FunctionOnlyViewModel()
    {
        return;
    }

    public FunctionOnlyViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        this.f = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        this.g = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(0), 0, 2, 0);
        this.h = androidx.compose.runtime.SnapshotStateKt.mutableStateMapOf();
        androidx.compose.runtime.MutableState v3_6 = Boolean.FALSE;
        this.i = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(v3_6, 0, 2, 0);
        this.j = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(v3_6, 0, 2, 0);
        this.k = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("1", 0, 2, 0);
        this.l = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("100", 0, 2, 0);
        this.m = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        this.n = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("5", 0, 2, 0);
        this.o = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        this.p = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
        this.q = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(new java.util.ArrayList(), 0, 2, 0);
        return;
    }

    private final void A(String p2)
    {
        this.f.setValue(p2);
        return;
    }

    private final void B(String p2)
    {
        this.e.setValue(p2);
        return;
    }

    private final void C(int p2)
    {
        this.g.setValue(Integer.valueOf(p2));
        return;
    }

    private final void D(java.util.List p2)
    {
        this.q.setValue(p2);
        return;
    }

    private final void E(String p2)
    {
        this.m.setValue(p2);
        return;
    }

    private final void t(String p2)
    {
        this.o.setValue(p2);
        return;
    }

    private final void u(boolean p2)
    {
        this.j.setValue(Boolean.valueOf(p2));
        return;
    }

    private final void v(boolean p2)
    {
        this.i.setValue(Boolean.valueOf(p2));
        return;
    }

    private final void w(String p2)
    {
        this.p.setValue(p2);
        return;
    }

    private final void x(String p2)
    {
        this.l.setValue(p2);
        return;
    }

    private final void y(String p2)
    {
        this.k.setValue(p2);
        return;
    }

    private final void z(String p2)
    {
        this.n.setValue(p2);
        return;
    }

    public final void F(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.t(p2);
        return;
    }

    public final void G(boolean p1)
    {
        this.u(p1);
        return;
    }

    public final void H(boolean p1)
    {
        this.v(p1);
        return;
    }

    public final void I(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.w(p2);
        return;
    }

    public final void J(int p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        this.h.put(Integer.valueOf(p2), p3);
        return;
    }

    public final void K(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.A(p2);
        return;
    }

    public final void L(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.B(p2);
        return;
    }

    public final void M(int p1)
    {
        this.C(p1);
        return;
    }

    public final void N(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNull(p2, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
        this.D(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p2));
        return;
    }

    public final void O(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.x(p2);
        return;
    }

    public final void P(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.y(p2);
        return;
    }

    public final void Q(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.z(p2);
        return;
    }

    public final void R(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.E(p2);
        return;
    }

    public final void a(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tabItem");
        com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel$getCount$2 v0_4 = new com.yunke.common.net.request.StatusTypeBody();
        String v1_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p4, 10));
        retrofit2.Call v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            v1_2.add(String.valueOf(((com.yunke.repository.model.TabItem) v4_1.next()).getId()));
        }
        v0_4.setTypes(v1_2);
        v0_4.setDate(com.blankj.utilcode.util.p1.c(com.blankj.utilcode.util.p1.K(), "yyyy-MM-dd"));
        com.yunke.common.net.d.witchNewWxz().z2(v0_4).enqueue(new com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel$getCount$2(this));
        return;
    }

    public final String b()
    {
        return ((String) this.o.getValue());
    }

    public final boolean c()
    {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    public final int d()
    {
        int v0_2 = ((java.util.Map) this.d.getValue());
        if (v0_2 == 0) {
            com.yunke.util.LogUtils.a.c("---it---nnnnnnnn");
            return 0;
        } else {
            int v4_3;
            String v3_1 = com.yunke.util.GsonUtils.a.d(v0_2);
            int v4_2 = ((com.yunke.repository.model.TabItem) this.c.getValue());
            Integer v5 = 0;
            if (v4_2 == 0) {
                v4_3 = 0;
            } else {
                v4_3 = Integer.valueOf(v4_2.getId());
            }
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("---it---");
            v6_1.append(v3_1);
            v6_1.append("----itemTab?.id--");
            v6_1.append(v4_3);
            com.yunke.util.LogUtils.a.c(v6_1.toString());
            String v2_3 = ((com.yunke.repository.model.TabItem) this.c.getValue());
            if (v2_3 != null) {
                v5 = Integer.valueOf(v2_3.getId());
            }
            int v0_4 = ((Integer) v0_2.get(String.valueOf(v5)));
            if (v0_4 == 0) {
                return 0;
            } else {
                return v0_4.intValue();
            }
        }
    }

    public final boolean e()
    {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    public final String f()
    {
        return ((String) this.p.getValue());
    }

    public final String g()
    {
        return ((String) this.l.getValue());
    }

    public final String h()
    {
        return ((String) this.k.getValue());
    }

    public final String i()
    {
        return ((String) this.n.getValue());
    }

    public final androidx.lifecycle.MutableLiveData j()
    {
        return this.b;
    }

    public final androidx.compose.runtime.snapshots.SnapshotStateMap k()
    {
        return this.h;
    }

    public final String l()
    {
        return ((String) this.f.getValue());
    }

    public final String m()
    {
        return ((String) this.e.getValue());
    }

    public final int n()
    {
        return ((Number) this.g.getValue()).intValue();
    }

    public final java.util.List o()
    {
        return ((java.util.List) this.q.getValue());
    }

    public final androidx.lifecycle.MutableLiveData p()
    {
        return this.d;
    }

    public final androidx.lifecycle.MutableLiveData q()
    {
        return this.c;
    }

    public final String r()
    {
        return ((String) this.m.getValue());
    }

    public final void s(android.os.Bundle p5)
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
}
