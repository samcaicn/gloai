package com.yunke.home.ui.videobank.play;
public final class VideoPlayFragment$onViewCreated$1$1 implements androidx.media3.common.Player$Listener {
    public final synthetic com.yunke.home.ui.videobank.play.VideoPlayFragment a;

    public VideoPlayFragment$onViewCreated$1$1(com.yunke.home.ui.videobank.play.VideoPlayFragment p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(com.yunke.home.ui.videobank.play.VideoPlayFragment p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.videobank.play.VideoPlayFragment$onViewCreated$1$1.b(p0, p1, p2);
        return;
    }

    public static final void b(com.yunke.home.ui.videobank.play.VideoPlayFragment p1, android.content.DialogInterface p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p2.dismiss();
        com.android.lib.base.fragment.tools.b.c(p1, 0, 1, 0);
        return;
    }

    public void onPlayerError(androidx.media3.common.PlaybackException p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "error");
        new android.app.AlertDialog$Builder(this.a.requireContext()).setMessage("无法播放此音视频").setPositiveButton("确定", new y2.b(this.a)).setCancelable(0).show();
        return;
    }
}
