package com.yunke.home.ui.ttsbank.remote;
public final class RemoteTTSTabFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public String e;
    public boolean f;
    public final kotlin.c g;

    public RemoteTTSTabFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_6 = kotlin.d.b(v1, new com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel), new com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment$special$$inlined$viewModels$default$3(v0_6), new com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment$special$$inlined$viewModels$default$4(0, v0_6), new com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment$special$$inlined$viewModels$default$5(this, v0_6));
        this.g = kotlin.d.b(v1, new com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment$adapter$2(this));
        return;
    }

    public static synthetic void J(com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment.S(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment.R(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.ttsbank.remote.TTSPackageAdapter L(com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment p0)
    {
        return p0.N();
    }

    private final void M()
    {
        this.f = 0;
        this.e = 0;
        ((com.yunke.home.databinding.FragmentRemoteTtsTabBinding) this.getVb()).etSearch.setText("");
        this.C();
        return;
    }

    private final void P()
    {
        String v0_1 = kotlin.text.StringsKt__StringsKt.T0(((com.yunke.home.databinding.FragmentRemoteTtsTabBinding) this.getVb()).etSearch.getText().toString()).toString();
        if (v0_1.length() <= 0) {
            this.M();
            return;
        } else {
            this.f = 1;
            this.e = v0_1;
            this.O().d(1, 50, v0_1);
            return;
        }
    }

    private final void Q()
    {
        ((com.yunke.home.databinding.FragmentRemoteTtsTabBinding) this.getVb()).titleBar.H(this.getString(com.yunke.home.R$string.text_live_tts_library));
        ((com.yunke.home.databinding.FragmentRemoteTtsTabBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment$c(this));
        ((com.yunke.home.databinding.FragmentRemoteTtsTabBinding) this.getVb()).etSearch.setHint("搜索TTS语音包");
        androidx.recyclerview.widget.RecyclerView v0_9 = ((com.yunke.home.databinding.FragmentRemoteTtsTabBinding) this.getVb()).etSearch;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "etSearch");
        v0_9.addTextChangedListener(new com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment$b(this));
        ((com.yunke.home.databinding.FragmentRemoteTtsTabBinding) this.getVb()).ivClear.setOnClickListener(new com.yunke.home.ui.ttsbank.remote.a(this));
        ((com.yunke.home.databinding.FragmentRemoteTtsTabBinding) this.getVb()).btnSearch.setOnClickListener(new com.yunke.home.ui.ttsbank.remote.b(this));
        androidx.recyclerview.widget.RecyclerView v0_19 = ((com.yunke.home.databinding.FragmentRemoteTtsTabBinding) this.getVb()).baseListLayout;
        v0_19.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v0_19.setItemAnimator(0);
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_19.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 15)));
        return;
    }

    public static final void R(com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        ((com.yunke.home.databinding.FragmentRemoteTtsTabBinding) p1.getVb()).etSearch.setText("");
        p1.M();
        return;
    }

    public static final void S(com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.P();
        return;
    }

    private final void T()
    {
        androidx.lifecycle.LiveData v0_1 = this.O().e();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment$a v3_1 = new com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment$a;
        v3_1(new com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public void C()
    {
        super.C();
        if (this.f) {
            com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel v0_3 = this.e;
            if ((v0_3 != null) && (v0_3.length() != 0)) {
                this.O().d(1, 50, this.e);
                return;
            }
        }
        this.O().d(1, 50, 0);
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.ttsbank.remote.TTSPackageAdapter v1 = this.N();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentRemoteTtsTabBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final com.yunke.home.ui.ttsbank.remote.TTSPackageAdapter N()
    {
        return ((com.yunke.home.ui.ttsbank.remote.TTSPackageAdapter) this.g.getValue());
    }

    public final com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel O()
    {
        return ((com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel) this.d.getValue());
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.Q();
        this.T();
        this.c();
        return;
    }
}
