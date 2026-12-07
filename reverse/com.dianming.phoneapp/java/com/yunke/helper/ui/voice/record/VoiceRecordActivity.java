package com.yunke.helper.ui.voice.record;
public final class VoiceRecordActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.voice.record.VoiceRecordActivity$Companion j = None;
    public static final int k = 0;
    private static final int l = 55;
    private static final String m = "voice_record_tmp.3gp";
    private final androidx.compose.runtime.MutableState a;
    private final androidx.compose.runtime.MutableState b;
    private final androidx.compose.runtime.MutableState c;
    private final androidx.compose.runtime.MutableState d;
    private java.io.File e;
    private com.yunke.helper.utils.AudioRecorderHelper f;
    private final com.yunke.helper.utils.AudioPlayerHelper g;
    private long h;
    private kotlinx.coroutines.Job i;

    static VoiceRecordActivity()
    {
        com.yunke.helper.ui.voice.record.VoiceRecordActivity.j = new com.yunke.helper.ui.voice.record.VoiceRecordActivity$Companion(0);
        com.yunke.helper.ui.voice.record.VoiceRecordActivity.k = 8;
        return;
    }

    public VoiceRecordActivity()
    {
        this.a = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(com.yunke.helper.ui.voice.record.RecordState.a, 0, 2, 0);
        this.b = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("00:00", 0, 2, 0);
        this.c = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Float.valueOf(0), 0, 2, 0);
        this.d = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
        this.g = new com.yunke.helper.utils.AudioPlayerHelper();
        return;
    }

    public static final synthetic androidx.compose.runtime.MutableState J(com.yunke.helper.ui.voice.record.VoiceRecordActivity p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.compose.runtime.MutableState K(com.yunke.helper.ui.voice.record.VoiceRecordActivity p0)
    {
        return p0.c;
    }

    public static final synthetic long L(com.yunke.helper.ui.voice.record.VoiceRecordActivity p2)
    {
        return p2.h;
    }

    public static final synthetic java.io.File M(com.yunke.helper.ui.voice.record.VoiceRecordActivity p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.helper.utils.AudioRecorderHelper N(com.yunke.helper.ui.voice.record.VoiceRecordActivity p0)
    {
        return p0.f;
    }

    public static final synthetic androidx.compose.runtime.MutableState O(com.yunke.helper.ui.voice.record.VoiceRecordActivity p0)
    {
        return p0.a;
    }

    public static final synthetic kotlinx.coroutines.Job P(com.yunke.helper.ui.voice.record.VoiceRecordActivity p0)
    {
        return p0.i;
    }

    public static final synthetic androidx.compose.runtime.MutableState Q(com.yunke.helper.ui.voice.record.VoiceRecordActivity p0)
    {
        return p0.d;
    }

    public static final synthetic void R(com.yunke.helper.ui.voice.record.VoiceRecordActivity p0)
    {
        p0.Y();
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.voice.record.VoiceRecordActivity p0, kotlinx.coroutines.Job p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.voice.record.VoiceRecordActivity p0)
    {
        p0.a0();
        return;
    }

    public static final synthetic void U(com.yunke.helper.ui.voice.record.VoiceRecordActivity p0, String p1)
    {
        p0.c0(p1);
        return;
    }

    public static final synthetic void V(com.yunke.helper.ui.voice.record.VoiceRecordActivity p0)
    {
        p0.d0();
        return;
    }

    public static final synthetic void W(com.yunke.helper.ui.voice.record.VoiceRecordActivity p0)
    {
        p0.e0();
        return;
    }

    public static final synthetic void X(com.yunke.helper.ui.voice.record.VoiceRecordActivity p0)
    {
        p0.f0();
        return;
    }

    private final void Y()
    {
        this.g.t();
        this.d.setValue(Boolean.FALSE);
        this.c.setValue(Float.valueOf(0));
        this.b.setValue("00:00");
        androidx.compose.runtime.MutableState v0_2 = this.e;
        androidx.compose.runtime.MutableState v1_1 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
            v0_2 = 0;
        }
        if (v0_2.exists()) {
            androidx.compose.runtime.MutableState v0_5 = this.e;
            if (v0_5 != null) {
                v1_1 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
            }
            v1_1.delete();
        }
        this.a.setValue(com.yunke.helper.ui.voice.record.RecordState.a);
        return;
    }

    private final void Z()
    {
        com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.RECORD_AUDIO"})).s(new com.yunke.helper.ui.voice.record.VoiceRecordActivity$startRecordWithPermission$1(this));
        return;
    }

    private final void a0()
    {
        androidx.compose.runtime.MutableState v0_0 = this.e;
        String v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
            v0_0 = 0;
        }
        if (v0_0.exists()) {
            androidx.compose.runtime.MutableState v0_1 = this.e;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
                v0_1 = 0;
            }
            v0_1.delete();
        }
        androidx.compose.runtime.MutableState v0_2 = this.f;
        if (v0_2 != null) {
            v2 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recorder");
        }
        v2.f();
        this.h = System.currentTimeMillis();
        this.d.setValue(Boolean.TRUE);
        this.a.setValue(com.yunke.helper.ui.voice.record.RecordState.b);
        this.b0();
        return;
    }

    private final void b0()
    {
        kotlinx.coroutines.Job v0_0 = this.i;
        if (v0_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        this.i = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.helper.ui.voice.record.VoiceRecordActivity$startTicker$1(this, 0), 3, 0);
        return;
    }

    private final void c0(String p2)
    {
        android.widget.Toast.makeText(this, p2, 0).show();
        return;
    }

    private final void d0()
    {
        if (!this.g.j()) {
            androidx.compose.runtime.MutableState v0_7 = this.e;
            Boolean v1_0 = 0;
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
                v0_7 = 0;
            }
            if (v0_7.exists()) {
                androidx.compose.runtime.MutableState v0_2 = this.g;
                java.io.File v3 = this.e;
                if (v3 != null) {
                    v1_0 = v3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
                }
                v0_2.l(v1_0, new com.yunke.helper.ui.voice.record.VoiceRecordActivity$togglePlay$1(this));
                this.d.setValue(Boolean.TRUE);
            }
            return;
        } else {
            this.g.k();
            this.d.setValue(Boolean.FALSE);
            return;
        }
    }

    private final void e0()
    {
        int v0_6 = com.yunke.helper.ui.voice.record.VoiceRecordActivity$WhenMappings.a[((com.yunke.helper.ui.voice.record.RecordState) this.a.getValue()).ordinal()];
        if (v0_6 == 1) {
            int v0_1 = this.f;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recorder");
                v0_1 = 0;
            }
            com.yunke.helper.utils.AudioRecorderHelper.i(v0_1, 0, 1, 0);
            return;
        } else {
            if (v0_6 == 2) {
                this.Y();
                this.Z();
                return;
            } else {
                this.Z();
                return;
            }
        }
    }

    private final void f0()
    {
        this.a.setValue(com.yunke.helper.ui.voice.record.RecordState.d);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.helper.ui.voice.record.VoiceRecordActivity$upload$1(this, 0), 3, 0);
        return;
    }

    protected void initView()
    {
        return;
    }

    protected void onDestroy()
    {
        java.io.File v0_0 = this.f;
        java.io.File v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recorder");
            v0_0 = 0;
        }
        com.yunke.helper.utils.AudioRecorderHelper.i(v0_0, 0, 1, 0);
        this.g.t();
        java.io.File v0_1 = this.i;
        if (v0_1 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_1, 0, 1, 0);
        }
        this.i = 0;
        java.io.File v0_2 = this.e;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
            v0_2 = 0;
        }
        if (v0_2.exists()) {
            java.io.File v0_4 = this.e;
            if (v0_4 != null) {
                v1 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
            }
            v1.delete();
        }
        super.onDestroy();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v1_0 = 0;
        this.e = new java.io.File(this.getExternalFilesDir(0), "voice_record_tmp.3gp");
        androidx.compose.ui.platform.ComposeView v2_5 = this.e;
        if (v2_5 != null) {
            v1_0 = v2_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
        }
        int v0_1 = new com.yunke.helper.utils.AudioRecorderHelper(v1_0, 55);
        this.f = v0_1;
        v0_1.setOnRecordingListener(new com.yunke.helper.ui.voice.record.VoiceRecordActivity$setContentId$1(this));
        this.g.r(new com.yunke.helper.ui.voice.record.VoiceRecordActivity$setContentId$2(this));
        androidx.compose.ui.platform.ComposeView v2_3 = new androidx.compose.ui.platform.ComposeView(this, 0, 0, 6, 0);
        v2_3.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1214926245, 1, new com.yunke.helper.ui.voice.record.VoiceRecordActivity$setContentId$view$1$1(this)));
        this.setRootView(v2_3);
        return 0;
    }
}
