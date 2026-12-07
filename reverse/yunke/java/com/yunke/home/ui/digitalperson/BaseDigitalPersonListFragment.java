package com.yunke.home.ui.digitalperson;
public abstract class BaseDigitalPersonListFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public static final com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$Companion Companion;
    public boolean d;
    public boolean e;
    public j4.l f;
    public final kotlin.c g;
    public final androidx.activity.result.ActivityResultLauncher h;
    public com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$a i;
    public boolean j;
    public final kotlin.c k;

    static BaseDigitalPersonListFragment()
    {
        com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment.Companion = new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$Companion(0);
        return;
    }

    public BaseDigitalPersonListFragment()
    {
        this.g = kotlin.d.a(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$homeRepository$2.INSTANCE);
        kotlin.c v0_1 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.digitalperson.a(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "registerForActivityResult(...)");
        this.h = v0_1;
        this.k = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$adapter$2(this));
        return;
    }

    public static synthetic void J(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment.d0(p0, p1);
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p0, java.util.List p1)
    {
        p0.Q(p1);
        return;
    }

    public static final synthetic boolean L(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher M(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p0)
    {
        return p0.h;
    }

    public static final synthetic void N(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p0, boolean p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void O(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p0, boolean p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void P(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p0, j4.l p1)
    {
        p0.f = p1;
        return;
    }

    public static final void d0(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p3, androidx.activity.result.ActivityResult p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        j4.l v0_1 = p3.f;
        String v1 = 0;
        p3.f = 0;
        if (p4.getResultCode() == -1) {
            int v3_1 = p4.getData();
            if (v3_1 != 0) {
                v1 = v3_1.getStringExtra("scan_result");
            }
            if ((v1 != null) && ((v1.length() != 0) && (v0_1 != null))) {
                v0_1.invoke(v1);
            }
        }
        return;
    }

    public void B()
    {
        super.B();
        if (!this.d) {
            this.d = 1;
            this.U().H(this.V());
            return;
        } else {
            return;
        }
    }

    public void C()
    {
        super.C();
        this.d = 0;
        this.U().C(this.V());
        return;
    }

    public void D(int p2)
    {
        if (!this.e) {
            super.D(p2);
            return;
        } else {
            this.h0();
            return;
        }
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) p8.findViewById(com.android.lib.base.ui.a.c));
        v2_1.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v2_1.setItemAnimator(0);
        int v9_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "requireContext(...)");
        v2_1.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v9_1, 12)));
        com.yunke.home.ui.digitalperson.DigitalPersonAdapter v1 = this.R();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2_1, 1, 0, 8, 0);
    }

    public final void Q(java.util.List p8)
    {
        if (!p8.isEmpty()) {
            com.yunke.home.model.response.HBScriptInfo v0_6 = new java.util.HashMap(p8.size());
            int v8_5 = p8.iterator();
            while (v8_5.hasNext()) {
                java.util.ArrayList v1_5 = ((com.yunke.home.model.response.HBScriptInfo) v8_5.next());
                v0_6.put(Integer.valueOf(v1_5.getId()), v1_5);
            }
            int v8_2 = this.R().g();
            java.util.ArrayList v1_2 = new java.util.ArrayList();
            int v8_3 = v8_2.iterator();
            int v2_0 = 0;
            int v3_0 = 0;
            while (v8_3.hasNext()) {
                com.yunke.home.ui.digitalperson.DigitalPersonAdapter v4_2 = v8_3.next();
                int v5 = (v3_0 + 1);
                if (v3_0 < 0) {
                    kotlin.collections.o.s();
                }
                int v3_4;
                com.yunke.home.ui.digitalperson.DigitalPersonAdapter v4_3 = ((com.yunke.home.model.response.HBScriptInfo) v4_2);
                com.yunke.home.model.response.HBScriptInfo v6_3 = ((com.yunke.home.model.response.HBScriptInfo) v0_6.get(Integer.valueOf(v4_3.getId())));
                if (v6_3 == null) {
                    v3_4 = 0;
                } else {
                    v6_3.setSelected(v4_3.isSelected());
                    v3_4 = kotlin.f.a(Integer.valueOf(v3_0), v6_3);
                }
                if (v3_4 != 0) {
                    v1_2.add(v3_4);
                }
                v3_0 = v5;
            }
            int v8_4 = v1_2.size();
            while (v2_0 < v8_4) {
                com.yunke.home.model.response.HBScriptInfo v0_1 = v1_2.get(v2_0);
                v2_0++;
                com.yunke.home.model.response.HBScriptInfo v0_3 = ((kotlin.Pair) v0_1);
                int v3_3 = ((Number) v0_3.component1()).intValue();
                com.yunke.home.model.response.HBScriptInfo v0_5 = ((com.yunke.home.model.response.HBScriptInfo) v0_3.component2());
                com.yunke.home.ui.digitalperson.DigitalPersonAdapter v4_1 = this.R();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
                v4_1.k(v3_3, v0_5);
                this.c0(v0_5);
            }
        }
        return;
    }

    public final com.yunke.home.ui.digitalperson.DigitalPersonAdapter R()
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonAdapter) this.k.getValue());
    }

    public final com.yunke.home.data.HomeRepository S()
    {
        return ((com.yunke.home.data.HomeRepository) this.g.getValue());
    }

    public abstract com.yunke.home.ui.digitalperson.DigitalPersonItemMode T();

    public abstract com.yunke.home.ui.digitalperson.DigitalPersonViewModel U();

    public Integer V()
    {
        return 0;
    }

    public void W(java.util.List p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "scripts");
        return;
    }

    public void X(java.util.List p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "scripts");
        return;
    }

    public void Y(int p1)
    {
        return;
    }

    public void Z(com.yunke.home.model.response.HBScriptInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "scriptInfo");
        this.U().A(p2.getExternal_room_info().getRoom_id());
        return;
    }

    public void a0(Integer p1)
    {
        return;
    }

    public void b0(com.yunke.home.model.response.HBScriptInfo p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "scriptInfo");
        return;
    }

    public void c0(com.yunke.home.model.response.HBScriptInfo p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "fresh");
        return;
    }

    public final void e0()
    {
        com.yunke.home.ui.digitalperson.DigitalPersonViewModel.S(this.U(), 0, 1, 0);
        return;
    }

    public final void f0()
    {
        this.k0();
        if (this.i == null) {
            this.i = new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$a(this);
        }
        androidx.core.content.ContextCompat.registerReceiver(this.requireContext(), this.i, new android.content.IntentFilter("com.yunke.director.hbx.event"), 4);
        return;
    }

    public void g0()
    {
        return;
    }

    public final void h0()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1(this, 0), 3, 0);
        return;
    }

    public final void i0()
    {
        this.U().B().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$b(new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$subscribe$1(this)));
        this.U().E().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$b(new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$subscribe$2(this)));
        this.U().w().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$b(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$subscribe$3.INSTANCE));
        this.U().y().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$b(new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$subscribe$4(this)));
        this.U().D().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$b(new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$subscribe$5(this)));
        this.U().z().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$b(new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$subscribe$6(this)));
        this.U().v().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$b(new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$subscribe$7(this)));
        this.j0();
        return;
    }

    public void j0()
    {
        return;
    }

    public final void k0()
    {
        Throwable v0_0 = this.i;
        if (v0_0 != null) {
            try {
                this.requireContext().unregisterReceiver(v0_0);
            } catch (Throwable v0_1) {
                timber.log.Timber.a.s(v0_1);
            }
        }
        this.i = 0;
        return;
    }

    public void onDestroyView()
    {
        super.onDestroyView();
        this.k0();
        this.U().T(0);
        this.U().p();
        this.d = 0;
        return;
    }

    public void onPause()
    {
        super.onPause();
        this.U().T(0);
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.U().T(1);
        if (this.j) {
            this.c();
            return;
        } else {
            this.j = 1;
            return;
        }
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.j = 0;
        this.g0();
        this.i0();
        this.c();
        this.f0();
        return;
    }
}
