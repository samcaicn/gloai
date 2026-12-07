package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class AddScriptLibraryVoiceActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.ActivityAddScriptLibraryVoiceBinding a;
    private com.yunke.helper.utils.AudioRecorderHelper b;
    private com.yunke.helper.utils.AudioPlayerHelper c;
    private java.io.File d;
    private boolean e;
    private long f;
    private String g;
    private kotlinx.coroutines.Job h;

    static AddScriptLibraryVoiceActivity()
    {
        return;
    }

    public AddScriptLibraryVoiceActivity()
    {
        this.g = "recorded_audio.3gp";
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAddScriptLibraryVoiceBinding J(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p0)
    {
        return p0.a;
    }

    public static final synthetic long K(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p2)
    {
        return p2.f;
    }

    public static final synthetic java.io.File L(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.utils.AudioRecorderHelper M(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p0)
    {
        return p0.b;
    }

    public static final synthetic void N(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p0)
    {
        p0.T();
        return;
    }

    public static final synthetic void O(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p0, boolean p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void P(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p0)
    {
        p0.X();
        return;
    }

    public static final synthetic void Q(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p0)
    {
        p0.Z();
        return;
    }

    private final void R(boolean p4)
    {
        String v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAddScriptLibraryVoiceBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.TextView v4_3;
        if (p4 == null) {
            v4_3 = 2131232057;
        } else {
            v4_3 = 2131232056;
        }
        v0_0.ivPlay.setImageResource(v4_3);
        android.widget.TextView v4_1 = this.a;
        if (v4_1 != null) {
            v1 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v0_2;
        if (!this.U()) {
            v0_2 = "点击试听";
        } else {
            v0_2 = "暂停录音";
        }
        v1.tvPlay.setText(v0_2);
        return;
    }

    static synthetic void S(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.R(p1);
        return;
    }

    private final void T()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAddScriptLibraryVoiceBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivRecording.setSelected((this.e ^ 1));
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v3_1;
        if (this.e) {
            v3_1 = "结束录音";
        } else {
            v3_1 = "点击录制";
        }
        v0_1.tvRecording.setText(v3_1);
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clRecording.setVisibility(0);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 != null) {
            v1 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvBtn.setSelected(0);
        return;
    }

    private final void X()
    {
        this.f = System.currentTimeMillis();
        this.h = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$startVolumeFlow$1(this, 0), 3, 0);
        return;
    }

    private final void Z()
    {
        kotlinx.coroutines.Job v0 = this.h;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
        }
        this.h = 0;
        return;
    }

    public final boolean U()
    {
        boolean v0_0 = this.c;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            v0_0 = 0;
        }
        return v0_0.j();
    }

    public final void V()
    {
        com.yunke.util.LogUtils v0_0 = this.c;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            v0_0 = 0;
        }
        v0_0.k();
        com.yunke.util.LogUtils v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.audioWaveView.g();
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.S(this, 0, 1, 0);
        com.yunke.util.LogUtils.a.c("暂停播放");
        return;
    }

    public final void W()
    {
        com.yunke.util.LogUtils v0_0 = this.d;
        java.io.File v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
            v0_0 = 0;
        }
        if (v0_0.exists()) {
            this.R(1);
            com.yunke.util.LogUtils v0_1 = this.a;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_1.audioWaveView.f();
            com.yunke.util.LogUtils v0_4 = this.c;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
                v0_4 = 0;
            }
            java.io.File v3 = this.d;
            if (v3 != null) {
                v2 = v3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
            }
            v0_4.l(v2, new com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$playRecordedAudio$1(this));
            com.yunke.util.LogUtils.a.c("开始播放录音");
            return;
        } else {
            com.yunke.util.LogUtils.a.c("录音文件不存在");
            return;
        }
    }

    public final void Y()
    {
        com.yunke.util.LogUtils v0_0 = this.c;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            v0_0 = 0;
        }
        v0_0.t();
        com.yunke.util.LogUtils v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.audioWaveView.g();
        com.yunke.util.LogUtils v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.audioWaveView.setVolumeLevel(0);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.S(this, 0, 1, 0);
        com.yunke.util.LogUtils.a.c("停止播放");
        return;
    }

    protected void initView()
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$3 v0_14;
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$3 v0_0 = this.getIntent();
        String v1 = 0;
        if (v0_0 == null) {
            v0_14 = 0;
        } else {
            v0_14 = v0_0.getStringExtra("fileName");
        }
        if (v0_14 == null) {
            v0_14 = "recorded_audio.3gp";
        }
        this.g = v0_14;
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$2 v3_1 = new StringBuilder();
        v3_1.append("---fileName--");
        v3_1.append(v0_14);
        com.yunke.util.LogUtils.a.c(v3_1.toString());
        this.d = new java.io.File(this.getExternalFilesDir(0), this.g);
        String v2_2 = this.d;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
            v2_2 = 0;
        }
        this.b = new com.yunke.helper.utils.AudioRecorderHelper(v2_2, 55);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$3 v0_13 = new com.yunke.helper.utils.AudioPlayerHelper();
        this.c = v0_13;
        v0_13.r(new com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$1(this));
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$3 v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.audioWaveView.setAnimationInterval(100);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$3 v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.audioWaveView.setBarColorRes(2131099735);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$3 v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.tvTime.setText("00:00");
        this.T();
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.S(this, 0, 1, 0);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$3 v0_22 = this.a;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.titleBar.D(new com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$2(this));
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$3 v0_24 = this.a;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.clRecording.setOnClickListener(this);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$3 v0_26 = this.a;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.clRest.setOnClickListener(this);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$3 v0_28 = this.a;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.clPlay.setOnClickListener(this);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$3 v0_30 = this.a;
        if (v0_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        v0_30.clDelete.setOnClickListener(this);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$3 v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvBtn.setOnClickListener(this);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$3 v0_3 = this.b;
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recorder");
        }
        v1.setOnRecordingListener(new com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$initView$3(this));
        return;
    }

    public void onClick(android.view.View p8)
    {
        kotlin.Pair[] v8_10;
        kotlin.Pair v0_0 = 0;
        if (p8 == null) {
            v8_10 = 0;
        } else {
            v8_10 = Integer.valueOf(p8.getId());
        }
        String v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        String v1_8 = v1_2.clRecording.getId();
        if ((v8_10 == null) || (v8_10.intValue() != v1_8)) {
            String v1_12 = this.a;
            if (v1_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_12 = 0;
            }
            String v1_14 = v1_12.clDelete.getId();
            if ((v8_10 == null) || (v8_10.intValue() != v1_14)) {
                String v1_15 = this.a;
                if (v1_15 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_15 = 0;
                }
                String v1_17 = v1_15.clRest.getId();
                if ((v8_10 == null) || (v8_10.intValue() != v1_17)) {
                    String v1_20 = this.a;
                    if (v1_20 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_20 = 0;
                    }
                    String v1_1 = v1_20.clPlay.getId();
                    if ((v8_10 == null) || (v8_10.intValue() != v1_1)) {
                        String v1_3 = this.a;
                        if (v1_3 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_3 = 0;
                        }
                        String v1_6 = v1_3.tvBtn.getId();
                        if ((v8_10 != null) && (v8_10.intValue() == v1_6)) {
                            kotlin.Pair[] v8_3 = this.a;
                            if (v8_3 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_3 = 0;
                            }
                            if (v8_3.tvBtn.isSelected()) {
                                kotlin.Pair[] v8_6 = this.d;
                                if (v8_6 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
                                    v8_6 = 0;
                                }
                                kotlin.Pair[] v8_8 = kotlin.TuplesKt.to("path", v8_6.getAbsolutePath());
                                String v1_9 = this.a;
                                if (v1_9 != null) {
                                    v0_0 = v1_9;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {v8_8, kotlin.TuplesKt.to("length", v0_0.tvTime.getText())}));
                            }
                        }
                        return;
                    } else {
                        if (this.U()) {
                            this.V();
                            return;
                        } else {
                            this.W();
                            return;
                        }
                    }
                }
            }
            this.Y();
            kotlin.Pair[] v8_17 = this.d;
            if (v8_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
                v8_17 = 0;
            }
            if (v8_17.exists()) {
                kotlin.Pair[] v8_19 = this.d;
                if (v8_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
                    v8_19 = 0;
                }
                v8_19.delete();
            }
            kotlin.Pair[] v8_20 = this.a;
            if (v8_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_20 = 0;
            }
            v8_20.tvTime.setText("00:00");
            this.T();
            kotlin.Pair[] v8_22 = this.a;
            if (v8_22 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_22 = 0;
            }
            v8_22.clResult.setVisibility(8);
            com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.S(this, 0, 1, 0);
            return;
        } else {
            if (this.e) {
                kotlin.Pair[] v8_12 = this.b;
                if (v8_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recorder");
                    v8_12 = 0;
                }
                com.yunke.helper.utils.AudioRecorderHelper.i(v8_12, 0, 1, 0);
                return;
            } else {
                com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO"})).s(new com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$onClick$1(this));
                return;
            }
        }
    }

    protected void onDestroy()
    {
        super.onDestroy();
        String v0_0 = this.b;
        String v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recorder");
            v0_0 = 0;
        }
        com.yunke.helper.utils.AudioRecorderHelper.i(v0_0, 0, 1, 0);
        String v0_1 = this.c;
        if (v0_1 != null) {
            v1 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
        }
        v1.t();
        this.Z();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAddScriptLibraryVoiceBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…iptLibraryVoiceActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
