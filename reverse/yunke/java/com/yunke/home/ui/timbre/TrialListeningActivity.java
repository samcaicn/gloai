package com.yunke.home.ui.timbre;
public final class TrialListeningActivity extends com.android.lib.base.activity.BaseUIActivity {
    public static final com.yunke.home.ui.timbre.TrialListeningActivity$Companion Companion;
    public androidx.media3.exoplayer.ExoPlayer b;
    public final android.os.Handler c;
    public Runnable d;
    public final int e;

    static TrialListeningActivity()
    {
        com.yunke.home.ui.timbre.TrialListeningActivity.Companion = new com.yunke.home.ui.timbre.TrialListeningActivity$Companion(0);
        return;
    }

    public TrialListeningActivity()
    {
        this.c = new android.os.Handler(android.os.Looper.getMainLooper());
        this.e = 34;
        return;
    }

    public static final void A(boolean p0, com.yunke.home.ui.timbre.TrialListeningActivity p1, int p2, com.yunke.api.home.model.SpeakInfo p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p0 != null) {
            String v2_1 = p1.getString(com.yunke.home.R$string.regenerate_remain_point_toast, new Object[] {Integer.valueOf(p2)}));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getString(...)");
            com.android.lib.base.utils.l.a.d(p1, v2_1);
            com.yunke.home.ui.timbre.RecordSoundActivity.Companion.start(p1, p3);
            p1.finish();
            return;
        } else {
            return;
        }
    }

    public static final void B(com.yunke.home.ui.timbre.TrialListeningActivity p1, String p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        boolean v3_1 = p1.b;
        if ((!v3_1) || (v3_1.isPlaying() != 1)) {
            p1.C(p2);
            return;
        } else {
            p1.E();
            return;
        }
    }

    public static synthetic void o(boolean p0, com.yunke.home.ui.timbre.TrialListeningActivity p1, int p2, com.yunke.api.home.model.SpeakInfo p3, android.view.View p4)
    {
        com.yunke.home.ui.timbre.TrialListeningActivity.A(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void p(com.yunke.home.ui.timbre.TrialListeningActivity p0, String p1, android.view.View p2)
    {
        com.yunke.home.ui.timbre.TrialListeningActivity.B(p0, p1, p2);
        return;
    }

    public static final synthetic String q(com.yunke.home.ui.timbre.TrialListeningActivity p0, long p1)
    {
        return p0.x(p1);
    }

    public static final synthetic androidx.media3.exoplayer.ExoPlayer r(com.yunke.home.ui.timbre.TrialListeningActivity p0)
    {
        return p0.b;
    }

    public static final synthetic int s(com.yunke.home.ui.timbre.TrialListeningActivity p0)
    {
        return p0.e;
    }

    public static final synthetic android.os.Handler t(com.yunke.home.ui.timbre.TrialListeningActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.databinding.ActivityTrialListeningBinding u(com.yunke.home.ui.timbre.TrialListeningActivity p0)
    {
        return ((com.yunke.home.databinding.ActivityTrialListeningBinding) p0.n());
    }

    public static final synthetic void v(com.yunke.home.ui.timbre.TrialListeningActivity p0)
    {
        p0.D();
        return;
    }

    public static final synthetic void w(com.yunke.home.ui.timbre.TrialListeningActivity p0)
    {
        p0.E();
        return;
    }

    private final void y()
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        return;
    }

    public final void C(String p3)
    {
        this.z();
        try {
            String v0_5 = new androidx.media3.exoplayer.ExoPlayer$Builder(this).build();
            v0_5.setMediaItem(androidx.media3.common.MediaItem.fromUri(p3));
            v0_5.addListener(new com.yunke.home.ui.timbre.TrialListeningActivity$startPlayback$1$1(this));
            v0_5.prepare();
            v0_5.play();
            this.b = v0_5;
            return;
        } catch (com.android.lib.base.utils.l v3_1) {
            timber.log.Timber.a.s(v3_1);
            String v0_4 = this.getString(com.yunke.home.R$string.trail_listening_error);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "getString(...)");
            com.android.lib.base.utils.l.a.d(this, v0_4);
            return;
        }
    }

    public final void D()
    {
        com.yunke.home.ui.timbre.TrialListeningActivity$b v0_1 = new com.yunke.home.ui.timbre.TrialListeningActivity$b(this);
        this.d = v0_1;
        android.os.Handler v1_1 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
        v1_1.post(v0_1);
        return;
    }

    public final void E()
    {
        android.widget.ImageButton v0_0 = this.d;
        if (v0_0 != null) {
            this.c.removeCallbacks(v0_0);
        }
        this.d = 0;
        this.z();
        ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).tvTime.setText("00:00");
        ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).vbRecord.t();
        ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).ibStart.setImageDrawable(androidx.core.content.ContextCompat.getDrawable(this, com.yunke.home.R$drawable.ic_record_listening_start));
        return;
    }

    public void onDestroy()
    {
        Runnable v0 = this.d;
        if (v0 != null) {
            this.c.removeCallbacks(v0);
        }
        this.z();
        super.onDestroy();
        return;
    }

    public void setupViews(android.os.Bundle p8)
    {
        this.y();
        android.widget.ImageButton v8_13 = ((com.yunke.api.home.model.SpeakInfo) this.getIntent().getParcelableExtra("extra_speak_info"));
        com.yunke.home.ui.timbre.n0 v0_3 = this.getIntent().getBooleanExtra("extra_is_my_timbre", 0);
        if (v8_13 != null) {
            com.yunke.home.ui.timbre.n0 v0_7;
            v8_13.getSpeakId();
            v8_13.getName();
            String v1_1 = v8_13.getDemoUrl();
            int v3 = v8_13.getAvailableTrainingTimes();
            ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).titleBar.H(this.getString(com.yunke.home.R$string.trial_listening));
            ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).titleBar.t(new com.yunke.home.ui.timbre.TrialListeningActivity$a(this));
            android.widget.TextView v4_6 = this.n();
            if (v0_3 == null) {
                v0_7 = 8;
            } else {
                v0_7 = 0;
            }
            com.yunke.home.ui.timbre.n0 v0_11;
            ((com.yunke.home.databinding.ActivityTrialListeningBinding) v4_6).tvRegenerate.setVisibility(v0_7);
            ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).tvRegenerate.setText(this.getString(com.yunke.home.R$string.regenerate_with_remain_count, new Object[] {Integer.valueOf(kotlin.ranges.a.d(v3, 0))})));
            if (v3 <= 0) {
                v0_11 = 0;
            } else {
                v0_11 = 1;
            }
            com.yunke.home.ui.timbre.m0 v6_3;
            ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).tvRegenerate.setEnabled(v0_11);
            android.widget.TextView v4_14 = this.n();
            if (v0_11 == null) {
                v6_3 = 1056964608;
            } else {
                v6_3 = 1065353216;
            }
            ((com.yunke.home.databinding.ActivityTrialListeningBinding) v4_14).tvRegenerate.setAlpha(v6_3);
            ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).tvRegenerate.setOnClickListener(new com.yunke.home.ui.timbre.m0(v0_11, this, v3, v8_13));
            if ((v1_1 != null) && (!kotlin.text.StringsKt__StringsKt.W(v1_1))) {
                ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).ibStart.setVisibility(0);
                ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).vbRecord.setVisibility(0);
                ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).ibStart.setImageDrawable(androidx.core.content.ContextCompat.getDrawable(this, com.yunke.home.R$drawable.ic_record_listening_start));
                ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).ibStart.setOnClickListener(new com.yunke.home.ui.timbre.n0(this, v1_1));
                return;
            } else {
                ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).ibStart.setVisibility(8);
                ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).vbRecord.setVisibility(8);
                ((com.yunke.home.databinding.ActivityTrialListeningBinding) this.n()).tvTime.setText("00:00");
                return;
            }
        } else {
            com.yunke.home.ui.timbre.n0 v0_5 = this.getString(com.android.lib.base.R$string.base_error_no_data);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "getString(...)");
            com.android.lib.base.utils.l.a.d(this, v0_5);
            this.finish();
            return;
        }
    }

    public final String x(long p3)
    {
        String v2_6 = ((int) (kotlin.ranges.a.e(p3, 0) / ((long) 1000)));
        String v2_4 = String.format(java.util.Locale.getDefault(), "%02d:%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf((v2_6 / 60)), Integer.valueOf((v2_6 % 60))}), 2));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "format(...)");
        return v2_4;
    }

    public final void z()
    {
        try {
            int v0_0 = this.b;
        } catch (Exception) {
            this.b = 0;
            return;
        }
        if (v0_0 == 0) {
            this.b = 0;
            return;
        } else {
            v0_0.release();
            this.b = 0;
            return;
        }
    }
}
