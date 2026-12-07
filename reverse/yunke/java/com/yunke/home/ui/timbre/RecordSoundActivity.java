package com.yunke.home.ui.timbre;
public final class RecordSoundActivity extends com.android.lib.base.activity.BaseUIActivity {
    public static final com.yunke.home.ui.timbre.RecordSoundActivity$Companion Companion;
    public java.io.File b;
    public String c;
    public android.media.MediaPlayer d;
    public final kotlin.c e;
    public android.app.ProgressDialog f;

    static RecordSoundActivity()
    {
        com.yunke.home.ui.timbre.RecordSoundActivity.Companion = new com.yunke.home.ui.timbre.RecordSoundActivity$Companion(0);
        return;
    }

    public RecordSoundActivity()
    {
        this.e = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.timbre.RecordSoundViewModel), new com.yunke.home.ui.timbre.RecordSoundActivity$special$$inlined$viewModels$default$2(this), new com.yunke.home.ui.timbre.RecordSoundActivity$special$$inlined$viewModels$default$1(this), new com.yunke.home.ui.timbre.RecordSoundActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static final synthetic void A(com.yunke.home.ui.timbre.RecordSoundActivity p0, com.luck.picture.lib.entity.LocalMedia p1)
    {
        p0.I(p1);
        return;
    }

    public static final synthetic void B(com.yunke.home.ui.timbre.RecordSoundActivity p0)
    {
        p0.Q();
        return;
    }

    public static final synthetic void C(com.yunke.home.ui.timbre.RecordSoundActivity p0, java.io.File p1)
    {
        p0.b = p1;
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.timbre.RecordSoundActivity p0, String p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.timbre.RecordSoundActivity p0, android.app.ProgressDialog p1)
    {
        p0.f = p1;
        return;
    }

    public static final void K(com.yunke.home.ui.timbre.RecordSoundActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.W();
        return;
    }

    public static final void L(com.yunke.home.ui.timbre.RecordSoundActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.S();
        return;
    }

    public static final void M(com.yunke.home.ui.timbre.RecordSoundActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.R();
        return;
    }

