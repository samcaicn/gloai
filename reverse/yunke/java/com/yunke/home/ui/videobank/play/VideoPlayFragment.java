package com.yunke.home.ui.videobank.play;
public final class VideoPlayFragment extends androidx.appcompat.app.AppCompatDialogFragment {
    public static final com.yunke.home.ui.videobank.play.VideoPlayFragment$Companion Companion;
    public com.yunke.home.databinding.FragmentVideoPlayBinding a;
    public androidx.media3.exoplayer.ExoPlayer b;

    static VideoPlayFragment()
    {
        com.yunke.home.ui.videobank.play.VideoPlayFragment.Companion = new com.yunke.home.ui.videobank.play.VideoPlayFragment$Companion(0);
        return;
    }

    public VideoPlayFragment()
    {
        return;
    }

    public static synthetic void w(com.yunke.home.ui.videobank.play.VideoPlayFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.videobank.play.VideoPlayFragment.x(p0, p1);
        return;
    }

    public static final void x(com.yunke.home.ui.videobank.play.VideoPlayFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.dismiss();
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setStyle(1, com.yunke.home.R$style.FullScreenBlackDialog);
        return;
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p1)
    {
        this = super.onCreateDialog(p1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(this, "onCreateDialog(...)");
        this.setCanceledOnTouchOutside(0);
        return this;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        String v1_1 = com.yunke.home.databinding.FragmentVideoPlayBinding.inflate(p1, p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "inflate(...)");
        this.a = v1_1;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = v1_1.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getRoot(...)");
        return v0_1;
    }

    public void onDestroyView()
    {
        androidx.media3.exoplayer.ExoPlayer v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.playerView.setPlayer(0);
        androidx.media3.exoplayer.ExoPlayer v0_3 = this.b;
        if (v0_3 != null) {
            v0_3.release();
        }
        this.b = 0;
        super.onDestroyView();
        return;
    }

    public void onPause()
    {
        super.onPause();
        androidx.media3.exoplayer.ExoPlayer v0_1 = this.b;
        if (v0_1 != null) {
            v0_1.pause();
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        com.gyf.immersionbar.i v0_3 = this.getDialog();
        if (v0_3 != null) {
            com.gyf.immersionbar.i v0_8 = v0_3.getWindow();
            if (v0_8 != null) {
                v0_8.setLayout(-1, -1);
            }
        }
        com.gyf.immersionbar.i v0_0 = this.getDialog();
        if (v0_0 != null) {
            com.gyf.immersionbar.i v0_1 = v0_0.getWindow();
            if (v0_1 != null) {
                v0_1.setFlags(1024, 1024);
            }
        }
        com.gyf.immersionbar.i.n0(this).f0(1, 1045220557).i0().h0().o(1).E();
        androidx.media3.exoplayer.ExoPlayer v3_1 = this.b;
        if (v3_1 != null) {
            v3_1.play();
        }
        return;
    }

    public void onViewCreated(android.view.View p4, android.os.Bundle p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        super.onViewCreated(p4, p5);
        android.widget.ImageView v4_2 = this.getArguments();
        y2.a v5_1 = 0;
        if (v4_2 != null) {
            android.widget.ImageView v4_8 = v4_2.getString("uri");
            if (v4_8 != null) {
                androidx.media3.exoplayer.ExoPlayer v0_3 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.requireContext()).build();
                v0_3.addListener(new com.yunke.home.ui.videobank.play.VideoPlayFragment$onViewCreated$1$1(this));
                this.b = v0_3;
                androidx.media3.exoplayer.ExoPlayer v0_4 = this.a;
                if (v0_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_4 = 0;
                }
                android.widget.ImageView v4_1;
                v0_4.playerView.setPlayer(this.b);
                if (!com.yunke.base.utils.u.a.a(v4_8)) {
                    v4_1 = android.net.Uri.fromFile(new java.io.File(v4_8));
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
                } else {
                    v4_1 = android.net.Uri.parse(v4_8);
                }
                android.widget.ImageView v4_3 = androidx.media3.common.MediaItem.fromUri(v4_1);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "fromUri(...)");
                androidx.media3.exoplayer.ExoPlayer v0_11 = this.b;
                if (v0_11 != null) {
                    v0_11.setMediaItem(v4_3);
                }
                android.widget.ImageView v4_4 = this.b;
                if (v4_4 != null) {
                    v4_4.prepare();
                }
                android.widget.ImageView v4_5 = this.a;
                if (v4_5 != null) {
                    v5_1 = v4_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v5_1.ivClose.setOnClickListener(new y2.a(this));
                return;
            }
        }
        com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
        return;
    }
}
