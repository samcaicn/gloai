package com.yunke.home.ui.liveStream.audio.studio;
public final class ChooseTTSForStudioFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public final kotlin.c e;
    public String f;
    public boolean g;
    public final kotlin.c h;

    public ChooseTTSForStudioFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_10 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel), new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$special$$inlined$viewModels$default$3(v0_10), new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$special$$inlined$viewModels$default$4(0, v0_10), new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$special$$inlined$viewModels$default$5(this, v0_10));
        kotlin.c v0_5 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$special$$inlined$viewModels$default$6(this)));
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.ttsbank.choose.TTSChooseViewModel), new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$special$$inlined$viewModels$default$8(v0_5), new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$special$$inlined$viewModels$default$9(0, v0_5), new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$special$$inlined$viewModels$default$10(this, v0_5));
        this.h = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$adapter$2(this));
        return;
    }

    public static synthetic void J(com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment.f0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment.e0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment.b0(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.ttsbank.choose.TTSPackageChooseAdapter M(com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment p0)
    {
        return p0.S();
    }

    public static final synthetic com.yunke.home.ui.ttsbank.choose.TTSChooseViewModel N(com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment p0)
    {
        return p0.T();
    }

    public static final synthetic void O(com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment p0)
    {
        p0.i0();
        return;
    }

    public static final synthetic void P(com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment p0)
    {
        p0.k0();
        return;
    }

    private final void Q()
    {
        this.g = 0;
        this.f = 0;
        ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).etSearch.setText("");
        this.C();
        return;
    }

    private final void Z()
    {
        String v0_1 = kotlin.text.StringsKt__StringsKt.T0(String.valueOf(((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).etSearch.getText())).toString();
        if (v0_1.length() <= 0) {
            this.Q();
            return;
        } else {
            this.g = 1;
            this.f = v0_1;
            this.X().f(this.T().c(), 1, 50, v0_1);
            return;
        }
    }

    private final void a0()
    {
        ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).btnConfirm.setOnClickListener(new com.yunke.home.ui.liveStream.audio.studio.i(this));
        this.k0();
        return;
    }

    public static final void b0(com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.android.lib.base.utils.l v4_4 = p3.S().g();
        String v0_3 = new java.util.ArrayList();
        com.android.lib.base.utils.l v4_5 = v4_4.iterator();
        while (v4_5.hasNext()) {
            Object v1_1 = v4_5.next();
            if (((com.yunke.home.model.response.TTSInfo) v1_1).isSelected()) {
                v0_3.add(v1_1);
            }
        }
        if (!v0_3.isEmpty()) {
            p3.Y(v0_3);
            return;
        } else {
            android.content.Context v3_1 = p3.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v3_1, "请选择TTS语音包");
            return;
        }
    }

    private final void c0()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).baseListLayout;
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v0_2.setItemAnimator(0);
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_2.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 8)));
        return;
    }

    private final void d0()
    {
        ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).etSearch.setHint("搜索TTS语音包");
        androidx.appcompat.widget.AppCompatTextView v0_11 = ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).etSearch;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "etSearch");
        v0_11.addTextChangedListener(new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$b(this));
        ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).ivClear.setOnClickListener(new com.yunke.home.ui.liveStream.audio.studio.g(this));
        ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).btnSearch.setOnClickListener(new com.yunke.home.ui.liveStream.audio.studio.h(this));
        return;
    }

    public static final void e0(com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        ((com.yunke.home.databinding.FragmentTtsChooseBinding) p1.getVb()).etSearch.setText("");
        p1.Q();
        return;
    }

    public static final void f0(com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.Z();
        return;
    }

    private final void g0()
    {
        ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).titleBar.H("选择TTS语音包");
        ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$c(this));
        return;
    }

    private final void h0()
    {
        this.g0();
        this.d0();
        this.a0();
        this.c0();
        return;
    }

    private final void i0()
    {
        int v0_7 = this.T().c();
        boolean v2_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
        com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceSettingDialogFragment v1_1 = new com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceSettingDialogFragment(v2_2);
        v1_1.X(v0_7, this.T().b());
        v1_1.Y(new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$d(this));
        com.lxj.xpopup.core.BasePopupView v4_2 = Boolean.FALSE;
        new y1.a$a(this.requireContext()).i(v4_2).p(v4_2).h(0).o(0).k(0).d(v1_1).J();
        return;
    }

    private final void j0()
    {
        this.X().h().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$a(new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.X().g();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$a v4_1 = new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$a;
        v4_1(new com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public void C()
    {
        super.C();
        if (this.g) {
            com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel v0_3 = this.f;
            if ((v0_3 != null) && (v0_3.length() != 0)) {
                this.X().f(this.T().c(), 1, 50, this.f);
                return;
            }
        }
        this.X().f(this.T().c(), 1, 50, 0);
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.ttsbank.choose.TTSPackageChooseAdapter v1 = this.S();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final String R(long p8)
    {
        Long v2_0 = (p8 / ((long) 3600));
        Long v0_4 = ((p8 % ((long) 3600)) / ((long) 60));
        Object[] v8_10 = (p8 % ((long) 60));
        if (v2_0 <= 0) {
            if (v0_4 <= 0) {
                String v7_3 = String.format(java.util.Locale.ROOT, "%d秒", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v8_10)}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "format(...)");
                return v7_3;
            } else {
                String v7_6 = String.format(java.util.Locale.ROOT, "%d分钟%02d秒", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v0_4), Long.valueOf(v8_10)}), 2));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "format(...)");
                return v7_6;
            }
        } else {
            String v7_8 = String.format(java.util.Locale.ROOT, "%d小时%02d分钟%02d秒", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v2_0), Long.valueOf(v0_4), Long.valueOf(v8_10)}), 3));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_8, "format(...)");
            return v7_8;
        }
    }

    public final com.yunke.home.ui.ttsbank.choose.TTSPackageChooseAdapter S()
    {
        return ((com.yunke.home.ui.ttsbank.choose.TTSPackageChooseAdapter) this.h.getValue());
    }

    public final com.yunke.home.ui.ttsbank.choose.TTSChooseViewModel T()
    {
        return ((com.yunke.home.ui.ttsbank.choose.TTSChooseViewModel) this.e.getValue());
    }

    public final int U()
    {
        return this.T().c().size();
    }

    public final int V()
    {
        java.util.Iterator v2_3 = this.T().c().iterator();
        int v0 = 0;
        while (v2_3.hasNext()) {
            v0 += ((com.yunke.home.model.response.TTSInfo) v2_3.next()).getTaskCount();
        }
        return v0;
    }

    public final long W()
    {
        java.util.Iterator v4_3 = this.T().c().iterator();
        long v0 = 0;
        while (v4_3.hasNext()) {
            v0 += ((long) ((com.yunke.home.model.response.TTSInfo) v4_3.next()).getPackageDuration());
        }
        return v0;
    }

    public final com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel X()
    {
        return ((com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel) this.d.getValue());
    }

    public final void Y(java.util.List p5)
    {
        String v1_0 = p5.size();
        Object[] v2_3 = new StringBuilder();
        v2_3.append("Selected TTS packages: ");
        v2_3.append(v1_0);
        Object[] v2_1 = new Object[0];
        timber.log.Timber.a.a(v2_3.toString(), v2_1);
        this.X().e(p5);
        return;
    }

    public final void k0()
    {
        String v0_0 = this.U();
        StringBuilder v1_0 = this.V();
        String v2_2 = this.W();
        if (v0_0 <= null) {
            androidx.constraintlayout.widget.ConstraintLayout v6_2 = ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).layoutBottom;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "layoutBottom");
            x.c.e(v6_2);
            return;
        } else {
            String v5_2 = ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).layoutBottom;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "layoutBottom");
            x.c.r(v5_2);
            android.widget.TextView v4_2 = ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).tvSelectedInfo;
            String v2_0 = this.R(v2_2);
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("已选择");
            v3_1.append(v0_0);
            v3_1.append("个语音包，共");
            v3_1.append(v1_0);
            v3_1.append("个音频，\n总时长: ");
            v3_1.append(v2_0);
            v4_2.setText(v3_1.toString());
            androidx.constraintlayout.widget.ConstraintLayout v6_5 = ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.getVb()).btnConfirm;
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("确认选择(");
            v1_4.append(v0_0);
            v1_4.append(")");
            v6_5.setText(v1_4.toString());
            return;
        }
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.T().d(kotlin.collections.o.j());
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.h0();
        this.j0();
        this.c();
        return;
    }
}
