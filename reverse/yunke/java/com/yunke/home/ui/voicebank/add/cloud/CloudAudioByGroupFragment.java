package com.yunke.home.ui.voicebank.add.cloud;
public final class CloudAudioByGroupFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public static final com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$Companion Companion;
    public final java.util.List d;
    public final kotlin.c e;
    public final kotlin.c f;
    public String g;
    public String h;
    public boolean i;
    public boolean j;
    public final java.util.Set k;
    public final kotlin.c l;

    static CloudAudioByGroupFragment()
    {
        com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment.Companion = new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$Companion(0);
        return;
    }

    public CloudAudioByGroupFragment()
    {
        this.d = new java.util.ArrayList();
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_1 = kotlin.d.b(v1, new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$special$$inlined$viewModels$default$1(this)));
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel), new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$special$$inlined$viewModels$default$3(v0_1), new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$special$$inlined$viewModels$default$4(0, v0_1), new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$special$$inlined$viewModels$default$5(this, v0_1));
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.voicebank.add.cloud.CloudAudioViewModel), new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$special$$inlined$activityViewModels$default$3(this));
        this.k = new java.util.LinkedHashSet();
        this.l = kotlin.d.b(v1, new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$adapter$2(this));
        return;
    }

    private final void A0()
    {
        int v0_9 = this.d0().g();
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
            int v0_13 = this.k.size();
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

    private final void B0()
    {
        if (!this.i) {
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.H("云端语音库");
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.l(0);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.C(0);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.x(0);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.f(com.yunke.home.R$drawable.icon_back);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$f(this));
            androidx.appcompat.widget.AppCompatTextView v0_24 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_24, "etSearch");
            x.c.r(v0_24);
            androidx.appcompat.widget.AppCompatTextView v0_27 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSearch;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_27, "btnSearch");
            x.c.r(v0_27);
            androidx.appcompat.widget.AppCompatTextView v0_30 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvReturn;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_30, "tvReturn");
            x.c.r(v0_30);
            this.z0();
            return;
        } else {
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.H("搜索结果");
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.l(0);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.C(0);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.x(0);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.f(com.yunke.home.R$drawable.icon_back);
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$e(this));
            androidx.appcompat.widget.AppCompatTextView v0_54 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_54, "etSearch");
            x.c.e(v0_54);
            androidx.appcompat.widget.AppCompatTextView v0_3 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSearch;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "btnSearch");
            x.c.e(v0_3);
            androidx.appcompat.widget.AppCompatTextView v0_6 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).ivClear;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "ivClear");
            x.c.e(v0_6);
            androidx.appcompat.widget.AppCompatTextView v6_3 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvReturn;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "tvReturn");
            x.c.e(v6_3);
            return;
        }
    }

    public static synthetic void J(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment.o0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment.v0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment.p0(p0, p1);
        return;
    }

    public static synthetic void M(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment.r0(p0, p1);
        return;
    }

    public static synthetic void N(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment.u0(p0, p1);
        return;
    }

    public static final synthetic void O(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0, com.yunke.home.model.vo.TreeGroupVO p1)
    {
        p0.Z(p1);
        return;
    }

    public static final synthetic void P(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0)
    {
        p0.b0();
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter Q(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0)
    {
        return p0.d0();
    }

    public static final synthetic java.util.List R(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0)
    {
        return p0.d;
    }

    public static final synthetic java.util.Set S(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0)
    {
        return p0.k;
    }

    public static final synthetic boolean T(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0)
    {
        return p0.i;
    }

    public static final synthetic void U(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0, String p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void V(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0, String p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void W(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0)
    {
        p0.z0();
        return;
    }

    public static final synthetic void X(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0)
    {
        p0.A0();
        return;
    }

    private final void Y()
    {
        this.k.clear();
        java.util.Iterator v0_3 = this.d0().g().iterator();
        int v2 = 0;
        while (v0_3.hasNext()) {
            com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter v3_1 = v0_3.next();
            int v4 = (v2 + 1);
            if (v2 < 0) {
                kotlin.collections.o.s();
            }
            com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter v3_2 = ((com.yunke.home.model.vo.TreeGroupVO) v3_1);
            if ((!v3_2.isGroup()) && (v3_2.isSelected())) {
                v3_2.setSelected(0);
                this.d0().notifyItemChanged(v2);
            }
            v2 = v4;
        }
        this.A0();
        return;
    }

    private final void Z(com.yunke.home.model.vo.TreeGroupVO p13)
    {
        com.android.lib.base.utils.l v0_2 = ((com.yunke.home.model.response.AudioLibrary) p13.getPayload());
        if (v0_2 != null) {
            StringBuilder v1_7 = v0_2.getUrl();
            if ((v1_7 != null) && (v1_7.length() != 0)) {
                StringBuilder v1_2 = com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$a.a[this.e0(v0_2).ordinal()];
                if (v1_2 == 1) {
                    android.content.Context v12_1 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_1, "requireContext(...)");
                    String v13_1 = p13.getName();
                    StringBuilder v1_4 = new StringBuilder();
                    v1_4.append(v13_1);
                    v1_4.append(" 已下载");
                    com.android.lib.base.utils.l.a.d(v12_1, v1_4.toString());
                    return;
                } else {
                    if (v1_2 == 2) {
                        android.content.Context v12_2 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_2, "requireContext(...)");
                        String v13_4 = p13.getName();
                        StringBuilder v1_6 = new StringBuilder();
                        v1_6.append(v13_4);
                        v1_6.append(" 正在下载中");
                        com.android.lib.base.utils.l.a.d(v12_2, v1_6.toString());
                        return;
                    } else {
                        com.yunke.home.model.MaterialDownloadManager.download$default(com.yunke.home.model.MaterialDownloadManager.INSTANCE, v0_2.getId(), v0_2.getName(), v0_2.getUrl(), com.yunke.api.live.model.LivePlatform.CUSTOM, 0, 16, 0);
                        android.content.Context v12_3 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_3, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v12_3, "已开始下载");
                        return;
                    }
                }
            } else {
                android.content.Context v12_4 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_4, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v12_4, "音频链接无效");
                return;
            }
        } else {
            return;
        }
    }

    private final void a0()
    {
        if (!this.k.isEmpty()) {
            com.android.lib.base.utils.l v0_10 = this.d0().g();
            StringBuilder v2_0 = new java.util.ArrayList();
            com.android.lib.base.utils.l v0_1 = v0_10.iterator();
            while (v0_1.hasNext()) {
                android.content.Context v3_5 = v0_1.next();
                String v4_2 = ((com.yunke.home.model.vo.TreeGroupVO) v3_5);
                if ((!v4_2.isGroup()) && ((v4_2.getPayload() != null) && (this.k.contains(((com.yunke.home.model.response.AudioLibrary) v4_2.getPayload()).getId())))) {
                    v2_0.add(v3_5);
                }
            }
            com.android.lib.base.utils.l v0_2 = this.c0(v2_0);
            StringBuilder v2_2 = ((java.util.List) v0_2.component1());
            v0_2.component2();
            if (!v2_2.isEmpty()) {
                com.android.lib.base.utils.l v0_6 = v2_2.iterator();
                while (v0_6.hasNext()) {
                    this.Z(((com.yunke.home.model.vo.TreeGroupVO) v0_6.next()));
                }
                android.content.Context v3_2 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
                String v1_1 = v2_2.size();
                StringBuilder v2_4 = new StringBuilder();
                v2_4.append("已开始下载");
                v2_4.append(v1_1);
                v2_4.append("个音频");
                com.android.lib.base.utils.l.a.d(v3_2, v2_4.toString());
                this.Y();
                return;
            } else {
                StringBuilder v2_5 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v2_5, "所选音频均已下载或正在下载中");
                this.Y();
                return;
            }
        } else {
            android.content.Context v6_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v6_1, "请选择要下载的音频");
            return;
        }
    }

    private final void b0()
    {
        this.i = 0;
        this.h = 0;
        this.z0();
        this.C();
        return;
    }

    private final com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter d0()
    {
        return ((com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter) this.l.getValue());
    }

    private final boolean f0()
    {
        boolean v2_1 = this.getArguments();
        if (!v2_1) {
            return 0;
        } else {
            return v2_1.getBoolean("embedded", 0);
        }
    }

    private final void g0()
    {
        this.i0().g(this.g, 1, 0);
        return;
    }

    private final com.yunke.home.ui.voicebank.add.cloud.CloudAudioViewModel h0()
    {
        return ((com.yunke.home.ui.voicebank.add.cloud.CloudAudioViewModel) this.f.getValue());
    }

    private final com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel i0()
    {
        return ((com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel) this.e.getValue());
    }

    private final void k0()
    {
        android.view.inputmethod.InputMethodManager v0_1 = this.requireActivity().getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((android.view.inputmethod.InputMethodManager) v0_1).hideSoftInputFromWindow(((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch.getWindowToken(), 0);
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch.clearFocus();
        return;
    }

    private final void l0()
    {
        String v0_1 = kotlin.text.StringsKt__StringsKt.T0(String.valueOf(((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch.getText())).toString();
        if (v0_1.length() > 0) {
            this.k0();
            this.i = 1;
            this.h = v0_1;
            ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).layoutBreadcrumb.setVisibility(8);
            this.i0().j(v0_1);
        }
        return;
    }

    private final void n0()
    {
        androidx.appcompat.widget.AppCompatTextView v0_10 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnAddPlayList;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "btnAddPlayList");
        x.c.e(v0_10);
        androidx.appcompat.widget.AppCompatTextView v0_1 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvCount;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "tvCount");
        x.c.e(v0_1);
        androidx.appcompat.widget.AppCompatTextView v0_4 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvPlayListDuration;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "tvPlayListDuration");
        x.c.e(v0_4);
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSelectAll.setOnClickListener(new com.yunke.home.ui.voicebank.add.cloud.a(this));
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnDownload.setOnClickListener(new com.yunke.home.ui.voicebank.add.cloud.b(this));
        this.A0();
        return;
    }

    public static final void o0(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.y0();
        return;
    }

    public static final void p0(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.a0();
        return;
    }

    private final void q0()
    {
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvReturn.setOnClickListener(new com.yunke.home.ui.voicebank.add.cloud.c(this));
        return;
    }

    public static final void r0(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        timber.log.Timber$a v0_0 = 0;
        if (p3.d.isEmpty()) {
            p3.g = 0;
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
            p3.g = v0_0;
            if (v4_3 != null) {
                Object[] v1_5 = new StringBuilder();
                v1_5.append("Returning from group: ");
                v1_5.append(v4_3);
                Object[] v1_7 = new Object[0];
                timber.log.Timber.a.a(v1_5.toString(), v1_7);
            }
            p3.z0().c();
            return;
        }
    }

    private final void s0()
    {
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.H("云端语音库");
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch.setHint("请输入分组名称");
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$c(this));
        androidx.recyclerview.widget.RecyclerView v0_7 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).baseListLayout;
        v0_7.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v0_7.setItemAnimator(0);
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_7.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 15)));
        return;
    }

    private final void t0()
    {
        androidx.appcompat.widget.AppCompatTextView v0_8 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).etSearch;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "etSearch");
        v0_8.addTextChangedListener(new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$d(this));
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).ivClear.setOnClickListener(new com.yunke.home.ui.voicebank.add.cloud.d(this));
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).btnSearch.setOnClickListener(new com.yunke.home.ui.voicebank.add.cloud.e(this));
        return;
    }

    public static final void u0(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) p1.getVb()).etSearch.setText("");
        p1.b0();
        return;
    }

    public static final void v0(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.l0();
        return;
    }

    private final void w0()
    {
        this.s0();
        this.t0();
        this.q0();
        this.n0();
        this.B0();
        return;
    }

    private final void x0()
    {
        this.i0().f().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$b(new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.h0().f();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$b v4_1 = new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$b;
        v4_1(new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    private final void y0()
    {
        int v0_4 = this.d0().g();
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
                com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter v6_0 = v1_1.get(v5_3);
                v5_3++;
                int v7 = (v2_0 + 1);
                if (v2_0 < 0) {
                    kotlin.collections.o.s();
                }
                com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter v6_1 = ((com.yunke.home.model.vo.TreeGroupVO) v6_0);
                int v2_3 = this.d0().g().indexOf(v6_1);
                if (v2_3 >= 0) {
                    v6_1.setSelected((v0_5 ^ 1));
                    if (!v6_1.isSelected()) {
                        java.util.Set v8_2 = this.k;
                        com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter v6_2 = v6_1.getPayload();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_2);
                        v8_2.remove(((com.yunke.home.model.response.AudioLibrary) v6_2).getId());
                    } else {
                        java.util.Set v8_3 = this.k;
                        com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter v6_5 = v6_1.getPayload();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_5);
                        v8_3.add(((com.yunke.home.model.response.AudioLibrary) v6_5).getId());
                    }
                    this.d0().notifyItemChanged(v2_3);
                }
                v2_0 = v7;
            }
            this.A0();
            return;
        } else {
            return;
        }
    }

    private final void z0()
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

    public void C()
    {
        super.C();
        if (this.i) {
            com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel v0_1 = this.h;
            if ((v0_1 != null) && (v0_1.length() != 0)) {
                com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel v0_3 = this.i0();
                String v1_1 = this.h;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                v0_3.j(v1_1);
                return;
            }
        }
        this.g0();
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.liveStream.audio.cloud.CloudAudioChooseAdapter v1 = this.d0();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final kotlin.Pair c0(java.util.List p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            String v2_1 = ((com.yunke.home.model.vo.TreeGroupVO) v6_1.next());
            if (v2_1.getPayload() != null) {
                StringBuilder v3_5 = com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$a.a[this.e0(((com.yunke.home.model.response.AudioLibrary) v2_1.getPayload())).ordinal()];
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

    public final com.yunke.home.view.MaterialState e0(com.yunke.home.model.response.AudioLibrary p3)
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

    public final boolean j0()
    {
        if (!this.i) {
            if (this.d.isEmpty()) {
                return 0;
            } else {
                ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).tvReturn.performClick();
                return 1;
            }
        } else {
            this.b0();
            return 1;
        }
    }

    public final void m0(boolean p1)
    {
        this.j = p1;
        return;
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
        this.g = v2_5;
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        this.k.clear();
        return;
    }

    public void onPause()
    {
        super.onPause();
        this.k0();
        return;
    }

    public void onResume()
    {
        super.onResume();
        if (this.j) {
            this.j = 0;
            this.i = 0;
            this.h = 0;
            this.d.clear();
            this.g = 0;
            this.z0();
            this.C();
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.w0();
        if (this.f0()) {
            androidx.activity.OnBackPressedDispatcher v2_1 = ((com.yunke.home.databinding.FragmentChooseCloudMediaBinding) this.getVb()).titleBar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "titleBar");
            x.c.e(v2_1);
        }
        this.x0();
        this.c();
        if (!this.f0()) {
            androidx.activity.OnBackPressedDispatcher v2_4 = this.requireActivity().getOnBackPressedDispatcher();
            androidx.lifecycle.LifecycleOwner v3_2 = this.getViewLifecycleOwner();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getViewLifecycleOwner(...)");
            v2_4.addCallback(v3_2, new com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment$onViewCreated$1(this));
        }
        return;
    }
}
