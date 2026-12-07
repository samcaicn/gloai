package com.yunke.home.ui.liveStream.video.cloud;
public final class CloudVideoChooseFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public static final com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$Companion Companion;
    public final java.util.List d;
    public final kotlin.c e;
    public final kotlin.c f;
    public final kotlin.c g;
    public final kotlin.c h;
    public boolean i;
    public String j;
    public String k;
    public boolean l;
    public com.yunke.home.ui.liveStream.video.sequence.remote.CloudVideoSettingDialog m;
    public final kotlin.c n;

    static CloudVideoChooseFragment()
    {
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.Companion = new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$Companion(0);
        return;
    }

    public CloudVideoChooseFragment()
    {
        this.d = new java.util.ArrayList();
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_1 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$viewModels$default$1(this)));
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$viewModels$default$3(v0_1), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$viewModels$default$4(0, v0_1), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$viewModels$default$5(this, v0_1));
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$activityViewModels$default$3(this));
        this.g = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.QuickLiveViewModel), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$activityViewModels$default$4(this), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$activityViewModels$default$5(0, this), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$activityViewModels$default$6(this));
        kotlin.c v0_14 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$viewModels$default$6(this)));
        this.h = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.video.cloud.CloudChooseViewModel), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$viewModels$default$8(v0_14), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$viewModels$default$9(0, v0_14), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$special$$inlined$viewModels$default$10(this, v0_14));
        this.i = 1;
        this.n = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$adapter$2(this));
        return;
    }

    private final void A0()
    {
        int v5_2;
        Boolean v1_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        java.util.List v2_2 = this.i0().e();
        java.util.HashMap v3_1 = this.i0().c();
        int v4_1 = this.i0().d();
        if (this.k0().a0() != com.yunke.api.live.model.LiveType.LIVE_MIX) {
            v5_2 = 0;
        } else {
            v5_2 = 1;
        }
        this.m = new com.yunke.home.ui.liveStream.video.sequence.remote.CloudVideoSettingDialog(v1_0, v2_2, v3_1, v4_1, v5_2, new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$d(this));
        Boolean v1_2 = Boolean.FALSE;
        new y1.a$a(this.requireContext()).i(v1_2).p(v1_2).h(0).o(0).k(0).d(this.m).J();
        return;
    }

    private final void B0()
    {
        this.m0().p().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$a(new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$subscribe$1(this)));
        this.l0().e().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$a(new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$subscribe$2(this)));
        this.l0().f().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$a(new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$subscribe$3(this)));
        this.m0().k().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$a(new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$subscribe$4(this)));
        androidx.lifecycle.LiveData v0_9 = this.m0().i();
        androidx.lifecycle.LifecycleOwner v1_3 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$a v4_1 = new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$a;
        v4_1(new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$subscribe$5(this));
        v0_9.observe(v1_3, v4_1);
        return;
    }

    private final void C0()
    {
        int v0_4 = this.h0().g();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        int v0_6 = v0_4.iterator();
        while (v0_6.hasNext()) {
            int v2_4 = v0_6.next();
            int v3_2 = ((com.yunke.home.model.vo.TreeGroupVO) v2_4);
            if ((!v3_2.isGroup()) && (v3_2.getPayload() != null)) {
                v1_1.add(v2_4);
            }
        }
        if (!v1_1.isEmpty()) {
            int v0_5;
            int v2_0 = 0;
            if (!v1_1.isEmpty()) {
                int v0_3 = v1_1.size();
                int v4_0 = 0;
                while (v4_0 < v0_3) {
                    int v5_0 = v1_1.get(v4_0);
                    v4_0++;
                    if (!((com.yunke.home.model.vo.TreeGroupVO) v5_0).isSelected()) {
                        v0_5 = 0;
                    }
                }
                v0_5 = 1;
            }
            int v4_1 = v1_1.size();
            int v5_3 = 0;
            while (v5_3 < v4_1) {
                com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter v6_0 = v1_1.get(v5_3);
                v5_3++;
                int v7 = (v2_0 + 1);
                if (v2_0 < 0) {
                    kotlin.collections.o.s();
                }
                com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter v6_1 = ((com.yunke.home.model.vo.TreeGroupVO) v6_0);
                int v2_3 = this.h0().g().indexOf(v6_1);
                if (v2_3 >= 0) {
                    v6_1.setSelected((v0_5 ^ 1));
                    if (!v6_1.isSelected()) {
                        com.yunke.home.ui.liveStream.video.cloud.CloudChooseViewModel v8_2 = this.i0();
                        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter v6_2 = v6_1.getPayload();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_2);
                        v8_2.g(((com.yunke.home.model.response.VideoLibrary) v6_2));
                    } else {
                        com.yunke.home.ui.liveStream.video.cloud.CloudChooseViewModel v8_3 = this.i0();
                        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter v6_4 = v6_1.getPayload();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_4);
                        v8_3.a(kotlin.collections.n.e(v6_4));
                    }
                    this.h0().notifyItemChanged(v2_3);
                }
                v2_0 = v7;
            }
            this.E0();
            this.F0();
            return;
        } else {
            return;
        }
    }

    private final void D0()
    {
        if (!this.d.isEmpty()) {
            String v0_7 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).layoutBreadcrumb;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "layoutBreadcrumb");
            x.c.r(v0_7);
            String v0_2 = new StringBuilder();
            v0_2.append("根目录");
            if (this.d.size() > 3) {
                v0_2.append("/...");
                String v1_6 = kotlin.collections.CollectionsKt___CollectionsKt.A0(this.d, 3).iterator();
                while (v1_6.hasNext()) {
                    String v3_3 = ((com.yunke.home.model.vo.TreeGroupVO) v1_6.next());
                    if (v3_3 != null) {
                        v0_2.append("/");
                        v0_2.append(v3_3.getName());
                    }
                }
            } else {
                String v1_9 = this.d.iterator();
                while (v1_9.hasNext()) {
                    String v3_7 = ((com.yunke.home.model.vo.TreeGroupVO) v1_9.next());
                    if (v3_7 != null) {
                        v0_2.append("/");
                        v0_2.append(v3_7.getName());
                    }
                }
            }
            String v0_4 = v0_2.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "toString(...)");
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvBreadcrumbInfo.setText(v0_4);
            return;
        } else {
            androidx.appcompat.widget.AppCompatTextView v4_6 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).layoutBreadcrumb;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "layoutBreadcrumb");
            x.c.e(v4_6);
            return;
        }
    }

    private final void E0()
    {
        androidx.appcompat.widget.AppCompatTextView v2_2;
        String v0_3 = this.i0().e().size();
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvCount.setText(String.valueOf(v0_3));
        String v1_2 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvCount;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "tvCount");
        if (v0_3 <= null) {
            v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        x.c.s(v1_2, v2_2);
        if (v0_3 != null) {
            androidx.appcompat.widget.AppCompatTextView v2_5 = this.i0().e().iterator();
            StringBuilder v3_0 = 0;
            while (v2_5.hasNext()) {
                v3_0 += ((com.yunke.home.model.response.VideoLibrary) v2_5.next()).getDuration();
            }
            androidx.appcompat.widget.AppCompatTextView v2_8 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvPlayListDuration;
            String v7_1 = this.e0(((int) (v3_0 / ((long) 1000))));
            StringBuilder v3_4 = new StringBuilder();
            v3_4.append("共计");
            v3_4.append(v0_3);
            v3_4.append("个视频\n可播放");
            v3_4.append(v7_1);
            v2_8.setText(v3_4.toString());
            return;
        } else {
            String v7_5 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvPlayListDuration;
            androidx.appcompat.widget.AppCompatTextView v2_10 = new StringBuilder();
            v2_10.append("共计");
            v2_10.append(v0_3);
            v2_10.append("个视频");
            v7_5.setText(v2_10.toString());
            return;
        }
    }

    private final void F0()
    {
        androidx.appcompat.widget.AppCompatTextView v0_7 = this.h0().g();
        String v1_2 = new java.util.ArrayList();
        androidx.appcompat.widget.AppCompatTextView v0_11 = v0_7.iterator();
        while (v0_11.hasNext()) {
            int v2_2 = v0_11.next();
            int v3_2 = ((com.yunke.home.model.vo.TreeGroupVO) v2_2);
            if ((!v3_2.isGroup()) && (v3_2.getPayload() != null)) {
                v1_2.add(v2_2);
            }
        }
        if (!v1_2.isEmpty()) {
            androidx.appcompat.widget.AppCompatTextView v0_4 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSelectAll;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "btnSelectAll");
            x.c.r(v0_4);
            int v2_1 = 1;
            if (!v1_2.isEmpty()) {
                androidx.appcompat.widget.AppCompatTextView v0_6 = v1_2.size();
                int v4_0 = 0;
                while (v4_0 < v0_6) {
                    boolean v5_0 = v1_2.get(v4_0);
                    v4_0++;
                    if (!((com.yunke.home.model.vo.TreeGroupVO) v5_0).isSelected()) {
                        v2_1 = 0;
                        break;
                    }
                }
            }
            String v1_1;
            androidx.appcompat.widget.AppCompatTextView v0_8 = this.getVb();
            if (v2_1 == 0) {
                v1_1 = "全选";
            } else {
                v1_1 = "取消全选";
            }
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) v0_8).btnSelectAll.setText(v1_1);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSelectAll.setSelected(v2_1);
            return;
        } else {
            androidx.appcompat.widget.AppCompatTextView v6_6 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSelectAll;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "btnSelectAll");
            x.c.e(v6_6);
            return;
        }
    }

    private final void G0()
    {
        java.util.Set v0_3 = this.i0().e();
        java.util.Iterator v1_4 = new java.util.ArrayList(kotlin.collections.p.t(v0_3, 10));
        java.util.Set v0_1 = v0_3.iterator();
        while (v0_1.hasNext()) {
            v1_4.add(((com.yunke.home.model.response.VideoLibrary) v0_1.next()).getId());
        }
        java.util.Set v0_2 = kotlin.collections.CollectionsKt___CollectionsKt.J0(v1_4);
        java.util.Iterator v1_2 = this.h0().g().iterator();
        int v2_1 = 0;
        while (v1_2.hasNext()) {
            com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter v3_1 = v1_2.next();
            int v4 = (v2_1 + 1);
            if (v2_1 < 0) {
                kotlin.collections.o.s();
            }
            com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter v3_2 = ((com.yunke.home.model.vo.TreeGroupVO) v3_1);
            if ((!v3_2.isGroup()) && (v3_2.getPayload() != null)) {
                boolean v5_5 = v0_2.contains(((com.yunke.home.model.response.VideoLibrary) v3_2.getPayload()).getId());
                if (v3_2.isSelected() != v5_5) {
                    v3_2.setSelected(v5_5);
                    this.h0().notifyItemChanged(v2_1);
                }
            }
            v2_1 = v4;
        }
        this.E0();
        this.F0();
        return;
    }

    public static synthetic void J(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.s0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.x0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.y0(p0, p1);
        return;
    }

    public static synthetic void M(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.r0(p0, p1);
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment.u0(p0, p1);
        return;
    }

    public static final synthetic void O(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0, com.yunke.home.model.vo.TreeGroupVO p1)
    {
        p0.f0(p1);
        return;
    }

    public static final synthetic void P(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0)
    {
        p0.g0();
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter Q(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0)
    {
        return p0.h0();
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.cloud.CloudChooseViewModel R(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0)
    {
        return p0.i0();
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.sequence.remote.CloudVideoSettingDialog S(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0)
    {
        return p0.m;
    }

    public static final synthetic java.util.List T(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel U(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0)
    {
        return p0.m0();
    }

    public static final synthetic boolean V(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0)
    {
        return p0.l;
    }

    public static final synthetic void W(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0, String p1)
    {
        p0.k = p1;
        return;
    }

    public static final synthetic void X(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0, String p1)
    {
        p0.j = p1;
        return;
    }

    public static final synthetic void Y(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0)
    {
        p0.A0();
        return;
    }

    public static final synthetic void Z(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0)
    {
        p0.D0();
        return;
    }

    public static final synthetic void a0(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0)
    {
        p0.E0();
        return;
    }

    public static final synthetic void b0(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0)
    {
        p0.F0();
        return;
    }

    public static final synthetic void c0(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0)
    {
        p0.G0();
        return;
    }

    private final void d0()
    {
        this.k0().G0(this.i0().d());
        this.k0().I0(this.i0().c());
        com.yunke.home.ui.liveStream.QuickLiveViewModel.E0(this.k0(), this.i0().e(), 1, this.i, 0, 0, 24, 0);
        com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
        return;
    }

    private final String e0(int p4)
    {
        String v3_0 = (p4 / 3600);
        String v4_1 = (p4 % 3600);
        Integer v0_1 = (v4_1 / 60);
        String v4_6 = (v4_1 % 60);
        if (v3_0 > null) {
            String v3_3 = String.format(java.util.Locale.ROOT, "%02d小时%02d分钟%02d秒", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v3_0), Integer.valueOf(v0_1), Integer.valueOf(v4_6)}), 3));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "format(...)");
            return v3_3;
        } else {
            String v3_5 = String.format(java.util.Locale.ROOT, "%02d分钟%02d秒", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v0_1), Integer.valueOf(v4_6)}), 2));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "format(...)");
            return v3_5;
        }
    }

    private final void g0()
    {
        this.l = 0;
        this.k = 0;
        this.D0();
        this.C();
        return;
    }

    private final void j0()
    {
        this.m0().q(this.j, 1, 0);
        return;
    }

    private final com.yunke.home.ui.liveStream.QuickLiveViewModel k0()
    {
        return ((com.yunke.home.ui.liveStream.QuickLiveViewModel) this.g.getValue());
    }

    private final void n0()
    {
        android.view.inputmethod.InputMethodManager v0_1 = this.requireActivity().getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((android.view.inputmethod.InputMethodManager) v0_1).hideSoftInputFromWindow(((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch.getWindowToken(), 0);
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch.clearFocus();
        return;
    }

    private final void p0()
    {
        String v0_1 = kotlin.text.StringsKt__StringsKt.T0(String.valueOf(((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch.getText())).toString();
        if (v0_1.length() > 0) {
            this.n0();
            this.l = 1;
            this.k = v0_1;
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).layoutBreadcrumb.setVisibility(8);
            this.m0().r(v0_1);
        }
        return;
    }

    private final void q0()
    {
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnAddPlayList.setText("保存");
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnAddPlayList.setOnClickListener(new com.yunke.home.ui.liveStream.video.cloud.m(this));
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSelectAll.setOnClickListener(new com.yunke.home.ui.liveStream.video.cloud.n(this));
        return;
    }

    public static final void r0(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d0();
        return;
    }

    public static final void s0(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.C0();
        return;
    }

    private final void t0()
    {
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvReturn.setOnClickListener(new com.yunke.home.ui.liveStream.video.cloud.l(this));
        return;
    }

    public static final void u0(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        timber.log.Timber$a v0_0 = 0;
        if (p3.d.isEmpty()) {
            p3.j = 0;
            return;
        } else {
            String v4_3;
            String v4_2 = ((com.yunke.home.model.vo.TreeGroupVO) kotlin.collections.CollectionsKt___CollectionsKt.n0(p3.d));
            if (v4_2 == null) {
                v4_3 = 0;
            } else {
                v4_3 = v4_2.getId();
            }
            Object[] v1_0 = p3.d;
            v1_0.remove((v1_0.size() - 1));
            Object[] v1_3 = ((com.yunke.home.model.vo.TreeGroupVO) kotlin.collections.CollectionsKt___CollectionsKt.n0(p3.d));
            if (v1_3 != null) {
                v0_0 = v1_3.getId();
            }
            p3.j = v0_0;
            if (v4_3 != null) {
                Object[] v1_5 = new StringBuilder();
                v1_5.append("Returning from group: ");
                v1_5.append(v4_3);
                Object[] v1_7 = new Object[0];
                timber.log.Timber.a.a(v1_5.toString(), v1_7);
            }
            p3.D0().c();
            return;
        }
    }

    private final void v0()
    {
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.H("选择云端视频");
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch.setHint("请输入分组名称");
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.C("设置顺序");
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$b(this));
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.f(com.yunke.home.R$drawable.icon_back);
        androidx.recyclerview.widget.RecyclerView v0_14 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).baseListLayout;
        v0_14.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v0_14.setItemAnimator(0);
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_14.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 15)));
        return;
    }

    private final void w0()
    {
        androidx.appcompat.widget.AppCompatTextView v0_8 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "etSearch");
        v0_8.addTextChangedListener(new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$c(this));
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).ivClear.setOnClickListener(new com.yunke.home.ui.liveStream.video.cloud.o(this));
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSearch.setOnClickListener(new com.yunke.home.ui.liveStream.video.cloud.p(this));
        return;
    }

    public static final void x0(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) p1.getVb()).etSearch.setText("");
        p1.g0();
        return;
    }

    public static final void y0(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p0();
        return;
    }

    private final void z0()
    {
        this.v0();
        this.w0();
        this.t0();
        this.q0();
        return;
    }

    public void C()
    {
        super.C();
        if (this.l) {
            com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel v0_1 = this.k;
            if ((v0_1 != null) && (v0_1.length() != 0)) {
                com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel v0_3 = this.m0();
                String v1_1 = this.k;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                v0_3.r(v1_1);
                return;
            }
        }
        this.j0();
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter v1 = this.h0();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final void f0(com.yunke.home.model.vo.TreeGroupVO p2)
    {
        this.l0().g(p2, com.yunke.api.live.model.LivePlatform.CUSTOM);
        return;
    }

    public final com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter h0()
    {
        return ((com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter) this.n.getValue());
    }

    public final com.yunke.home.ui.liveStream.video.cloud.CloudChooseViewModel i0()
    {
        return ((com.yunke.home.ui.liveStream.video.cloud.CloudChooseViewModel) this.h.getValue());
    }

    public final com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel l0()
    {
        return ((com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel) this.f.getValue());
    }

    public final com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel m0()
    {
        return ((com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel) this.e.getValue());
    }

    public final void o0()
    {
        this.i0().f(this.k0().L(1, this.i), this.k0().K(), this.k0().Y());
        this.E0();
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        androidx.transition.Transition v3_5;
        super.onCreate(p3);
        androidx.transition.Transition v3_4 = this.getArguments();
        if (v3_4 == null) {
            v3_5 = this.i;
        } else {
            v3_5 = v3_4.getBoolean("background_video", 1);
        }
        this.i = v3_5;
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        return;
    }

    public void onPause()
    {
        super.onPause();
        com.bumptech.glide.Glide.with(this).pauseRequests();
        return;
    }

    public void onResume()
    {
        super.onResume();
        com.bumptech.glide.Glide.with(this).pauseRequests();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.o0();
        this.z0();
        this.B0();
        this.c();
        androidx.activity.OnBackPressedDispatcher v2_1 = this.requireActivity().getOnBackPressedDispatcher();
        androidx.lifecycle.LifecycleOwner v3_1 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getViewLifecycleOwner(...)");
        v2_1.addCallback(v3_1, new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment$onViewCreated$1(this));
        return;
    }

    public void q()
    {
        super.q();
        this.A().getStateLayoutConfig().b(4, this.getString(com.android.lib.base.R$string.base_error_no_data), "去企业后台添加视频");
        return;
    }
}
