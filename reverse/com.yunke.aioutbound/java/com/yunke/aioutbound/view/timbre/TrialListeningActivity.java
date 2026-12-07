package com.yunke.aioutbound.view.timbre;
public final class TrialListeningActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final oo4 Companion = None;
    private static final String TAG = "TrialListeningActivity";
    private final android.os.Handler handler;
    private final int mAmplitude;
    private com.yunke.lib_call.window.CloneWindow mCloneWindow;
    private android.media.MediaPlayer mMediaPlayer;
    public com.yunke.module_api.bean.TimbreBean mTimbreBean;
    public String mTitleType;
    private Runnable runnable;

    static TrialListeningActivity()
    {
        com.yunke.aioutbound.view.timbre.TrialListeningActivity.Companion = new oo4();
        return;
    }

    public TrialListeningActivity()
    {
        this.mAmplitude = 34;
        this.handler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static final synthetic com.yunke.lib_call.window.CloneWindow access$getMCloneWindow$p(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0)
    {
        return p0.mCloneWindow;
    }

    public static final synthetic android.media.MediaPlayer access$getMMediaPlayer$p(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0)
    {
        return p0.mMediaPlayer;
    }

    public static final synthetic String access$getTAG(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0)
    {
        return p0.getTAG();
    }

    public static final synthetic void access$setPlayProgress(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0, int p1)
    {
        p0.setPlayProgress(p1);
        return;
    }

    public static final synthetic void access$startProgressUpdate(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0)
    {
        p0.startProgressUpdate();
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.timbre.TrialListeningViewModel access$viewModel(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0)
    {
        return ((com.yunke.aioutbound.view.timbre.TrialListeningViewModel) p0.viewModel());
    }

    private final void download()
    {
        String v0_0 = this.mTimbreBean;
        if (v0_0 != null) {
            String v0_3 = v0_0.getUrl();
            if ((v0_3 != null) && (v0_3.length() > 0)) {
                com.yunke.aioutbound.view.timbre.TrialListeningViewModel v5_1 = ((com.yunke.aioutbound.view.timbre.TrialListeningViewModel) this.viewModel());
                if (v5_1 != null) {
                    kotlinx.coroutines.CoroutineScope v12_2;
                    kotlinx.coroutines.CoroutineScope v12_1 = this.mTimbreBean;
                    if (v12_1 == null) {
                        v12_2 = 0;
                    } else {
                        v12_2 = v12_1.getUrl();
                    }
                    int v2 = v12_2;
                    v2.getClass();
                    v5_1.getShowLoading().postValue("Download...");
                    String v3 = a65.a(com.yunke.lib_common.file.FileUtil.INSTANCE.getDownloadPath(), "/克隆音色");
                    String v0_4 = System.currentTimeMillis();
                    kotlinx.coroutines.CoroutineScope v12_8 = kotlin.text.StringsKt.d0(v2, "").toLowerCase(java.util.Locale.ROOT);
                    v12_8.getClass();
                    String v4_2 = new StringBuilder("声音_");
                    v4_2.append(v0_4);
                    v4_2.append(".");
                    v4_2.append(v12_8);
                    String v4_3 = v4_2.toString();
                    kotlinx.coroutines.CoroutineScope v12_9 = v5_1.getTAG();
                    v12_9.getClass();
                    String v0_7 = new StringBuilder("下载音色试听文件 sdPath=");
                    v0_7.append(v3);
                    v0_7.append("  fileName=");
                    v0_7.append(v4_3);
                    com.yunke.lib_common.util.LogUtil.w(v12_9, v0_7.toString());
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v5_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new vo4(v2, v3, v4_3, v5_1, 0), 2, 0);
                }
            }
        }
        return;
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.timbre.TrialListeningActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.TrialListeningActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.TrialListeningActivity.setListener$lambda$2(p0);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.TrialListeningActivity.startPlay$lambda$0(p0);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.timbre.TrialListeningActivity.setLiveDataListener$lambda$1$0(p0, p1);
    }

    private final void playRecord()
    {
        if (oz4.g != nc3.d) {
            if ((oz4.g != nc3.a) && (oz4.g != nc3.c)) {
                if (oz4.g == nc3.b) {
                    android.widget.ImageButton v0_3 = ((com.yunke.aioutbound.databinding.ActivityTrialListeningBinding) this.viewBinding());
                    if (v0_3 != null) {
                        android.widget.ImageButton v0_4 = v0_3.ibStart;
                        if (v0_4 != null) {
                            v0_4.setImageResource(ep3.ic_record_listening_stop);
                        }
                    }
                    oz4.i();
                    this.startProgressUpdate();
                }
                return;
            } else {
                android.widget.ImageButton v0_6 = ((com.yunke.aioutbound.databinding.ActivityTrialListeningBinding) this.viewBinding());
                if (v0_6 != null) {
                    android.widget.ImageButton v0_7 = v0_6.ibStart;
                    if (v0_7 != null) {
                        v0_7.setImageResource(ep3.ic_record_listening_start);
                    }
                }
                oz4.c();
                this.stopProgressUpdate();
                return;
            }
        } else {
            android.widget.ImageButton v0_9 = ((com.yunke.aioutbound.databinding.ActivityTrialListeningBinding) this.viewBinding());
            if (v0_9 != null) {
                android.widget.ImageButton v0_10 = v0_9.ibStart;
                if (v0_10 != null) {
                    v0_10.setImageResource(ep3.ic_record_listening_stop);
                }
            }
            this.startPlay();
            return;
        }
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0, Float p1)
    {
        return com.yunke.aioutbound.view.timbre.TrialListeningActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.TrialListeningActivity.setListener$lambda$1(p0);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0)
    {
        p0.playRecord();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.timbre.TrialListeningActivity p3)
    {
        com.alibaba.android.arouter.facade.Postcard v0_0 = p3.mTimbreBean;
        if (v0_0 != null) {
            com.alibaba.android.arouter.facade.Postcard v0_3;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.mTitleType, p3.getString(com.yunke.lib_common.R$string.doubao_ai_voice))) {
                if (v0_0.getCallType() != com.yunke.module_api.bean.CallTypeEnum.COMMON.getType()) {
                    v0_3 = com.yunke.module_api.bean.WorkModelEnum.Companion.isDouDouFamily(tm2.F(v0_0.getCallType()));
                } else {
                    v0_3 = 0;
                }
            } else {
                v0_3 = 1;
            }
            com.alibaba.android.arouter.facade.Postcard v0_4;
            if (v0_3 == null) {
                v0_4 = "/App/RecordSoundActivity";
            } else {
                v0_4 = "/App/DouBaoRecordSoundActivity";
            }
            android.content.Context v1_3 = p3.getContext();
            v1_3.getClass();
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build(v0_4).with(0).navigation(v1_3);
            p3.onBackPressed();
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0)
    {
        p0.download();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.timbre.TrialListeningActivity p4, Boolean p5)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityTrialListeningBinding) p4.viewBinding());
        int v1 = 8;
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvRegenerate;
            if (v0_2 != null) {
                int v3_0;
                if (!p5.booleanValue()) {
                    v3_0 = 8;
                } else {
                    v3_0 = 0;
                }
                v0_2.setVisibility(v3_0);
            }
        }
        kotlin.Unit v4_2 = ((com.yunke.aioutbound.databinding.ActivityTrialListeningBinding) p4.viewBinding());
        if (v4_2 != null) {
            kotlin.Unit v4_3 = v4_2.tvDownload;
            if (v4_3 != null) {
                if (p5.booleanValue()) {
                    v1 = 0;
                }
                v4_3.setVisibility(v1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.timbre.TrialListeningActivity p6, Float p7)
    {
        kotlinx.coroutines.CoroutineScope v0_0 = p6.mCloneWindow;
        if ((v0_0 != null) && (!v0_0.isShowing())) {
            kotlinx.coroutines.CoroutineScope v0_9 = p6.mCloneWindow;
            if (v0_9 != null) {
                v0_9.show();
            }
        }
        kotlinx.coroutines.CoroutineScope v0_1 = (p7.floatValue() * 1120403456);
        int v1_1 = p6.mCloneWindow;
        if (v1_1 != 0) {
            v1_1.setProgress(((int) v0_1), 100);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(p7, 1065353216)) {
            int v7_3 = ((com.yunke.aioutbound.view.timbre.TrialListeningViewModel) p6.viewModel());
            if (v7_3 != 0) {
                kotlinx.coroutines.CoroutineScope v0_4 = androidx.lifecycle.ViewModelKt.getViewModelScope(v7_3);
                if (v0_4 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(v0_4, 0, 0, new qo4(p6, 0), 3, 0);
                }
            }
        }
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_doudou_clone_success").observe(p6, new k04(17, new mo4(p6, 0)));
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1$0(com.yunke.aioutbound.view.timbre.TrialListeningActivity p0, boolean p1)
    {
        p0.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    private final void setPlayProgress(int p5)
    {
        android.widget.TextView v0_3 = new StringBuilder("progress=");
        v0_3.append(p5);
        com.yunke.lib_common.util.LogUtil.i("setPlayProgressTExt", v0_3.toString());
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityTrialListeningBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvTime;
            if (v0_2 != null) {
                v0_2.setText(com.yunke.lib_common.util.DateUtil.INSTANCE.timestampToString(((long) ((p5 / 1000) + 1))));
            }
        }
        com.yunke.aioutbound.view.VoiceButton v5_5 = ((com.yunke.aioutbound.databinding.ActivityTrialListeningBinding) this.viewBinding());
        if (v5_5 != null) {
            com.yunke.aioutbound.view.VoiceButton v5_6 = v5_5.vbRecord;
            if (v5_6 != null) {
                v5_6.a((this.mAmplitude * 2));
            }
        }
        return;
    }

    private final void setupProgressListener()
    {
        this.runnable = new fn4(this, 1);
        return;
    }

    private final void startPlay()
    {
        Runnable v0_0 = this.mTimbreBean;
        if (v0_0 == null) {
            android.os.Handler v3_1 = ((com.yunke.aioutbound.view.timbre.TrialListeningViewModel) this.viewModel());
            if (v3_1 != null) {
                android.os.Handler v3_2 = v3_1.getToastLd();
                if (v3_2 != null) {
                    v3_2.postValue("暂无试听音频");
                }
            }
        } else {
            Runnable v0_6 = v0_0.getUrl();
            if ((v0_6 == null) || (v0_6.length() <= 0)) {
            } else {
                Runnable v0_3;
                Runnable v0_2 = this.mTimbreBean;
                if (v0_2 == null) {
                    v0_3 = 0;
                } else {
                    v0_3 = v0_2.getUrl();
                }
                oz4.f(v0_3, new no4(this, 0));
                this.mMediaPlayer = oz4.d;
                Runnable v0_5 = this.runnable;
                if (v0_5 != null) {
                    this.handler.post(v0_5);
                    return;
                }
            }
        }
        return;
    }

    private static final kotlin.Unit startPlay$lambda$0(com.yunke.aioutbound.view.timbre.TrialListeningActivity p1)
    {
        kotlin.Unit v1_2 = ((com.yunke.aioutbound.databinding.ActivityTrialListeningBinding) p1.viewBinding());
        if (v1_2 != null) {
            kotlin.Unit v1_3 = v1_2.ibStart;
            if (v1_3 != null) {
                v1_3.setImageResource(ep3.ic_record_listening_start);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void startProgressUpdate()
    {
        Runnable v0 = this.runnable;
        if (v0 != null) {
            this.handler.postDelayed(v0, 450);
        }
        return;
    }

    private final void stopProgressUpdate()
    {
        Runnable v0 = this.runnable;
        if (v0 != null) {
            this.handler.removeCallbacks(v0);
        }
        return;
    }

    public void initData()
    {
        com.yunke.lib_call.window.CloneWindow v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        com.yunke.lib_call.window.CloneWindow v0_6 = this.getToolBarView();
        if (v0_6 != null) {
            int v1_0 = this.getString(com.yunke.lib_common.R$string.timbre_trial_listening);
            v1_0.getClass();
            v0_6.setTitleText(v1_0);
        }
        com.yunke.lib_call.window.CloneWindow v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            int v1_2 = this.getString(com.yunke.lib_common.R$string.save);
            v1_2.getClass();
            v0_1.setMenuText(v1_2, Integer.valueOf(un3.white), Integer.valueOf(com.yunke.module_base.R$drawable.shape_dialog_bt_confirm_bg));
        }
        com.yunke.lib_call.window.CloneWindow v0_3 = ((com.yunke.aioutbound.view.timbre.TrialListeningViewModel) this.viewModel());
        if (v0_3 != null) {
            int v1_5;
            int v1_4 = this.mTimbreBean;
            if (v1_4 == 0) {
                v1_5 = 0;
            } else {
                v1_5 = v1_4.getVoiceId();
            }
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_3), kotlinx.coroutines.Dispatchers.getIO(), 0, new wo4(v1_5, v0_3, 0), 2, 0);
        }
        this.mCloneWindow = new com.yunke.lib_call.window.CloneWindow(this.getContext());
        this.setupProgressListener();
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityTrialListeningBinding) this.viewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.vbRecord;
            if (v0_3 != 0) {
                v0_3.b();
            }
        }
        oz4.j();
        this.runnable = 0;
        return;
    }

    public void setListener()
    {
        po4 v1_11;
        com.yunke.module_base.view.activity.view.AppToolBarView v0_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        po4 v1_8 = ((com.yunke.aioutbound.databinding.ActivityTrialListeningBinding) this.viewBinding());
        android.widget.TextView v2 = 0;
        if (v1_8 == null) {
            v1_11 = 0;
        } else {
            v1_11 = v1_8.ibStart;
        }
        po4 v1_2;
        v0_0.setOnTouchListener(v1_11, new no4(this, 1));
        po4 v1_1 = ((com.yunke.aioutbound.databinding.ActivityTrialListeningBinding) this.viewBinding());
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvRegenerate;
        }
        v0_0.setOnTouchListener(v1_2, new no4(this, 2));
        po4 v1_5 = ((com.yunke.aioutbound.databinding.ActivityTrialListeningBinding) this.viewBinding());
        if (v1_5 != null) {
            v2 = v1_5.tvDownload;
        }
        v0_0.setOnTouchListener(v2, new no4(this, 3));
        com.yunke.module_base.view.activity.view.AppToolBarView v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setMenuListener(new po4(this));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.timbre.TrialListeningViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.b;
            if (v0_5 != null) {
                v0_5.observe(this, new k04(17, new mo4(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.timbre.TrialListeningViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(17, new mo4(this, 2)));
            }
        }
        return;
    }
}
