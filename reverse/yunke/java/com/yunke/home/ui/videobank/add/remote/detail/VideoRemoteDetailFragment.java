package com.yunke.home.ui.videobank.add.remote.detail;
public final class VideoRemoteDetailFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.videobank.add.remote.detail.VideoRemoteDetailFragment$Companion Companion;

    static VideoRemoteDetailFragment()
    {
        com.yunke.home.ui.videobank.add.remote.detail.VideoRemoteDetailFragment.Companion = new com.yunke.home.ui.videobank.add.remote.detail.VideoRemoteDetailFragment$Companion(0);
        return;
    }

    public VideoRemoteDetailFragment()
    {
        return;
    }

    private final void z()
    {
        java.util.ArrayList v0_0 = this.getArguments();
        if (v0_0 != null) {
            java.util.ArrayList v0_1 = androidx.core.os.BundleCompat.getParcelableArrayList(v0_0, "data", com.yunke.home.model.response.VideoLibrary);
            if (v0_1 != null) {
                int v4_1;
                int v4_0 = this.getArguments();
                if (v4_0 == 0) {
                    v4_1 = 0;
                } else {
                    v4_1 = v4_0.getString("group", "");
                }
                if (v4_1 != 0) {
                    ((com.yunke.home.databinding.FragmentShowVoiceDetailBinding) this.getVb()).titleBar.H(v4_1);
                    ((com.yunke.home.databinding.FragmentShowVoiceDetailBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.videobank.add.remote.detail.VideoRemoteDetailFragment$a(this));
                    androidx.recyclerview.widget.RecyclerView v1_9 = ((com.yunke.home.databinding.FragmentShowVoiceDetailBinding) this.getVb()).baseListLayout;
                    v1_9.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
                    int v4_3 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "requireContext(...)");
                    v1_9.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v4_3, 5)));
                    v1_9.setAdapter(new com.yunke.home.ui.videobank.add.remote.detail.VideoRemoteDetailAdapter(v0_1, new com.yunke.home.ui.videobank.add.remote.detail.VideoRemoteDetailFragment$setupViews$2$1(v0_1, this)));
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
        this.z();
        return;
    }
}