    private final void O()
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        return;
    }

    public static final boolean Y(com.yunke.home.ui.timbre.RecordSoundActivity p0, android.media.MediaPlayer p1, int p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.runOnUiThread(new com.yunke.home.ui.timbre.v(p0));
        return 1;
    }

    public static final void Z(com.yunke.home.ui.timbre.RecordSoundActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.U();
        return;
    }

    public static final void a0(com.yunke.home.ui.timbre.RecordSoundActivity p0, android.media.MediaPlayer p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.runOnUiThread(new com.yunke.home.ui.timbre.w(p0));
        return;
    }

    public static final void b0(com.yunke.home.ui.timbre.RecordSoundActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.U();
        return;
    }

    public static synthetic void o(com.yunke.home.ui.timbre.RecordSoundActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.timbre.RecordSoundActivity.L(p0, p1);
        return;
    }

    public static synthetic void p(com.yunke.home.ui.timbre.RecordSoundActivity p0)
    {
        com.yunke.home.ui.timbre.RecordSoundActivity.b0(p0);
        return;
    }

    public static synthetic void q(com.yunke.home.ui.timbre.RecordSoundActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.timbre.RecordSoundActivity.K(p0, p1);
        return;
    }

    public static synthetic boolean r(com.yunke.home.ui.timbre.RecordSoundActivity p0, android.media.MediaPlayer p1, int p2, int p3)
    {
        return com.yunke.home.ui.timbre.RecordSoundActivity.Y(p0, p1, p2, p3);
    }

    public static synthetic void s(com.yunke.home.ui.timbre.RecordSoundActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.timbre.RecordSoundActivity.M(p0, p1);
        return;
    }

    public static synthetic void t(com.yunke.home.ui.timbre.RecordSoundActivity p0, android.media.MediaPlayer p1)
    {
        com.yunke.home.ui.timbre.RecordSoundActivity.a0(p0, p1);
        return;
    }

    public static synthetic void u(com.yunke.home.ui.timbre.RecordSoundActivity p0)
    {
        com.yunke.home.ui.timbre.RecordSoundActivity.Z(p0);
        return;
    }

    public static final synthetic Object v(com.yunke.home.ui.timbre.RecordSoundActivity p0, java.io.File p1, kotlin.coroutines.c p2)
    {
        return p0.F(p1, p2);
    }

    public static final synthetic void w(com.yunke.home.ui.timbre.RecordSoundActivity p0, String p1, java.io.File p2)
    {
        p0.G(p1, p2);
        return;
    }

    public static final synthetic java.io.File x(com.yunke.home.ui.timbre.RecordSoundActivity p0)
    {
        return p0.b;
    }

    public static final synthetic String y(com.yunke.home.ui.timbre.RecordSoundActivity p0)
    {
        return p0.c;
    }

    public static final synthetic android.app.ProgressDialog z(com.yunke.home.ui.timbre.RecordSoundActivity p0)
    {
        return p0.f;
    }

    public final Object F(java.io.File p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.ui.timbre.RecordSoundActivity$copyFileToCache$2(p4, this, 0), p5);
    }

    public final void G(String p7, java.io.File p8)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), kotlinx.coroutines.x0.b(), 0, new com.yunke.home.ui.timbre.RecordSoundActivity$deleteTempFilesAfterSubmit$1(p7, p8, 0), 2, 0);
        return;
    }

    public final com.yunke.home.ui.timbre.RecordSoundViewModel H()
    {
        return ((com.yunke.home.ui.timbre.RecordSoundViewModel) this.e.getValue());
    }

    public final void I(com.luck.picture.lib.entity.LocalMedia p9)
    {
        String v0_0 = p9.getRealPath();
        if (v0_0 == null) {
            v0_0 = p9.getPath();
        }
        if ((v0_0 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_0))) {
            androidx.lifecycle.LifecycleCoroutineScope v2_0 = p9.getDuration();
            if (v2_0 >= 1000) {
                v2_0 /= ((long) 1000);
            }
            if ((v2_0 >= 10) && (v2_0 <= 60)) {
                kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.timbre.RecordSoundActivity$handlePictureSelectorAudio$1(this, v0_0, 0), 3, 0);
                return;
            } else {
                String v0_2 = this.getString(com.yunke.home.R$string.upload_audio_duration_limit, new Object[] {Integer.valueOf(10), Integer.valueOf(60)}));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getString(...)");
                com.android.lib.base.utils.l.a.d(this, v0_2);
                return;
            }
        } else {
            String v0_4 = this.getString(com.yunke.home.R$string.upload_audio_read_fail);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "getString(...)");
            com.android.lib.base.utils.l.a.d(this, v0_4);
            return;
        }
    }

    public final void J()
    {
        ((com.yunke.home.databinding.ActivityRecordSoundBinding) this.n()).tvRecord.setOnClickListener(new com.yunke.home.ui.timbre.q(this));
        ((com.yunke.home.databinding.ActivityRecordSoundBinding) this.n()).tvUploadFile.setOnClickListener(new com.yunke.home.ui.timbre.r(this));
        ((com.yunke.home.databinding.ActivityRecordSoundBinding) this.n()).tvListener.setOnClickListener(new com.yunke.home.ui.timbre.s(this));
        ((com.yunke.home.databinding.ActivityRecordSoundBinding) this.n()).titleBar.t(new com.yunke.home.ui.timbre.RecordSoundActivity$a(this));
        return;
    }

    public final void N()
    {
        int v2_1 = this.getApplication();
        if (v2_1 == 0) {
            v2_1 = 0;
        }
        if (v2_1 != 0) {
            q3.a.c().e(v2_1, 0);
        }
        return;
    }

    public final void P()
    {
        this.H().c().observe(this, new com.yunke.home.ui.timbre.RecordSoundActivity$c(new com.yunke.home.ui.timbre.RecordSoundActivity$observeSubmitState$1(this)));
        return;
    }

    public final void Q()
    {
        String v0_0 = this.c;
        String v1_0 = 0;
        if (v0_0 == null) {
            String v0_1 = this.b;
            if (v0_1 != null) {
                if (!v0_1.exists()) {
                    v0_1 = 0;
                }
                if (v0_1 != null) {
                    v1_0 = v0_1.getAbsolutePath();
                }
            }
        } else {
            if (!new java.io.File(v0_0).exists()) {
                v0_0 = 0;
            }
            if (v0_0 != null) {
                v1_0 = v0_0;
            }
        }
        if ((v1_0 != null) && (!kotlin.text.StringsKt__StringsKt.W(v1_0))) {
            this.H().d(v1_0, this.getIntent().getStringExtra("extra_speak_info_id"));
            return;
        } else {
            String v1_2 = this.getString(com.yunke.home.R$string.submit_please_select_or_record);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getString(...)");
            com.android.lib.base.utils.l.a.d(this, v1_2);
            return;
        }
    }

    public final void R()
    {
        com.android.lib.base.utils.l v0_0 = this.d;
        if ((v0_0 == null) || (v0_0.isPlaying() != 1)) {
            com.android.lib.base.utils.l v0_5 = this.c;
            String v1_0 = 0;
            if (v0_5 == null) {
                com.android.lib.base.utils.l v0_2 = this.b;
                if ((v0_2 != null) && (v0_2.exists())) {
                    v1_0 = v0_2;
                }
            } else {
                String v2_0 = new java.io.File(v0_5);
                if (!v2_0.exists()) {
                    v2_0 = 0;
                }
                if (v2_0 != null) {
                    v1_0 = v2_0;
                }
            }
            if (v1_0 != null) {
                this.X(v1_0);
                return;
            } else {
                String v1_2 = this.getString(com.yunke.home.R$string.record_first_to_listen);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getString(...)");
                com.android.lib.base.utils.l.a.d(this, v1_2);
                return;
            }
        } else {
            this.c0();
            return;
        }
    }

    public final void S()
    {
        j1.f.b(this).e(k1.d.b()).h(1).c(0).a(0).k(10).j(60).g(l2.a.g()).forResult(new com.yunke.home.ui.timbre.RecordSoundActivity$b(this));
        return;
    }

    public final void T()
    {
        try {
            int v0_0 = this.d;
        } catch (Exception) {
            this.d = 0;
            return;
        }
        if (v0_0 == 0) {
            this.d = 0;
            return;
        } else {
            if (v0_0.isPlaying()) {
                v0_0.stop();
            }
            v0_0.release();
            this.d = 0;
            return;
        }
    }

    public final void U()
    {
        ((com.yunke.home.databinding.ActivityRecordSoundBinding) this.n()).tvListener.setText(this.getString(com.yunke.home.R$string.trial_listening));
        ((com.yunke.home.databinding.ActivityRecordSoundBinding) this.n()).tvListener.setCompoundDrawablesWithIntrinsicBounds(0, androidx.core.content.ContextCompat.getDrawable(this, com.yunke.home.R$drawable.ic_record_listening_start), 0, 0);
        return;
    }

    public final void V()
    {
        ((com.yunke.home.databinding.ActivityRecordSoundBinding) this.n()).tvListener.setText(this.getString(com.yunke.home.R$string.stop_trial_listening));
        ((com.yunke.home.databinding.ActivityRecordSoundBinding) this.n()).tvListener.setCompoundDrawablesWithIntrinsicBounds(0, androidx.core.content.ContextCompat.getDrawable(this, com.yunke.home.R$drawable.ic_record_listening_stop), 0, 0);
        return;
    }

    public final void W()
    {
        this.c0();
        new y1.a$a(this).n(1).d(new com.yunke.home.ui.dialog.RecordBottomDialog(this, new com.yunke.home.ui.timbre.RecordSoundActivity$showRecordDialog$dialog$1(this))).J();
        return;
    }

    public final void X(java.io.File p5)
    {
        this.T();
        android.media.MediaPlayer v0_1 = new android.media.MediaPlayer();
        v0_1.setOnCompletionListener(new com.yunke.home.ui.timbre.t(this));
        v0_1.setOnErrorListener(new com.yunke.home.ui.timbre.u(this));
        try {
            v0_1.setDataSource(p5.getAbsolutePath());
            v0_1.prepare();
            v0_1.start();
            this.V();
        } catch (com.android.lib.base.utils.l v5_2) {
            this.U();
            String v2_1 = new Object[0];
            timber.log.Timber.a.t(v5_2, "startTrialListen", v2_1);
            String v1_2 = this.getString(com.yunke.home.R$string.trail_listening_error);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getString(...)");
            com.android.lib.base.utils.l.a.d(this, v1_2);
        }
        this.d = v0_1;
        return;
    }

    public final void c0()
    {
        this.T();
        this.U();
        return;
    }

    public void onDestroy()
    {
        this.T();
        int v0_0 = this.f;
        if (v0_0 != 0) {
            v0_0.dismiss();
        }
        this.f = 0;
        super.onDestroy();
        return;
    }

    public void setupViews(android.os.Bundle p1)
    {
        this.O();
        this.N();
        this.J();
        this.P();
        return;
    }
}
