package com.yunke.home.ui.ttsbank.remote;
public final class TTSDetailFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public static final com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$Companion Companion;
    public final kotlin.c d;
    public String e;
    public String f;
    public int g;
    public final int h;
    public final kotlin.c i;

    static TTSDetailFragment()
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailFragment.Companion = new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$Companion(0);
        return;
    }

    public TTSDetailFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_9 = kotlin.d.b(v1, new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel), new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$special$$inlined$viewModels$default$3(v0_9), new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$special$$inlined$viewModels$default$4(0, v0_9), new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$special$$inlined$viewModels$default$5(this, v0_9));
        this.e = "";
        this.f = "";
        this.g = 1;
        this.h = 80;
        this.i = kotlin.d.b(v1, new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$adapter$2(this));
        return;
    }

    public static synthetic void J(com.yunke.home.ui.ttsbank.remote.TTSDetailFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailFragment.Y(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.ttsbank.remote.TTSDetailFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailFragment.Z(p0, p1);
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.ttsbank.remote.TTSDetailFragment p0, com.yunke.home.model.response.TTSLibrary p1)
    {
        p0.T(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter M(com.yunke.home.ui.ttsbank.remote.TTSDetailFragment p0)
    {
        return p0.U();
    }

    public static final synthetic int N(com.yunke.home.ui.ttsbank.remote.TTSDetailFragment p0)
    {
        return p0.g;
    }

    public static final synthetic int O(com.yunke.home.ui.ttsbank.remote.TTSDetailFragment p0)
    {
        return p0.h;
    }

    public static final synthetic void P(com.yunke.home.ui.ttsbank.remote.TTSDetailFragment p0, com.yunke.home.model.response.TTSLibrary p1)
    {
        p0.W(p1);
        return;
    }

    public static final synthetic void Q(com.yunke.home.ui.ttsbank.remote.TTSDetailFragment p0)
    {
        p0.d0();
        return;
    }

    private final void X()
    {
        ((com.yunke.home.databinding.FragmentTtsDetailBinding) this.getVb()).btnSelectAll.setOnClickListener(new com.yunke.home.ui.ttsbank.remote.k(this));
        ((com.yunke.home.databinding.FragmentTtsDetailBinding) this.getVb()).btnDownload.setOnClickListener(new com.yunke.home.ui.ttsbank.remote.l(this));
        this.d0();
        return;
    }

    public static final void Y(com.yunke.home.ui.ttsbank.remote.TTSDetailFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.c0();
        return;
    }

    public static final void Z(com.yunke.home.ui.ttsbank.remote.TTSDetailFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.S();
        return;
    }

    private final void a0()
    {
        ((com.yunke.home.databinding.FragmentTtsDetailBinding) this.getVb()).titleBar.H(this.f);
        ((com.yunke.home.databinding.FragmentTtsDetailBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$b(this));
        this.X();
        androidx.recyclerview.widget.RecyclerView v0_3 = ((com.yunke.home.databinding.FragmentTtsDetailBinding) this.getVb()).baseListLayout;
        v0_3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v0_3.setItemAnimator(0);
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_3.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 10)));
        return;
    }

    private final void b0()
    {
        this.V().m().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$a(new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$subscribe$1(this)));
        this.V().n().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$a(new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$subscribe$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.V().i();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$a v4_1 = new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$a;
        v4_1(new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment$subscribe$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    private final void c0()
    {
        java.util.Iterator v0_2 = this.U().g();
        if (!v0_2.isEmpty()) {
            int v1_1;
            int v2 = 0;
            if (!v0_2.isEmpty()) {
                int v1_0 = v0_2.iterator();
                while (v1_0.hasNext()) {
                    if (!((com.yunke.home.model.response.TTSLibrary) v1_0.next()).isSelected()) {
                        v1_1 = 0;
                    }
                }
                v1_1 = 1;
            }
            java.util.Iterator v0_1 = v0_2.iterator();
            while (v0_1.hasNext()) {
                com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter v4_5 = v0_1.next();
                int v5 = (v2 + 1);
                if (v2 < 0) {
                    kotlin.collections.o.s();
                }
                ((com.yunke.home.model.response.TTSLibrary) v4_5).setSelected((v1_1 ^ 1));
                this.U().notifyItemChanged(v2);
                v2 = v5;
            }
            this.d0();
            return;
        } else {
            return;
        }
    }

    public void B()
    {
        super.B();
        this.g = (this.g + 1);
        this.V().l(this.g, this.h, this.e);
        return;
    }

    public void C()
    {
        super.C();
        this.g = 1;
        this.V().l(this.g, this.h, this.e);
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter v1 = this.U();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentTtsDetailBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 1, 0, 8, 0);
    }

    public final void R()
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter v0_3 = this.U().g().iterator();
        while (v0_3.hasNext()) {
            ((com.yunke.home.model.response.TTSLibrary) v0_3.next()).setSelected(0);
        }
        this.U().notifyDataSetChanged();
        this.d0();
        return;
    }

    public final void S()
    {
        com.android.lib.base.utils.l v0_4 = this.U().g();
        String v1_5 = new java.util.ArrayList();
        com.android.lib.base.utils.l v0_6 = v0_4.iterator();
        while (v0_6.hasNext()) {
            StringBuilder v2_3 = v0_6.next();
            if (((com.yunke.home.model.response.TTSLibrary) v2_3).isSelected()) {
                v1_5.add(v2_3);
            }
        }
        if (!v1_5.isEmpty()) {
            com.android.lib.base.utils.l v0_2 = v1_5.size();
            android.content.Context v3_0 = 0;
            while (v3_0 < v0_2) {
                String v4_1 = v1_5.get(v3_0);
                v3_0++;
                this.T(((com.yunke.home.model.response.TTSLibrary) v4_1));
            }
            android.content.Context v3_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
            String v1_0 = v1_5.size();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("已开始下载");
            v2_2.append(v1_0);
            v2_2.append("个音频");
            com.android.lib.base.utils.l.a.d(v3_1, v2_2.toString());
            this.R();
            return;
        } else {
            android.content.Context v5_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v5_1, "请选择要下载的音频");
            return;
        }
    }

    public final void T(com.yunke.home.model.response.TTSLibrary p2)
    {
        String v0_0 = p2.getTargetUrl();
        if ((v0_0 != null) && (v0_0.length() != 0)) {
            this.V().h(p2);
            return;
        } else {
            com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel v1_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v1_1, "音频链接无效");
            return;
        }
    }

    public final com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter U()
    {
        return ((com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter) this.i.getValue());
    }

    public final com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel V()
    {
        return ((com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel) this.d.getValue());
    }

    public final void W(com.yunke.home.model.response.TTSLibrary p7)
    {
        com.yunke.home.ui.videobank.play.VideoPlayFragment v0_0 = p7.getTargetUrl();
        if ((v0_0 != null) && (v0_0.length() != 0)) {
            com.yunke.home.ui.videobank.play.VideoPlayFragment v0_5 = new com.yunke.home.ui.videobank.play.VideoPlayFragment();
            android.os.Bundle v1_1 = new android.os.Bundle();
            java.io.File v2_1 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), p7.getTargetUrl()));
            if (!w.b.a(v2_1)) {
                v1_1.putString("uri", p7.getTargetUrl());
            } else {
                v1_1.putString("uri", v2_1.getAbsolutePath());
            }
            v0_5.setArguments(v1_1);
            v0_5.show(this.getChildFragmentManager(), "VideoPlayFragment");
            return;
        } else {
            androidx.fragment.app.FragmentManager v6_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v6_2, "音频链接无效");
            return;
        }
    }

    public final void d0()
    {
        String v0_2 = this.U().g();
        StringBuilder v1_5 = new java.util.ArrayList();
        String v0_5 = v0_2.iterator();
        while (v0_5.hasNext()) {
            String v2_5 = v0_5.next();
            if (((com.yunke.home.model.response.TTSLibrary) v2_5).isSelected()) {
                v1_5.add(v2_5);
            }
        }
        String v2_2;
        String v0_1 = v1_5.size();
        if (v0_1 != this.U().getItemCount()) {
            v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        if ((v2_2 == null) || (this.U().getItemCount() <= 0)) {
            String v4_2 = "全选";
        } else {
            v4_2 = "取消全选";
        }
        ((com.yunke.home.databinding.FragmentTtsDetailBinding) this.getVb()).btnSelectAll.setText(v4_2);
        ((com.yunke.home.databinding.FragmentTtsDetailBinding) this.getVb()).btnSelectAll.setSelected(v2_2);
        if (!v1_5.isEmpty()) {
            StringBuilder v1_4 = ((com.yunke.home.databinding.FragmentTtsDetailBinding) this.getVb()).btnDownload;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "btnDownload");
            x.c.r(v1_4);
            androidx.appcompat.widget.AppCompatTextView v5_3 = ((com.yunke.home.databinding.FragmentTtsDetailBinding) this.getVb()).btnDownload;
            StringBuilder v1_7 = new StringBuilder();
            v1_7.append("下载(");
            v1_7.append(v0_1);
            v1_7.append(")");
            v5_3.setText(v1_7.toString());
            return;
        } else {
            androidx.appcompat.widget.AppCompatTextView v5_6 = ((com.yunke.home.databinding.FragmentTtsDetailBinding) this.getVb()).btnDownload;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "btnDownload");
            x.c.e(v5_6);
            return;
        }
    }

    public void onCreate(android.os.Bundle p3)
    {
        androidx.transition.Transition v3_1;
        super.onCreate(p3);
        androidx.transition.Transition v3_3 = this.getArguments();
        int v0_1 = 0;
        if (v3_3 == null) {
            v3_1 = 0;
        } else {
            v3_1 = v3_3.getString("package_id");
        }
        String v1_0 = "";
        if (v3_1 == null) {
            v3_1 = "";
        }
        this.e = v3_1;
        androidx.transition.Transition v3_2 = this.getArguments();
        if (v3_2 != null) {
            v0_1 = v3_2.getString("package_name");
        }
        if (v0_1 != 0) {
            v1_0 = v0_1;
        }
        this.f = v1_0;
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.a0();
        this.b0();
        this.c();
        return;
    }
}
