package com.yunke.home.ui.timbre;
public final class TrialListeningActivity$startPlayback$1$1 implements androidx.media3.common.Player$Listener {
    public final synthetic com.yunke.home.ui.timbre.TrialListeningActivity a;

    public TrialListeningActivity$startPlayback$1$1(com.yunke.home.ui.timbre.TrialListeningActivity p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(boolean p0, com.yunke.home.ui.timbre.TrialListeningActivity p1)
    {
        com.yunke.home.ui.timbre.TrialListeningActivity$startPlayback$1$1.d(p0, p1);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.timbre.TrialListeningActivity p0)
    {
        com.yunke.home.ui.timbre.TrialListeningActivity$startPlayback$1$1.f(p0);
        return;
    }

    public static synthetic void c(com.yunke.home.ui.timbre.TrialListeningActivity p0)
    {
        com.yunke.home.ui.timbre.TrialListeningActivity$startPlayback$1$1.e(p0);
        return;
    }

    public static final void d(boolean p1, com.yunke.home.ui.timbre.TrialListeningActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p1 == null) {
            com.yunke.home.ui.timbre.TrialListeningActivity.u(p2).vbRecord.t();
            return;
        } else {
            com.yunke.home.ui.timbre.TrialListeningActivity.u(p2).ibStart.setImageDrawable(androidx.core.content.ContextCompat.getDrawable(p2, com.yunke.home.R$drawable.ic_record_listening_stop));
            com.yunke.home.ui.timbre.TrialListeningActivity.v(p2);
            com.yunke.home.ui.timbre.TrialListeningActivity.u(p2).vbRecord.s();
            com.yunke.home.ui.timbre.TrialListeningActivity.u(p2).vbRecord.k(com.yunke.home.ui.timbre.TrialListeningActivity.s(p2));
            return;
        }
    }

    public static final void e(com.yunke.home.ui.timbre.TrialListeningActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.timbre.TrialListeningActivity.w(p1);
        return;
    }

    public static final void f(com.yunke.home.ui.timbre.TrialListeningActivity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.home.ui.timbre.TrialListeningActivity.w(p3);
        String v1_1 = p3.getString(com.yunke.home.R$string.trail_listening_error);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getString(...)");
        com.android.lib.base.utils.l.a.d(p3, v1_1);
        return;
    }

    public void onIsPlayingChanged(boolean p2)
    {
        com.yunke.home.ui.timbre.TrialListeningActivity v1_1 = this.a;
        v1_1.runOnUiThread(new com.yunke.home.ui.timbre.p0(p2, v1_1));
        return;
    }

    public void onPlaybackStateChanged(int p2)
    {
        if (p2 == 4) {
            com.yunke.home.ui.timbre.TrialListeningActivity v1_1 = this.a;
            v1_1.runOnUiThread(new com.yunke.home.ui.timbre.o0(v1_1));
        }
        return;
    }

    public void onPlayerError(androidx.media3.common.PlaybackException p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "error");
        com.yunke.home.ui.timbre.TrialListeningActivity v1_1 = this.a;
        v1_1.runOnUiThread(new com.yunke.home.ui.timbre.q0(v1_1));
        return;
    }
}
