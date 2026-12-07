package com.yunke.home.ui.pasterbank.add.local;
public final class ShowLocalPasterBankFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public int d;
    public String e;
    public final kotlin.c f;
    public final kotlin.c g;

    public ShowLocalPasterBankFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_6 = kotlin.d.b(v1, new com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$special$$inlined$viewModels$default$1(this)));
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel), new com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$special$$inlined$viewModels$default$3(v0_6), new com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$special$$inlined$viewModels$default$4(0, v0_6), new com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$special$$inlined$viewModels$default$5(this, v0_6));
        this.g = kotlin.d.b(v1, new com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$adapter$2(this));
        return;
    }

    public static synthetic void J(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.a0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.Z(p0, p1);
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p0, int p1)
    {
        p0.U(p1);
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p0, int p1)
    {
        p0.V(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankAdapter N(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p0)
    {
        return p0.W();
    }

    public static final synthetic int O(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p0)
    {
        return p0.d;
    }

    public static final synthetic String P(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel Q(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p0)
    {
        return p0.X();
    }

    public static final synthetic void R(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void S(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p0, String p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void T(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p0, int p1)
    {
        p0.b0(p1);
        return;
    }

    private final void U(int p8)
    {
        com.yunke.home.model.db.table.PasterMaterialGroupEntity v0_2 = ((com.yunke.home.model.db.table.PasterMaterialGroupEntity) this.W().getItem(p8));
        if (v0_2 != null) {
            com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$a v2_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            com.yunke.home.ui.dialog.ChangeNameDialog v1_0 = new com.yunke.home.ui.dialog.ChangeNameDialog(v2_2, v0_2.getGroupName(), 0, 4, 0);
            v1_0.T(new com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$a(v0_2, this, p8));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    private final void V(int p6)
    {
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$b v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        String v2_2 = this.getString(com.yunke.home.R$string.del_lib_name_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
        String v4_1 = this.getString(com.yunke.home.R$string.del_lib_paster_name_msg);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getString(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_2, v2_2, v4_1);
        v0_1.S(new com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$b(this, p6));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void Y()
    {
        android.widget.TextView v0_7 = ((com.yunke.home.databinding.FragmentShowVoiceLibraryBinding) this.getVb()).baseListLayout;
        v0_7.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        int v2_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
        v0_7.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 5)));
        ((com.yunke.home.databinding.FragmentShowVoiceLibraryBinding) this.getVb()).tvSearchBtn.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.w(this));
        android.widget.TextView v0_8 = ((com.yunke.home.databinding.FragmentShowVoiceLibraryBinding) this.getVb()).etSearch;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "etSearch");
        v0_8.addTextChangedListener(new com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$d(this));
        ((com.yunke.home.databinding.FragmentShowVoiceLibraryBinding) this.getVb()).tvAdd.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.x(this));
        return;
    }

    public static final void Z(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p8, android.view.View p9)
    {
        com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel v9_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel v9_9 = ((com.yunke.home.databinding.FragmentShowVoiceLibraryBinding) p8.getVb()).etSearch.getText();
        if (v9_9 == null) {
            v9_2 = 0;
        } else {
            com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel v9_1 = v9_9.toString();
            if (v9_1 == null) {
            } else {
                v9_2 = kotlin.text.StringsKt__StringsKt.T0(v9_1).toString();
            }
        }
        p8.e = v9_2;
        p8.d = 0;
        if ((v9_2 != null) && (v9_2.length() != 0)) {
            com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel v2_0 = p8.X();
            String v3 = p8.e;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3);
            com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel.s(v2_0, v3, p8.d, 0, 4, 0);
            return;
        } else {
            com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel.l(p8.X(), p8.d, 0, 2, 0);
            return;
        }
    }

    public static final void a0(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p8, android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        android.os.Bundle v8_4 = p8.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "requireActivity(...)");
        androidx.fragment.app.FragmentTransaction v9_3 = v8_4.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "beginTransaction(...)");
        android.os.Bundle v8_1 = v8_4.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v1_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v8_1, v9_3);
        com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment v3_1 = new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment();
        android.os.Bundle v8_3 = new android.os.Bundle();
        v8_3.putString("type", "new");
        v8_3.putString("groupName", "新建分组");
        v3_1.setArguments(v8_3);
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(v1_1, 0, v3_1, 0, 0, 13, 0);
        v9_3.commit();
        return;
    }

    private final void b0(int p4)
    {
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$e v1_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v0_1 = new com.yunke.home.ui.dialog.ShowChangeDialogFragment(v1_0);
        v0_1.U(new com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$e(this, p4));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void c0()
    {
        androidx.lifecycle.LiveData v0_1 = this.X().j();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$c v3_1 = new com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$c;
        v3_1(new com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public void B()
    {
        com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel.l(this.X(), this.d, 0, 2, 0);
        return;
    }

    public void C()
    {
        super.C();
        this.d = 0;
        com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel.l(this.X(), this.d, 0, 2, 0);
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankAdapter v1 = this.W();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentShowVoiceLibraryBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 1, 0, 8, 0);
    }

    public final com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankAdapter W()
    {
        return ((com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankAdapter) this.g.getValue());
    }

    public final com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel X()
    {
        return ((com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel) this.f.getValue());
    }

    public void onResume()
    {
        super.onResume();
        this.c();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.Y();
        this.c0();
        return;
    }
}
