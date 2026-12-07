package com.yunke.home.ui.liveStream.paster.chooseremote;
public final class ChooseRemotePasterLayerFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final java.util.List d;
    public final kotlin.c e;
    public final kotlin.c f;
    public final kotlin.c g;
    public String h;
    public String i;
    public boolean j;
    public final kotlin.c k;

    public ChooseRemotePasterLayerFragment()
    {
        this.d = new java.util.ArrayList();
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_1 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$special$$inlined$viewModels$default$1(this)));
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel), new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$special$$inlined$viewModels$default$3(v0_1), new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$special$$inlined$viewModels$default$4(0, v0_1), new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$special$$inlined$viewModels$default$5(this, v0_1));
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.QuickLiveViewModel), new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$special$$inlined$activityViewModels$default$3(this));
        kotlin.c v0_10 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$special$$inlined$viewModels$default$6(this)));
        this.g = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.paster.chooseremote.ChoosePasterViewModel), new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$special$$inlined$viewModels$default$8(v0_10), new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$special$$inlined$viewModels$default$9(0, v0_10), new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$special$$inlined$viewModels$default$10(this, v0_10));
        this.k = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$adapter$2(this));
        return;
    }

    public static synthetic void J(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.i0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.h0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.k0(p0, p1);
        return;
    }

    public static synthetic void M(com.yunke.home.databinding.FragmentChoosePasterLayerBinding p0, com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.n0(p0, p1, p2);
        return;
    }

    public static final synthetic void N(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0)
    {
        p0.Z();
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter O(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0)
    {
        return p0.a0();
    }

    public static final synthetic com.yunke.home.ui.liveStream.paster.chooseremote.ChoosePasterViewModel P(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0)
    {
        return p0.b0();
    }

    public static final synthetic java.util.List Q(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0)
    {
        return p0.d;
    }

    public static final synthetic boolean R(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0)
    {
        return p0.j;
    }

    public static final synthetic void S(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0, String p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void T(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0, String p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void U(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0)
    {
        p0.p0();
        return;
    }

    public static final synthetic void V(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0)
    {
        p0.s0();
        return;
    }

    public static final synthetic void W(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0)
    {
        p0.t0();
        return;
    }

    public static final synthetic void X(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0)
    {
        p0.u0();
        return;
    }

    public static final synthetic void Y(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0)
    {
        p0.v0();
        return;
    }

    private final void Z()
    {
        this.j = 0;
        this.i = 0;
        android.os.IBinder v1_4 = ((com.yunke.home.databinding.FragmentChoosePasterLayerBinding) this.getVb());
        android.view.inputmethod.InputMethodManager v2_6 = v1_4.titleBar;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "titleBar");
        x.c.r(v2_6);
        android.view.inputmethod.InputMethodManager v2_0 = v1_4.layoutBreadcrumb;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "layoutBreadcrumb");
        x.c.s(v2_0, (this.d.isEmpty() ^ 1));
        android.view.inputmethod.InputMethodManager v2_1 = v1_4.layoutSearch;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "layoutSearch");
        x.c.e(v2_1);
        v1_4.etSearch.setText("");
        android.view.inputmethod.InputMethodManager v2_4 = this.requireContext().getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((android.view.inputmethod.InputMethodManager) v2_4).hideSoftInputFromWindow(v1_4.etSearch.getWindowToken(), 0);
        this.C();
        return;
    }

    private final com.yunke.home.ui.liveStream.QuickLiveViewModel c0()
    {
        return ((com.yunke.home.ui.liveStream.QuickLiveViewModel) this.f.getValue());
    }

    private final void e0()
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.ChoosePasterViewModel v0 = this.b0();
        java.util.List v1_1 = this.c0().d0();
        if (v1_1 == null) {
            v1_1 = kotlin.collections.o.j();
        }
        v0.e(v1_1, this.b0().b());
        return;
    }

    private final void f0(String p1)
    {
        this.d0().m(p1);
        return;
    }

    private final void g0()
    {
        androidx.appcompat.widget.AppCompatTextView v0_1 = ((com.yunke.home.databinding.FragmentChoosePasterLayerBinding) this.getVb());
        v0_1.btnSelectAll.setOnClickListener(new com.yunke.home.ui.liveStream.paster.chooseremote.e(this));
        v0_1.btnAddPlayList.setOnClickListener(new com.yunke.home.ui.liveStream.paster.chooseremote.f(this));
        return;
    }

    public static final void h0(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        int v4_6 = p3.b0().d();
        int v0_1 = p3.c0();
        int v1_0 = new java.util.ArrayList(kotlin.collections.p.t(v4_6, 10));
        int v4_1 = v4_6.iterator();
        while (v4_1.hasNext()) {
            v1_0.add(((com.yunke.home.model.vo.ChoosePasterLibraryVO) v4_1.next()).getData());
        }
        v0_1.B0(v1_0, p3.b0().b());
        com.android.lib.base.fragment.tools.b.c(p3, 0, 1, 0);
        return;
    }

    public static final void i0(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.r0();
        return;
    }

    private final void j0()
    {
        ((com.yunke.home.databinding.FragmentChoosePasterLayerBinding) this.getVb()).tvReturn.setOnClickListener(new com.yunke.home.ui.liveStream.paster.chooseremote.g(this));
        return;
    }

    public static final void k0(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (!p0.d.isEmpty()) {
            int v1_3;
            kotlin.collections.t.G(p0.d);
            int v1_2 = ((com.yunke.home.model.vo.TreeGroupVO) kotlin.collections.CollectionsKt___CollectionsKt.n0(p0.d));
            if (v1_2 == 0) {
                v1_3 = 0;
            } else {
                v1_3 = v1_2.getId();
            }
            p0.h = v1_3;
            p0.s0().C();
        }
        return;
    }

    private final void l0()
    {
        com.hjq.bar.TitleBar v0_1 = ((com.yunke.home.databinding.FragmentChoosePasterLayerBinding) this.getVb());
        v0_1.titleBar.H("选择云端贴片");
        v0_1.titleBar.t(new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$c(this));
        return;
    }

    private final void m0()
    {
        com.yunke.home.databinding.FragmentChoosePasterLayerBinding v0_1 = ((com.yunke.home.databinding.FragmentChoosePasterLayerBinding) this.getVb());
        v0_1.btnSearch.setOnClickListener(new com.yunke.home.ui.liveStream.paster.chooseremote.h(v0_1, this));
        return;
    }

    public static final void n0(com.yunke.home.databinding.FragmentChoosePasterLayerBinding p0, com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$this_with");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.android.lib.base.utils.l v0_2 = kotlin.text.StringsKt__StringsKt.T0(String.valueOf(p0.etSearch.getText())).toString();
        if (p1.d.isEmpty()) {
            if (v0_2.length() <= 0) {
                android.content.Context v1_1 = p1.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v1_1, "请输入搜索关键词");
                return;
            } else {
                p1.f0(v0_2);
                return;
            }
        } else {
            return;
        }
    }

    private final void o0()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.home.databinding.FragmentChoosePasterLayerBinding) this.getVb()).baseListLayout;
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        int v2_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
        v0_2.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 5)));
        this.l0();
        this.m0();
        this.j0();
        this.g0();
        return;
    }

    private final void p0()
    {
        com.yunke.api.live.model.PasterPlayMode v1_0 = "音频";
        switch (com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$a.a[this.c0().a0().ordinal()]) {
            case 1:
                v1_0 = "前景视频";
                break;
            case 2:
            case 3:
                v1_0 = "视频";
                break;
            case 4:
            case 5:
            case 6:
                break;
            case 4:
            case 5:
            case 6:
                break;
            case 4:
            case 5:
            case 6:
                break;
            default:
                com.lxj.xpopup.core.BasePopupView v5_8 = new kotlin.NoWhenBranchMatchedException;
                v5_8();
                throw v5_8;
        }
        int v0_2 = this.b0().d();
        android.content.Context v3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "requireContext(...)");
        com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment v2_1 = new com.yunke.home.ui.liveStream.paster.chooseremote.sequence.ChoosePasterLayerSequenceSettingDialogFragment(v3, v1_0);
        v2_1.a0(v0_2, this.b0().b());
        v2_1.b0(new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$d(this));
        com.lxj.xpopup.core.BasePopupView v5_2 = Boolean.FALSE;
        new y1.a$a(this.requireContext()).i(v5_2).p(v5_2).h(0).o(0).k(0).d(v2_1).J();
        return;
    }

    private final void q0()
    {
        this.d0().h().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$b(new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$subscribe$1(this)));
        this.d0().l().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$b(new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$subscribe$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.b0().c();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$b v4_1 = new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$b;
        v4_1(new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$subscribe$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    private final void r0()
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter v0_5 = this.a0().g();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter v0_8 = v0_5.iterator();
        while (v0_8.hasNext()) {
            com.yunke.home.model.vo.ChoosePasterLibraryVO v2_8 = v0_8.next();
            int v3_2 = ((com.yunke.home.model.vo.TreeGroupVO) v2_8);
            if ((!v3_2.isGroup()) && (v3_2.getPayload() != null)) {
                v1_1.add(v2_8);
            }
        }
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter v0_2 = new java.util.ArrayList();
        com.yunke.home.model.vo.ChoosePasterLibraryVO v2_0 = v1_1.size();
        int v3_0 = 0;
        com.yunke.home.model.vo.ChoosePasterLibraryVO v4_0 = 0;
        while (v4_0 < v2_0) {
            com.yunke.home.ui.liveStream.paster.chooseremote.ChoosePasterViewModel v5_3 = v1_1.get(v4_0);
            v4_0++;
            if (((com.yunke.home.model.vo.TreeGroupVO) v5_3).isSelected()) {
                v0_2.add(v5_3);
            }
        }
        if ((v1_1.isEmpty()) || (v0_2.size() != v1_1.size())) {
            com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter v0_4 = v1_1.size();
            while (v3_0 < v0_4) {
                com.yunke.home.model.vo.ChoosePasterLibraryVO v2_3 = v1_1.get(v3_0);
                v3_0++;
                com.yunke.home.model.vo.ChoosePasterLibraryVO v2_4 = ((com.yunke.home.model.vo.TreeGroupVO) v2_3);
                if ((!v2_4.isSelected()) && (v2_4.getPayload() != null)) {
                    v2_4.setSelected(1);
                    this.b0().a(((com.yunke.home.model.vo.ChoosePasterLibraryVO) v2_4.getPayload()));
                }
            }
        } else {
            com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter v0_6 = v1_1.size();
            com.yunke.home.model.vo.ChoosePasterLibraryVO v2_7 = 0;
            while (v2_7 < v0_6) {
                com.yunke.home.model.vo.ChoosePasterLibraryVO v4_5 = v1_1.get(v2_7);
                v2_7++;
                com.yunke.home.model.vo.ChoosePasterLibraryVO v4_6 = ((com.yunke.home.model.vo.TreeGroupVO) v4_5);
                if ((v4_6.isSelected()) && (v4_6.getPayload() != null)) {
                    v4_6.setSelected(0);
                    this.b0().g(((com.yunke.home.model.vo.ChoosePasterLibraryVO) v4_6.getPayload()));
                }
            }
        }
        this.a0().notifyDataSetChanged();
        this.u0();
        this.t0();
        return;
    }

    private final void s0()
    {
        int v0_2 = ((com.yunke.home.databinding.FragmentChoosePasterLayerBinding) this.getVb());
        int v1_3 = v0_2.layoutBreadcrumb;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "layoutBreadcrumb");
        x.c.r(v1_3);
        if (this.d.isEmpty()) {
            v0_2.tvBreadcrumbInfo.setText("");
            v0_2.btnSearch.setEnabled(1);
            v0_2.btnSearch.setAlpha(1065353216);
            return;
        } else {
            v0_2.tvBreadcrumbInfo.setText(kotlin.collections.CollectionsKt___CollectionsKt.k0(this.d, " > ", 0, 0, 0, 0, com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$updateBreadcrumb$1$1.INSTANCE, 30, 0));
            v0_2.btnSearch.setEnabled(0);
            v0_2.btnSearch.setAlpha(1056964608);
            return;
        }
    }

    private final void t0()
    {
        androidx.appcompat.widget.AppCompatTextView v0_6 = this.a0().g();
        String v1_3 = new java.util.ArrayList();
        androidx.appcompat.widget.AppCompatTextView v0_8 = v0_6.iterator();
        while (v0_8.hasNext()) {
            boolean v2_2 = v0_8.next();
            int v3_2 = ((com.yunke.home.model.vo.TreeGroupVO) v2_2);
            if ((!v3_2.isGroup()) && (v3_2.getPayload() != null)) {
                v1_3.add(v2_2);
            }
        }
        androidx.appcompat.widget.AppCompatTextView v0_2 = new java.util.ArrayList();
        boolean v2_0 = v1_3.size();
        int v3_0 = 0;
        int v4_0 = 0;
        while (v4_0 < v2_0) {
            Object v5 = v1_3.get(v4_0);
            v4_0++;
            if (((com.yunke.home.model.vo.TreeGroupVO) v5).isSelected()) {
                v0_2.add(v5);
            }
        }
        if ((!v1_3.isEmpty()) && (v0_2.size() == v1_3.size())) {
            v3_0 = 1;
        }
        String v1_1;
        androidx.appcompat.widget.AppCompatTextView v0_4 = this.getVb();
        if (v3_0 == 0) {
            v1_1 = "全选";
        } else {
            v1_1 = "取消全选";
        }
        ((com.yunke.home.databinding.FragmentChoosePasterLayerBinding) v0_4).btnSelectAll.setText(v1_1);
        ((com.yunke.home.databinding.FragmentChoosePasterLayerBinding) this.getVb()).btnSelectAll.setSelected(v3_0);
        return;
    }

    private final void u0()
    {
        String v4_0;
        String v0_3 = this.b0().d().size();
        android.widget.TextView v5_3 = ((com.yunke.home.databinding.FragmentChoosePasterLayerBinding) this.getVb());
        android.widget.TextView v1_2 = v5_3.tvSelectedInfo;
        int v2_1 = new StringBuilder();
        v2_1.append("已选");
        v2_1.append(v0_3);
        v2_1.append("个贴片场景");
        v1_2.setText(v2_1.toString());
        android.widget.TextView v1_0 = v5_3.tvSelectedInfo;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "tvSelectedInfo");
        int v2_4 = 0;
        if (v0_3 <= null) {
            v4_0 = 0;
        } else {
            v4_0 = 1;
        }
        x.c.s(v1_0, v4_0);
        android.widget.TextView v1_1 = v5_3.tvCount;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "tvCount");
        if (v0_3 > null) {
            v2_4 = 1;
        }
        x.c.s(v1_1, v2_4);
        v5_3.tvCount.setText(String.valueOf(v0_3));
        return;
    }

    private final void v0()
    {
        java.util.Set v0_3 = this.b0().d();
        java.util.Iterator v1_4 = new java.util.ArrayList(kotlin.collections.p.t(v0_3, 10));
        java.util.Set v0_1 = v0_3.iterator();
        while (v0_1.hasNext()) {
            v1_4.add(((com.yunke.home.model.vo.ChoosePasterLibraryVO) v0_1.next()).getData().getId());
        }
        java.util.Set v0_2 = kotlin.collections.CollectionsKt___CollectionsKt.J0(v1_4);
        java.util.Iterator v1_2 = this.a0().g().iterator();
        int v2_1 = 0;
        while (v1_2.hasNext()) {
            com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter v3_1 = v1_2.next();
            int v4 = (v2_1 + 1);
            if (v2_1 < 0) {
                kotlin.collections.o.s();
            }
            com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter v3_2 = ((com.yunke.home.model.vo.TreeGroupVO) v3_1);
            if ((!v3_2.isGroup()) && (v3_2.getPayload() != null)) {
                boolean v5_6 = v0_2.contains(((com.yunke.home.model.vo.ChoosePasterLibraryVO) v3_2.getPayload()).getData().getId());
                if (v3_2.isSelected() != v5_6) {
                    v3_2.setSelected(v5_6);
                    this.a0().notifyItemChanged(v2_1);
                }
            }
            v2_1 = v4;
        }
        return;
    }

    public void C()
    {
        super.C();
        if (this.j) {
            com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel v0_2 = this.i;
            if ((v0_2 != null) && (v0_2.length() != 0)) {
                com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel v0_4 = this.d0();
                String v1_1 = this.i;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                v0_4.m(v1_1);
                return;
            }
        }
        this.d0().g(this.h);
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter v1 = this.a0();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentChoosePasterLayerBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter a0()
    {
        return ((com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter) this.k.getValue());
    }

    public final com.yunke.home.ui.liveStream.paster.chooseremote.ChoosePasterViewModel b0()
    {
        return ((com.yunke.home.ui.liveStream.paster.chooseremote.ChoosePasterViewModel) this.g.getValue());
    }

    public final com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel d0()
    {
        return ((com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterViewModel) this.e.getValue());
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.v0();
        this.u0();
        this.t0();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.e0();
        this.o0();
        this.q0();
        this.c();
        androidx.activity.OnBackPressedDispatcher v2_1 = this.requireActivity().getOnBackPressedDispatcher();
        androidx.lifecycle.LifecycleOwner v3_1 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getViewLifecycleOwner(...)");
        v2_1.addCallback(v3_1, new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$onViewCreated$1(this));
        return;
    }
}
