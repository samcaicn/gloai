package com.yunke.home.ui.videobank.add.cloud;
public final class CloudVideoByGroupFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public static final com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$Companion Companion;
    public final java.util.List d;
    public final kotlin.c e;
    public final kotlin.c f;
    public com.lxj.xpopup.core.BasePopupView g;
    public String h;
    public String i;
    public boolean j;
    public boolean k;
    public final java.util.Set l;
    public final kotlin.c m;

    static CloudVideoByGroupFragment()
    {
        com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.Companion = new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$Companion(0);
        return;
    }

    public CloudVideoByGroupFragment()
    {
        this.d = new java.util.ArrayList();
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_1 = kotlin.d.b(v1, new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$special$$inlined$viewModels$default$1(this)));
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel), new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$special$$inlined$viewModels$default$3(v0_1), new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$special$$inlined$viewModels$default$4(0, v0_1), new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$special$$inlined$viewModels$default$5(this, v0_1));
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel), new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$special$$inlined$activityViewModels$default$3(this));
        this.l = new java.util.LinkedHashSet();
        this.m = kotlin.d.b(v1, new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$adapter$2(this));
        return;
    }

    private final void A0()
    {
        this.w0();
        this.x0();
        this.u0();
        this.r0();
        this.H0();
        return;
    }

    private final void D0()
    {
        this.m0().p().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$b(new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$subscribe$1(this)));
        this.k0().e().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$b(new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$subscribe$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.k0().f();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$b v4_1 = new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$b;
        v4_1(new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$subscribe$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    private final void E0()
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
                        java.util.Set v8_2 = this.l;
                        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter v6_2 = v6_1.getPayload();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_2);
                        v8_2.remove(((com.yunke.home.model.response.VideoLibrary) v6_2).getId());
                    } else {
                        java.util.Set v8_3 = this.l;
                        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter v6_5 = v6_1.getPayload();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_5);
                        v8_3.add(((com.yunke.home.model.response.VideoLibrary) v6_5).getId());
                    }
                    this.h0().notifyItemChanged(v2_3);
                }
                v2_0 = v7;
            }
            this.G0();
            return;
        } else {
            return;
        }
    }

    private final void F0()
    {
        if (!this.d.isEmpty()) {
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).layoutBreadcrumb.setVisibility(0);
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
                String v1_8 = this.d.iterator();
                while (v1_8.hasNext()) {
                    String v3_7 = ((com.yunke.home.model.vo.TreeGroupVO) v1_8.next());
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
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).layoutBreadcrumb.setVisibility(4);
            return;
        }
    }

    private final void G0()
    {
        int v0_9 = this.h0().g();
        androidx.appcompat.widget.AppCompatTextView v1_4 = new java.util.ArrayList();
        int v0_14 = v0_9.iterator();
        while (v0_14.hasNext()) {
            int v2_0 = v0_14.next();
            int v3_1 = ((com.yunke.home.model.vo.TreeGroupVO) v2_0);
            if ((!v3_1.isGroup()) && (v3_1.getPayload() != null)) {
                v1_4.add(v2_0);
            }
        }
        if (!v1_4.isEmpty()) {
            int v0_11;
            int v0_4 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSelectAll;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "btnSelectAll");
            x.c.r(v0_4);
            int v0_7 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnDownload;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "btnDownload");
            x.c.r(v0_7);
            int v2_2 = 0;
            if (!v1_4.isEmpty()) {
                int v0_10 = v1_4.size();
                String v4_1 = 0;
                while (v4_1 < v0_10) {
                    String v5_0 = v1_4.get(v4_1);
                    v4_1++;
                    if (!((com.yunke.home.model.vo.TreeGroupVO) v5_0).isSelected()) {
                        v0_11 = 0;
                    }
                }
                v0_11 = 1;
            }
            String v4_2;
            androidx.appcompat.widget.AppCompatTextView v1_1 = this.getVb();
            if (v0_11 == 0) {
                v4_2 = "全选";
            } else {
                v4_2 = "取消全选";
            }
            String v4_3;
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) v1_1).btnSelectAll.setText(v4_2);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSelectAll.setSelected(v0_11);
            int v0_13 = this.l.size();
            androidx.appcompat.widget.AppCompatTextView v1_10 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnDownload;
            if (v0_13 <= 0) {
                v4_3 = "下载";
            } else {
                String v4_5 = new StringBuilder();
                v4_5.append("下载(");
                v4_5.append(v0_13);
                v4_5.append(")");
                v4_3 = v4_5.toString();
            }
            v1_10.setText(v4_3);
            androidx.appcompat.widget.AppCompatTextView v6_1 = this.getVb();
            if (v0_13 > 0) {
                v2_2 = 1;
            }
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) v6_1).btnDownload.setEnabled(v2_2);
            return;
        } else {
            int v0_17 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSelectAll;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_17, "btnSelectAll");
            x.c.e(v0_17);
            androidx.appcompat.widget.AppCompatTextView v6_6 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnDownload;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "btnDownload");
            x.c.e(v6_6);
            return;
        }
    }

    public static synthetic void J(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.v0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.s0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.t0(p0, p1);
        return;
    }

    public static synthetic void M(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.z0(p0, p1);
        return;
    }

    public static synthetic void N(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.y0(p0, p1);
        return;
    }

    public static final synthetic void O(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0, com.yunke.home.model.vo.TreeGroupVO p1, java.io.File p2)
    {
        p0.c0(p1, p2);
        return;
    }

    public static final synthetic void P(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0, com.yunke.home.model.vo.TreeGroupVO p1)
    {
        p0.e0(p1);
        return;
    }

    public static final synthetic void Q(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0)
    {
        p0.f0();
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter R(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0)
    {
        return p0.h0();
    }

    public static final synthetic java.util.List S(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0)
    {
        return p0.d;
    }

    public static final synthetic java.util.Set T(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0)
    {
        return p0.l;
    }

    public static final synthetic boolean U(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0)
    {
        return p0.j;
    }

    public static final synthetic void V(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0, String p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void W(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0, String p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void X(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0, com.yunke.home.model.vo.TreeGroupVO p1)
    {
        p0.B0(p1);
        return;
    }

    public static final synthetic void Y(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0, boolean p1)
    {
        p0.C0(p1);
        return;
    }

    public static final synthetic void Z(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0)
    {
        p0.F0();
        return;
    }

    public static final synthetic void a0(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0)
    {
        p0.G0();
        return;
    }

    private final void b0()
    {
        this.l.clear();
        java.util.Iterator v0_3 = this.h0().g().iterator();
        int v2 = 0;
        while (v0_3.hasNext()) {
            com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter v3_1 = v0_3.next();
            int v4 = (v2 + 1);
            if (v2 < 0) {
                kotlin.collections.o.s();
            }
            com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter v3_2 = ((com.yunke.home.model.vo.TreeGroupVO) v3_1);
            if ((!v3_2.isGroup()) && (v3_2.isSelected())) {
                v3_2.setSelected(0);
                this.h0().notifyItemChanged(v2);
            }
            v2 = v4;
        }
        this.G0();
        return;
    }

    private final void e0(com.yunke.home.model.vo.TreeGroupVO p6)
    {
        com.android.lib.base.utils.l v0_2 = ((com.yunke.home.model.response.VideoLibrary) p6.getPayload());
        if (v0_2 != null) {
            com.android.lib.base.utils.l v0_9 = com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$a.a[this.l0(v0_2).ordinal()];
            if (v0_9 == 1) {
                android.content.Context v5_1 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "requireContext(...)");
                String v6_1 = p6.getName();
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append(v6_1);
                v1_2.append(" 已下载");
                com.android.lib.base.utils.l.a.d(v5_1, v1_2.toString());
                return;
            } else {
                if (v0_9 == 2) {
                    android.content.Context v5_2 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "requireContext(...)");
                    String v6_4 = p6.getName();
                    StringBuilder v1_5 = new StringBuilder();
                    v1_5.append(v6_4);
                    v1_5.append(" 正在下载中");
                    com.android.lib.base.utils.l.a.d(v5_2, v1_5.toString());
                    return;
                } else {
                    this.k0().g(p6, com.yunke.api.live.model.LivePlatform.CUSTOM);
                    StringBuilder v1_7 = p6.getName();
                    String v6_9 = ((com.yunke.home.model.response.VideoLibrary) p6.getPayload()).getUrl();
                    StringBuilder v3_1 = new StringBuilder();
                    v3_1.append("已开始下载：");
                    v3_1.append(v1_7);
                    v3_1.append(" : ");
                    v3_1.append(v6_9);
                    StringBuilder v1_11 = new Object[0];
                    timber.log.Timber.a.a(v3_1.toString(), v1_11);
                    android.content.Context v5_3 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v5_3, "已开始下载");
                    return;
                }
            }
        } else {
            return;
        }
    }

    private final void f0()
    {
        this.j = 0;
        this.i = 0;
        this.l.clear();
        this.F0();
        this.C();
        return;
    }

    private final com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter h0()
    {
        return ((com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter) this.m.getValue());
    }

    private final void j0()
    {
        this.m0().q(this.h, 1, 0);
        return;
    }

    private final com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel k0()
    {
        return ((com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel) this.f.getValue());
    }

    private final com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel m0()
    {
        return ((com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel) this.e.getValue());
    }

    private final void o0()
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
            this.o0();
            this.j = 1;
            this.i = v0_1;
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).layoutBreadcrumb.setVisibility(8);
            this.m0().r(v0_1);
        }
        return;
    }

    private final void r0()
    {
        androidx.appcompat.widget.AppCompatTextView v0_10 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvCount;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "tvCount");
        x.c.e(v0_10);
        androidx.appcompat.widget.AppCompatTextView v0_1 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvPlayListDuration;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "tvPlayListDuration");
        x.c.e(v0_1);
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSelectAll.setOnClickListener(new com.yunke.home.ui.videobank.add.cloud.d(this));
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnDownload.setOnClickListener(new com.yunke.home.ui.videobank.add.cloud.e(this));
        androidx.appcompat.widget.AppCompatTextView v0_12 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnAddPlayList;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "btnAddPlayList");
        x.c.e(v0_12);
        this.G0();
        return;
    }

    public static final void s0(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.E0();
        return;
    }

    public static final void t0(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d0();
        return;
    }

    private final void u0()
    {
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvReturn.setOnClickListener(new com.yunke.home.ui.videobank.add.cloud.a(this));
        return;
    }

    public static final void v0(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        timber.log.Timber$a v0_0 = 0;
        if (p3.d.isEmpty()) {
            p3.h = 0;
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
            p3.h = v0_0;
            if (v4_3 != null) {
                Object[] v1_5 = new StringBuilder();
                v1_5.append("Returning from group: ");
                v1_5.append(v4_3);
                Object[] v1_7 = new Object[0];
                timber.log.Timber.a.a(v1_5.toString(), v1_7);
            }
            p3.F0().C();
            return;
        }
    }

    private final void w0()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).baseListLayout;
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v0_2.setItemAnimator(0);
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_2.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 15)));
        return;
    }

    private final void x0()
    {
        androidx.appcompat.widget.AppCompatTextView v0_8 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "etSearch");
        v0_8.addTextChangedListener(new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$c(this));
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).ivClear.setOnClickListener(new com.yunke.home.ui.videobank.add.cloud.b(this));
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSearch.setOnClickListener(new com.yunke.home.ui.videobank.add.cloud.c(this));
        return;
    }

    public static final void y0(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) p1.getVb()).etSearch.setText("");
        p1.f0();
        return;
    }

    public static final void z0(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p0();
        return;
    }

    public final void B0(com.yunke.home.model.vo.TreeGroupVO p17)
    {
        com.lxj.xpopup.core.BasePopupView v0_11;
        com.lxj.xpopup.core.BasePopupView v0_5 = ((com.yunke.home.model.response.VideoLibrary) p17.getPayload());
        com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment v1_0 = 0;
        if (v0_5 == null) {
            v0_11 = 0;
        } else {
            v0_11 = v0_5.getUrl();
        }
        if ((v0_11 != null) && (v0_11.length() != 0)) {
            com.lxj.xpopup.core.BasePopupView v0_3 = ((com.yunke.home.model.response.VideoLibrary) p17.getPayload());
            if (v0_3 != null) {
                com.lxj.xpopup.core.BasePopupView v0_4 = v0_3.getUrl();
                if (v0_4 != null) {
                    if (com.yunke.base.utils.u.a.a(v0_4)) {
                        com.yunke.home.ui.dialog.CommonDialog v4_0 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "requireContext(...)");
                        v0_4 = com.yunke.base.utils.TaskFileDirUtil.a.a(v4_0, v0_4);
                    }
                    String v2_4 = new java.io.File(v0_4);
                    if (v2_4.exists()) {
                        com.lxj.xpopup.core.BasePopupView v0_10 = new y1.a$a(this.requireContext()).n(1).j(Boolean.TRUE);
                        android.content.Context v5 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "requireContext(...)");
                        com.yunke.home.model.vo.TreeGroupVO v3_2 = ((com.yunke.home.model.response.VideoLibrary) p17.getPayload());
                        if (v3_2 != null) {
                            v1_0 = v3_2.getName();
                        }
                        com.yunke.home.model.vo.TreeGroupVO v3_4 = new StringBuilder();
                        v3_4.append("确定要删除本地文件吗？\n");
                        v3_4.append(v1_0);
                        v0_10.d(new com.yunke.home.ui.dialog.CommonDialog(v5, "删除确认", v3_4.toString(), 0, "取消", "删除", com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$showDeleteLocalFileDialog$1.INSTANCE, new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$showDeleteLocalFileDialog$2(this, p17, v2_4), 0, 264, 0)).J();
                    } else {
                        com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment v1_2 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v1_2, "本地文件不存在");
                        return;
                    }
                }
            }
        }
        return;
    }

    public void C()
    {
        super.C();
        this.l.clear();
        if (this.j) {
            com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel v0_3 = this.i;
            if ((v0_3 != null) && (v0_3.length() != 0)) {
                com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel v0_1 = this.m0();
                String v1_1 = this.i;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                v0_1.r(v1_1);
                return;
            }
        }
        this.j0();
        return;
    }

    public final void C0(boolean p5)
    {
        if (!this.i0()) {
            if (p5 == 0) {
                int v5_8 = this.g;
                if (v5_8 != 0) {
                    v5_8.p();
                }
                this.g = 0;
                androidx.constraintlayout.widget.ConstraintLayout v4_3 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).layoutSearch;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "layoutSearch");
                x.c.r(v4_3);
                return;
            } else {
                int v5_3 = new y1.a$a(this.requireContext()).n(1);
                com.yunke.home.ui.dialog.CustomAttachTitleRightPopup v1_2 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
                int v5_9 = v5_3.q((- com.android.lib.base.utils.j.b(v1_2, 40))).r(com.lxj.xpopup.enums.PopupPosition.Right).l(Boolean.FALSE).g(((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.getRightView()).s(new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$d(this));
                android.content.Context v3_1 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
                this.g = v5_9.d(new com.yunke.home.ui.dialog.CustomAttachTitleRightPopup(v3_1, "点击分组：可查看分组内容；\n点击视频checkbox：可选择视频；\n点击\"全选\"：可选择所有视频；\n点击\"下载\"：可下载已选中的视频")).J();
                androidx.constraintlayout.widget.ConstraintLayout v4_6 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).layoutSearch;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "layoutSearch");
                x.c.g(v4_6);
                return;
            }
        } else {
            return;
        }
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter v1 = this.h0();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final void H0()
    {
        this.C0(0);
        if (!this.j) {
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.H("云端视频库");
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.l(0);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.C("");
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.x(0);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.f(com.yunke.home.R$drawable.icon_back);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$f(this));
            androidx.appcompat.widget.AppCompatTextView v0_29 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_29, "etSearch");
            x.c.r(v0_29);
            androidx.appcompat.widget.AppCompatTextView v0_32 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSearch;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_32, "btnSearch");
            x.c.r(v0_32);
            androidx.appcompat.widget.AppCompatTextView v0_35 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvReturn;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_35, "tvReturn");
            x.c.r(v0_35);
            this.F0();
            return;
        } else {
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.H("搜索结果");
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.l(0);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.C("");
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.x(0);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.f(com.yunke.home.R$drawable.icon_back);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$e(this));
            androidx.appcompat.widget.AppCompatTextView v0_2 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "etSearch");
            x.c.r(v0_2);
            androidx.appcompat.widget.AppCompatTextView v0_5 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSearch;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "btnSearch");
            x.c.r(v0_5);
            androidx.appcompat.widget.AppCompatTextView v0_9 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvReturn;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "tvReturn");
            x.c.r(v0_9);
            this.F0();
            return;
        }
    }

    public final void c0(com.yunke.home.model.vo.TreeGroupVO p5, java.io.File p6)
    {
        if (!p6.delete()) {
            StringBuilder v2_12 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_12, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v2_12, "删除失败");
            String v6_1 = p6.getAbsolutePath();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("删除本地文件失败:");
            v2_1.append(v6_1);
            StringBuilder v2_2 = new Object[0];
            timber.log.Timber.a.d(v2_1.toString(), v2_2);
            return;
        } else {
            p5.addOrUpdateState(com.yunke.home.view.MaterialState.INIT);
            this.h0().i(p5);
            StringBuilder v2_6 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v2_6, "删除成功");
            String v6_3 = p6.getAbsolutePath();
            StringBuilder v2_8 = new StringBuilder();
            v2_8.append("已删除本地文件:");
            v2_8.append(v6_3);
            StringBuilder v2_9 = new Object[0];
            timber.log.Timber.a.a(v2_8.toString(), v2_9);
            return;
        }
    }

    public final void d0()
    {
        if (!this.l.isEmpty()) {
            com.android.lib.base.utils.l v0_10 = this.h0().g();
            StringBuilder v2_0 = new java.util.ArrayList();
            com.android.lib.base.utils.l v0_1 = v0_10.iterator();
            while (v0_1.hasNext()) {
                android.content.Context v3_5 = v0_1.next();
                String v4_3 = ((com.yunke.home.model.vo.TreeGroupVO) v3_5);
                if ((!v4_3.isGroup()) && ((v4_3.getPayload() != null) && (this.l.contains(((com.yunke.home.model.response.VideoLibrary) v4_3.getPayload()).getId())))) {
                    v2_0.add(v3_5);
                }
            }
            com.android.lib.base.utils.l v0_2 = this.g0(v2_0);
            StringBuilder v2_2 = ((java.util.List) v0_2.component1());
            v0_2.component2();
            if (!v2_2.isEmpty()) {
                com.android.lib.base.utils.l v0_6 = v2_2.iterator();
                while (v0_6.hasNext()) {
                    this.k0().g(((com.yunke.home.model.vo.TreeGroupVO) v0_6.next()), com.yunke.api.live.model.LivePlatform.CUSTOM);
                }
                android.content.Context v3_2 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
                String v1_1 = v2_2.size();
                StringBuilder v2_4 = new StringBuilder();
                v2_4.append("已开始下载");
                v2_4.append(v1_1);
                v2_4.append("个视频");
                com.android.lib.base.utils.l.a.d(v3_2, v2_4.toString());
                this.b0();
                return;
            } else {
                StringBuilder v2_5 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v2_5, "所选视频均已下载或正在下载中");
                this.b0();
                return;
            }
        } else {
            android.content.Context v6_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v6_1, "请选择要下载的视频");
            return;
        }
    }

    public final kotlin.Pair g0(java.util.List p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            String v2_1 = ((com.yunke.home.model.vo.TreeGroupVO) v6_1.next());
            if (v2_1.getPayload() != null) {
                StringBuilder v3_5 = com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$a.a[this.l0(((com.yunke.home.model.response.VideoLibrary) v2_1.getPayload())).ordinal()];
                if (v3_5 == 1) {
                    String v2_2 = v2_1.getName();
                    StringBuilder v3_7 = new StringBuilder();
                    v3_7.append(v2_2);
                    v3_7.append("(已下载)");
                    v1_1.add(v3_7.toString());
                } else {
                    if (v3_5 == 2) {
                        String v2_5 = v2_1.getName();
                        StringBuilder v3_9 = new StringBuilder();
                        v3_9.append(v2_5);
                        v3_9.append("(下载中)");
                        v1_1.add(v3_9.toString());
                    } else {
                        v0_1.add(v2_1);
                    }
                }
            }
        }
        kotlin.Pair v5_1 = new kotlin.Pair;
        v5_1(v0_1, v1_1);
        return v5_1;
    }

    public final boolean i0()
    {
        boolean v2_1 = this.getArguments();
        if (!v2_1) {
            return 0;
        } else {
            return v2_1.getBoolean("embedded", 0);
        }
    }

    public final com.yunke.home.view.MaterialState l0(com.yunke.home.model.response.VideoLibrary p3)
    {
        com.yunke.home.view.MaterialState v2_0 = p3.getUrl();
        if (v2_0 != null) {
            if (!w.b.a(new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v2_0)))) {
                if (!com.yunke.home.model.MaterialDownloadManager.INSTANCE.isDownloading(v2_0)) {
                    return com.yunke.home.view.MaterialState.INIT;
                } else {
                    return com.yunke.home.view.MaterialState.DOWNLOADING;
                }
            } else {
                return com.yunke.home.view.MaterialState.DOWNLOAD;
            }
        } else {
            return com.yunke.home.view.MaterialState.INIT;
        }
    }

    public final boolean n0()
    {
        if (!this.j) {
            if (this.d.isEmpty()) {
                return 0;
            } else {
                ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvReturn.performClick();
                return 1;
            }
        } else {
            this.f0();
            return 1;
        }
    }

    public void onCreate(android.os.Bundle p2)
    {
        androidx.transition.Transition v2_5;
        super.onCreate(p2);
        androidx.transition.Transition v2_4 = this.getArguments();
        if (v2_4 == null) {
            v2_5 = 0;
        } else {
            v2_5 = v2_4.getString("group_id");
        }
        this.h = v2_5;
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
        if (this.k) {
            this.k = 0;
            this.j = 0;
            this.i = 0;
            this.d.clear();
            this.h = 0;
            this.F0();
            this.C();
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.A0();
        if (this.i0()) {
            androidx.activity.OnBackPressedDispatcher v2_1 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "titleBar");
            x.c.e(v2_1);
        }
        this.D0();
        this.C();
        if (!this.i0()) {
            androidx.activity.OnBackPressedDispatcher v2_4 = this.requireActivity().getOnBackPressedDispatcher();
            androidx.lifecycle.LifecycleOwner v3_2 = this.getViewLifecycleOwner();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getViewLifecycleOwner(...)");
            v2_4.addCallback(v3_2, new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$onViewCreated$1(this));
        }
        return;
    }

    public void q()
    {
        super.q();
        this.A().getStateLayoutConfig().b(4, this.getString(com.android.lib.base.R$string.base_error_no_data), "去企业后台添加视频");
        return;
    }

    public final void q0(boolean p1)
    {
        this.k = p1;
        return;
    }
}
