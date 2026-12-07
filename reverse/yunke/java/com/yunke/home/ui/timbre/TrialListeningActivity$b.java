package com.yunke.home.ui.timbre;
public final class TrialListeningActivity$b implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.timbre.TrialListeningActivity a;

    public TrialListeningActivity$b(com.yunke.home.ui.timbre.TrialListeningActivity p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        android.os.Handler v0_3 = com.yunke.home.ui.timbre.TrialListeningActivity.r(this.a);
        if (v0_3 != null) {
            long v1_1 = this.a;
            if (v0_3.isPlaying()) {
                com.yunke.home.ui.timbre.TrialListeningActivity.u(v1_1).tvTime.setText(com.yunke.home.ui.timbre.TrialListeningActivity.q(v1_1, kotlin.ranges.a.e(v0_3.getCurrentPosition(), 0)));
                com.yunke.home.ui.timbre.TrialListeningActivity.t(v1_1).postDelayed(this, 200);
            }
        }
        return;
    }
}
