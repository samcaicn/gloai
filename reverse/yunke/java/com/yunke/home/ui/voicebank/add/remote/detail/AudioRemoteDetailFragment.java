package com.yunke.home.ui.voicebank.add.remote.detail;
public final class AudioRemoteDetailFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment$Companion Companion;
    public java.util.List a;
    public final kotlin.c b;
    public final kotlin.c c;

    static AudioRemoteDetailFragment()
    {
        com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment.Companion = new com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment$Companion(0);
        return;
    }

    public AudioRemoteDetailFragment()
    {
        this.a = new java.util.ArrayList();
        this.b = kotlin.d.a(new com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment$adapter$2(this));
        this.c = kotlin.d.a(new com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment$audioPlayer$2(this));
        return;
    }

    public static final synthetic com.yunke.home.ui.voicebank.player.SimpleAudioPlayer A(com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment p0)
    {
        return p0.D();
    }

    public static final synthetic java.util.List B(com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment p0)
    {
        return p0.a;
    }

    private final com.yunke.home.ui.voicebank.player.SimpleAudioPlayer D()
    {
        return ((com.yunke.home.ui.voicebank.player.SimpleAudioPlayer) this.c.getValue());
    }

    private final void E()
    {
        androidx.recyclerview.widget.RecyclerView v0_0 = this.getArguments();
        if (v0_0 != null) {
            androidx.recyclerview.widget.RecyclerView v0_9 = androidx.core.os.BundleCompat.getParcelableArrayList(v0_0, "data", com.yunke.home.model.response.AudioLibrary);
            if (v0_9 != null) {
                int v4_0 = v0_9.size();
                String v5_0 = 0;
                while (v5_0 < v4_0) {
                    java.util.List v6_0 = v0_9.get(v5_0);
                    v5_0++;
                    com.yunke.home.model.response.AudioLibrary v8_1 = ((com.yunke.home.model.response.AudioLibrary) v6_0);
                    java.util.List v6_1 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v8_1);
                    v6_1.add(new com.yunke.home.model.vo.AudioVO(v8_1, 0, 0, 6, 0));
                }
                androidx.recyclerview.widget.RecyclerView v0_2;
                androidx.recyclerview.widget.RecyclerView v0_1 = this.getArguments();
                if (v0_1 == null) {
                    v0_2 = 0;
                } else {
                    v0_2 = v0_1.getString("group", "");
                }
                if (v0_2 != null) {
                    ((com.yunke.home.databinding.FragmentShowVoiceDetailBinding) this.getVb()).titleBar.H(v0_2);
                    ((com.yunke.home.databinding.FragmentShowVoiceDetailBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment$a(this));
                    androidx.recyclerview.widget.RecyclerView v0_8 = ((com.yunke.home.databinding.FragmentShowVoiceDetailBinding) this.getVb()).baseListLayout;
                    v0_8.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
                    int v2_2 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
                    v0_8.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_2, 5)));
                    v0_8.setAdapter(this.C());
                    return;
                } else {
                    com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
                    return;
                }
            }
        }
        com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
        return;
    }

    public static final synthetic com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter z(com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment p0)
    {
        return p0.C();
    }

    public final com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter C()
    {
        return ((com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter) this.b.getValue());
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
        this.E();
        return;
    }
}
