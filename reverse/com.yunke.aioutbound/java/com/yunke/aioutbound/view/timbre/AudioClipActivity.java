package com.yunke.aioutbound.view.timbre;
public final class AudioClipActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private final long backPressInterval;
    private String currentAudioPath;
    private final android.os.Handler handler;
    private boolean isLeftChannel;
    private long lastBackPressTime;
    private long lastSeekTime;
    public String leftChannelPath;
    private final int mAmplitude;
    private android.media.MediaPlayer mMediaPlayer;
    public String rightChannelPath;
    private Runnable runnable;
    private final long seekDebounceDelay;
    private Runnable seekRunnable;
    private int totalDuration;

    public AudioClipActivity()
    {
        this.isLeftChannel = 1;
        this.handler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.mAmplitude = 34;
        this.seekDebounceDelay = 150;
        this.backPressInterval = 2000;
        return;
    }

    public static final synthetic android.media.MediaPlayer access$getMMediaPlayer$p(com.yunke.aioutbound.view.timbre.AudioClipActivity p0)
    {
        return p0.mMediaPlayer;
    }

    public static final synthetic void access$setPlayProgress(com.yunke.aioutbound.view.timbre.AudioClipActivity p0, int p1)
    {
        p0.setPlayProgress(p1);
        return;
    }

    public static final synthetic void access$startProgressUpdate(com.yunke.aioutbound.view.timbre.AudioClipActivity p0)
    {
        p0.startProgressUpdate();
        return;
    }

    private final void confirmClip()
    {
        int v6;
        int v0_4 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        int v1_0 = 0;
        if (v0_4 == 0) {
            v6 = 0;
        } else {
            int v0_10 = v0_4.rangeView;
            if (v0_10 == 0) {
            } else {
                v6 = v0_10.getStartTime();
            }
        }
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.rangeView;
            if (v0_3 != 0) {
                v1_0 = v0_3.getEndTime();
            }
        }
        int v7 = v1_0;
        int v0_5 = (v7 - v6);
        if (v0_5 >= 15) {
            if (v0_5 <= 30) {
                if (v6 < v7) {
                    oz4.j();
                    java.io.File v5_1 = new java.io.File(this.getExternalFilesDir(android.os.Environment.DIRECTORY_DOCUMENTS), "audio");
                    String v3 = this.currentAudioPath;
                    if (v3 != null) {
                        com.yunke.aioutbound.view.timbre.AudioClipViewModel v4_1 = ((com.yunke.aioutbound.view.timbre.AudioClipViewModel) this.viewModel());
                        if (v4_1 != null) {
                            int v0_9;
                            kotlinx.coroutines.CoroutineScope v14_2 = v4_1.getShowLoading();
                            int v0_8 = v4_1.getContext();
                            if (v0_8 == 0) {
                                v0_9 = 0;
                            } else {
                                v0_9 = v0_8.getString(com.yunke.lib_common.R$string.audio_clipping);
                            }
                            v14_2.postValue(v0_9);
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v4_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new rh(v3, v4_1, v5_1, v6, v7, 0), 2, 0);
                        }
                    }
                } else {
                    int v0_12 = ((com.yunke.aioutbound.view.timbre.AudioClipViewModel) this.viewModel());
                    if (v0_12 != 0) {
                        int v0_13 = v0_12.getToastLd();
                        if (v0_13 != 0) {
                            v0_13.postValue(this.getString(com.yunke.lib_common.R$string.audio_clip_start_less_than_end));
                            return;
                        }
                    }
                }
            } else {
                int v0_15 = ((com.yunke.aioutbound.view.timbre.AudioClipViewModel) this.viewModel());
                if (v0_15 != 0) {
                    int v0_16 = v0_15.getToastLd();
                    if (v0_16 != 0) {
                        v0_16.postValue(this.getString(com.yunke.lib_common.R$string.audio_clip_max_duration_30s));
                        return;
                    }
                }
            }
        } else {
            int v0_19 = ((com.yunke.aioutbound.view.timbre.AudioClipViewModel) this.viewModel());
            if (v0_19 != 0) {
                int v0_20 = v0_19.getToastLd();
                if (v0_20 != 0) {
                    v0_20.postValue(this.getString(com.yunke.lib_common.R$string.audio_clip_min_duration_15s));
                    return;
                }
            }
        }
        return;
    }

    private final String formatTime(int p2)
    {
        return String.format("%02d:%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf((p2 / 60)), Integer.valueOf((p2 % 60))}), 2));
    }

    public static synthetic void l(com.yunke.aioutbound.view.timbre.AudioClipActivity p0)
    {
        com.yunke.aioutbound.view.timbre.AudioClipActivity.switchToChannel$lambda$1(p0);
        return;
    }

    public static synthetic void m(com.yunke.aioutbound.view.timbre.AudioClipActivity p0, android.widget.RadioGroup p1, int p2)
    {
        com.yunke.aioutbound.view.timbre.AudioClipActivity.setupChannelSwitch$lambda$0(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.timbre.AudioClipActivity p0, int p1, int p2)
    {
        return com.yunke.aioutbound.view.timbre.AudioClipActivity.setupRangeView$lambda$0(p0, p1, p2);
    }

    public static synthetic void o(com.yunke.aioutbound.view.timbre.AudioClipActivity p0, int p1)
    {
        com.yunke.aioutbound.view.timbre.AudioClipActivity.startPlay$lambda$0$0(p0, p1);
        return;
    }

    private final void onPlayCompleted()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.ibPlay;
            if (v0_3 != 0) {
                v0_3.setImageResource(ep3.ic_record_listening_start);
            }
        }
        this.stopProgressUpdate();
        com.yunke.aioutbound.view.VoiceButton v2_2 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        if (v2_2 != null) {
            com.yunke.aioutbound.view.VoiceButton v2_3 = v2_2.vbRecord;
            if (v2_3 != null) {
                v2_3.i = 0;
            }
        }
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.timbre.AudioClipActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.AudioClipActivity.setListener$lambda$0(p0);
    }

    private final void playRecord()
    {
        if (oz4.g != nc3.d) {
            String v3_0 = 0;
            if ((oz4.g != nc3.a) && (oz4.g != nc3.c)) {
                if (oz4.g == nc3.b) {
                    String v0_6 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
                    if (v0_6 != null) {
                        String v0_7 = v0_6.ibPlay;
                        if (v0_7 != null) {
                            v0_7.setImageResource(ep3.ic_record_listening_stop);
                        }
                    }
                    String v0_11;
                    String v0_9 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
                    if (v0_9 == null) {
                        v0_11 = 0;
                    } else {
                        String v0_10 = v0_9.rangeView;
                        if (v0_10 == null) {
                        } else {
                            v0_11 = v0_10.getStartTime();
                        }
                    }
                    String v1_7;
                    String v1_5 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
                    if (v1_5 == null) {
                        v1_7 = 0;
                    } else {
                        String v1_6 = v1_5.rangeView;
                        if (v1_6 == null) {
                        } else {
                            v1_7 = v1_6.getEndTime();
                        }
                    }
                    android.media.MediaPlayer v4 = this.mMediaPlayer;
                    if (v4 != null) {
                        v3_0 = v4.getCurrentPosition();
                    }
                    String v3_1 = (v3_0 / 1000);
                    if ((v3_1 < v0_11) || (v3_1 >= v1_7)) {
                        String v1_8 = this.mMediaPlayer;
                        if (v1_8 != null) {
                            String v0_13 = (v0_11 * 1000);
                            try {
                                if ((v0_13 >= null) && (v0_13 <= v1_8.getDuration())) {
                                    v1_8.seekTo(v0_13);
                                }
                            } catch (String v0_14) {
                                String v1_9 = this.getTAG();
                                v1_9.getClass();
                                ec4.n("恢复播放时跳转失败: ", v0_14.getMessage(), v1_9);
                            }
                        }
                    }
                    oz4.i();
                    this.startProgressUpdate();
                    com.yunke.aioutbound.view.VoiceButton v5_2 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
                    if (v5_2 != null) {
                        com.yunke.aioutbound.view.VoiceButton v5_3 = v5_2.vbRecord;
                        if (v5_3 != null) {
                            v5_3.i = 1;
                        }
                    }
                }
            } else {
                String v0_17 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
                if (v0_17 != null) {
                    String v0_18 = v0_17.ibPlay;
                    if (v0_18 != null) {
                        v0_18.setImageResource(ep3.ic_record_listening_start);
                    }
                }
                oz4.c();
                this.stopProgressUpdate();
                com.yunke.aioutbound.view.VoiceButton v5_5 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
                if (v5_5 != null) {
                    com.yunke.aioutbound.view.VoiceButton v5_6 = v5_5.vbRecord;
                    if (v5_6 != null) {
                        v5_6.i = 0;
                    }
                }
            }
            return;
        } else {
            String v0_21 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
            if (v0_21 != null) {
                String v0_22 = v0_21.ibPlay;
                if (v0_22 != null) {
                    v0_22.setImageResource(ep3.ic_record_listening_stop);
                }
            }
            String v0_2 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
            if (v0_2 != null) {
                String v0_3 = v0_2.vbRecord;
                if (v0_3 != null) {
                    v0_3.i = 1;
                }
            }
            this.startPlay();
            return;
        }
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.timbre.AudioClipActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.AudioClipActivity.setListener$lambda$1(p0);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.timbre.AudioClipActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.AudioClipActivity.startPlay$lambda$0(p0);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.timbre.AudioClipActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.timbre.AudioClipActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    private final void seekToStartAndPlay(int p4)
    {
        nh v0_0 = this.seekRunnable;
        if (v0_0 != null) {
            this.handler.removeCallbacks(v0_0);
        }
        nh v0_2 = new nh(this, p4, 1);
        this.seekRunnable = v0_2;
        this.handler.postDelayed(v0_2, this.seekDebounceDelay);
        return;
    }

    private static final void seekToStartAndPlay$lambda$1(com.yunke.aioutbound.view.timbre.AudioClipActivity p2, int p3)
    {
        try {
            nc3 v0_0 = p2.mMediaPlayer;
        } catch (nc3 v3_1) {
            String v2_1 = p2.getTAG();
            v2_1.getClass();
            ec4.n("跳转播放位置失败: ", v3_1.getMessage(), v2_1);
            return;
        }
        if (v0_0 != null) {
            nc3 v3_3 = (p3 * 1000);
            if ((v3_3 >= null) && (v3_3 <= v0_0.getDuration())) {
                v0_0.seekTo(v3_3);
                if (oz4.g == nc3.b) {
                    oz4.i();
                    return;
                }
            }
        }
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.timbre.AudioClipActivity p0)
    {
        p0.playRecord();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.timbre.AudioClipActivity p0)
    {
        p0.confirmClip();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.timbre.AudioClipActivity p8, Integer p9)
    {
        if (p9.intValue() >= 15) {
            p8.totalDuration = p9.intValue();
            kotlin.Unit v8_1 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) p8.viewBinding());
            if (v8_1 != null) {
                kotlin.Unit v8_2 = v8_1.tvTotalTime;
                if (v8_2 != null) {
                    v8_2.setText(String.valueOf(p8.formatTime(p9.intValue())));
                }
            }
            kotlin.Unit v8_4 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) p8.viewBinding());
            if (v8_4 != null) {
                kotlin.Unit v8_5 = v8_4.rangeView;
                if (v8_5 != null) {
                    v8_5.setTotalDuration(p9.intValue());
                }
            }
            kotlin.Unit v8_9;
            kotlin.Unit v8_7 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) p8.viewBinding());
            if (v8_7 == null) {
                v8_9 = 0;
            } else {
                kotlin.Unit v8_8 = v8_7.rangeView;
                if (v8_8 == null) {
                } else {
                    v8_9 = v8_8.getStartTime();
                }
            }
            int v9_5;
            int v9_3 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) p8.viewBinding());
            if (v9_3 == 0) {
                v9_5 = 30;
            } else {
                int v9_4 = v9_3.rangeView;
                if (v9_4 == 0) {
                } else {
                    v9_5 = v9_4.getEndTime();
                }
            }
            p8.updateRangeDisplay(v8_9, v9_5);
            return kotlin.Unit.INSTANCE;
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p8, p8.getString(com.yunke.lib_common.R$string.audio_duration_min_tips), 0, 4, 0);
            p8.finish();
            return kotlin.Unit.INSTANCE;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.timbre.AudioClipActivity p2, String p3)
    {
        android.content.Intent v0 = p2.getIntent();
        v0.putExtra("audioFilePath", p3);
        p2.setResult(-1, v0);
        p2.finish();
        return kotlin.Unit.INSTANCE;
    }

    private final void setPlayProgress(int p3)
    {
        Object v3_1 = (p3 / 1000);
        int v0_8 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        if (v0_8 != 0) {
            int v0_9 = v0_8.tvCurrentTime;
            if (v0_9 != 0) {
                v0_9.setText(this.formatTime(v3_1));
            }
        }
        int v0_1 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        if (v0_1 != 0) {
            int v0_2 = v0_1.vbRecord;
            if (v0_2 != 0) {
                v0_2.a((this.mAmplitude * 2));
            }
        }
        int v0_7;
        int v0_5 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        if (v0_5 == 0) {
            v0_7 = 0;
        } else {
            int v0_6 = v0_5.rangeView;
            if (v0_6 == 0) {
            } else {
                v0_7 = v0_6.getEndTime();
            }
        }
        if (v3_1 >= v0_7) {
            oz4.j();
            this.onPlayCompleted();
        }
        return;
    }

    private final void setupChannelSwitch()
    {
        android.widget.RadioGroup v0_1 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.RadioGroup v0_2 = v0_1.rgChannelSwitch;
            if (v0_2 != null) {
                v0_2.setOnCheckedChangeListener(new ph(this, 0));
            }
        }
        return;
    }

    private static final void setupChannelSwitch$lambda$0(com.yunke.aioutbound.view.timbre.AudioClipActivity p0, android.widget.RadioGroup p1, int p2)
    {
        if (p2 != jo3.rbLeftChannel) {
            if ((p2 == jo3.rbRightChannel) && (p0.isLeftChannel)) {
                p0.switchToChannel(0);
            }
        } else {
            if (!p0.isLeftChannel) {
                p0.switchToChannel(1);
                return;
            }
        }
        return;
    }

    private final void setupProgressListener()
    {
        this.runnable = new a0(this, 3);
        return;
    }

    private final void setupRangeView()
    {
        com.yunke.aioutbound.view.timbre.AudioClipRangeView v0_1 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        if (v0_1 != null) {
            com.yunke.aioutbound.view.timbre.AudioClipRangeView v0_2 = v0_1.rangeView;
            if (v0_2 != null) {
                v0_2.setOnRangeChangedListener(new qh(this, 0));
            }
        }
        return;
    }

    private static final kotlin.Unit setupRangeView$lambda$0(com.yunke.aioutbound.view.timbre.AudioClipActivity p2, int p3, int p4)
    {
        void v2_1 = p2.updateRangeDisplay(p3, p4);
        if ((oz4.g == nc3.a) || (oz4.g == nc3.c)) {
            int v0_0;
            int v0_4 = v2_1.mMediaPlayer;
            if (v0_4 == 0) {
                v0_0 = 0;
            } else {
                v0_0 = v0_4.getCurrentPosition();
            }
            int v0_1 = (v0_0 / 1000);
            if ((v0_1 < p3) || (v0_1 >= p4)) {
                v2_1.seekToStartAndPlay(p3);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void startPlay()
    {
        androidx.lifecycle.MutableLiveData v0_0 = this.currentAudioPath;
        if ((v0_0 == null) || (v0_0.length() <= 0)) {
            androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.timbre.AudioClipViewModel) this.viewModel());
            if (v0_5 != null) {
                androidx.lifecycle.MutableLiveData v0_1 = v0_5.getToastLd();
                if (v0_1 != null) {
                    v0_1.postValue(this.getString(com.yunke.lib_common.R$string.audio_file_not_exist));
                }
            }
            return;
        } else {
            oz4.e(this.currentAudioPath, new oh(this, 2), new mh(this, 2));
            return;
        }
    }

    private static final kotlin.Unit startPlay$lambda$0(com.yunke.aioutbound.view.timbre.AudioClipActivity p4)
    {
        Runnable v0_1;
        p4.mMediaPlayer = oz4.d;
        Runnable v0_5 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) p4.viewBinding());
        if (v0_5 == null) {
            v0_1 = 0;
        } else {
            Runnable v0_6 = v0_5.rangeView;
            if (v0_6 == null) {
            } else {
                v0_1 = v0_6.getStartTime();
            }
        }
        p4.handler.postDelayed(new nh(p4, v0_1, 0), 100);
        Runnable v0_3 = p4.runnable;
        if (v0_3 != null) {
            p4.handler.postDelayed(v0_3, 200);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final void startPlay$lambda$0$0(com.yunke.aioutbound.view.timbre.AudioClipActivity p2, int p3)
    {
        String v0_0 = p2.mMediaPlayer;
        if (v0_0 != null) {
            String v3_2 = (p3 * 1000);
            try {
                if ((v3_2 >= null) && (v3_2 <= v0_0.getDuration())) {
                    v0_0.seekTo(v3_2);
                }
            } catch (String v3_3) {
                String v2_1 = p2.getTAG();
                v2_1.getClass();
                ec4.n("跳转到开始位置失败: ", v3_3.getMessage(), v2_1);
            }
        }
        return;
    }

    private static final kotlin.Unit startPlay$lambda$1(com.yunke.aioutbound.view.timbre.AudioClipActivity p0, boolean p1)
    {
        p0.onPlayCompleted();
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

    private final void switchToChannel(boolean p9)
    {
        if ((oz4.g != nc3.a) && (oz4.g != nc3.c)) {
            g4 v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        oz4.j();
        long v1_1 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        if (v1_1 != 0) {
            long v1_2 = v1_1.ibPlay;
            if (v1_2 != 0) {
                v1_2.setImageResource(ep3.ic_record_listening_start);
            }
        }
        this.stopProgressUpdate();
        long v1_5 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        if (v1_5 != 0) {
            long v1_6 = v1_5.vbRecord;
            if (v1_6 != 0) {
                v1_6.i = 0;
            }
        }
        long v1_7;
        this.isLeftChannel = p9;
        if (p9 == null) {
            v1_7 = this.rightChannelPath;
        } else {
            v1_7 = this.leftChannelPath;
        }
        android.os.Handler v9_1;
        this.currentAudioPath = v1_7;
        long v1_8 = this.getTAG();
        v1_8.getClass();
        if (p9 == null) {
            v9_1 = "右";
        } else {
            v9_1 = "左";
        }
        kotlinx.coroutines.CoroutineScope v2_1 = this.currentAudioPath;
        kotlinx.coroutines.CoroutineDispatcher v3_2 = new StringBuilder("切换到");
        v3_2.append(v9_1);
        v3_2.append("声道: ");
        v3_2.append(v2_1);
        com.yunke.lib_common.util.LogUtil.i(v1_8, v3_2.toString());
        android.os.Handler v9_4 = this.currentAudioPath;
        if (v9_4 != null) {
            long v1_10 = ((com.yunke.aioutbound.view.timbre.AudioClipViewModel) this.viewModel());
            if (v1_10 != 0) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v1_10), kotlinx.coroutines.Dispatchers.getIO(), 0, new sh(v9_4, v1_10, 0), 2, 0);
            }
        }
        if (v0_4 != null) {
            this.handler.postDelayed(new g4(this, 3), 300);
        }
        return;
    }

    private static final void switchToChannel$lambda$1(com.yunke.aioutbound.view.timbre.AudioClipActivity p0)
    {
        p0.playRecord();
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.timbre.AudioClipActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.timbre.AudioClipActivity.startPlay$lambda$1(p0, p1);
    }

    public static synthetic void u(com.yunke.aioutbound.view.timbre.AudioClipActivity p0, int p1)
    {
        com.yunke.aioutbound.view.timbre.AudioClipActivity.seekToStartAndPlay$lambda$1(p0, p1);
        return;
    }

    private final void updateRangeDisplay(int p5, int p6)
    {
        int v0_1 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        if (v0_1 != 0) {
            int v0_3 = v0_1.tvRangeTime;
            if (v0_3 != 0) {
                String v1_2 = this.formatTime(p5);
                String v2 = this.formatTime(p6);
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append(v1_2);
                v3_1.append(" - ");
                v3_1.append(v2);
                v0_3.setText(v3_1.toString());
            }
        }
        android.widget.TextView v5_2 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        if (v5_2 != null) {
            android.widget.TextView v5_3 = v5_2.tvRangeDuration;
            if (v5_3 != null) {
                v5_3.setText(this.getString(com.yunke.lib_common.R$string.selected_duration, new Object[] {Integer.valueOf((p6 - p5))})));
            }
        }
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.timbre.AudioClipActivity p0, Integer p1)
    {
        return com.yunke.aioutbound.view.timbre.AudioClipActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public void initData()
    {
        String v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            com.yunke.aioutbound.view.timbre.AudioClipViewModel v1_5 = this.getString(com.yunke.lib_common.R$string.audio_clip);
            v1_5.getClass();
            v0_0.setTitleText(v1_5);
        }
        String v0_16 = this.getToolBarView();
        if (v0_16 != null) {
            v0_16.setMenuLayoutVisibility(8);
        }
        String v0_1 = this.leftChannelPath;
        if ((v0_1 == null) || (v0_1.length() == 0)) {
            this.leftChannelPath = this.getIntent().getStringExtra("audioFilePathLeft");
        }
        String v0_5 = this.rightChannelPath;
        if ((v0_5 == null) || (v0_5.length() == 0)) {
            this.rightChannelPath = this.getIntent().getStringExtra("audioFilePathRight");
        }
        String v0_9 = this.leftChannelPath;
        if ((v0_9 != null) && (v0_9.length() != 0)) {
            String v0_11 = this.rightChannelPath;
            if ((v0_11 != null) && (v0_11.length() != 0)) {
                this.currentAudioPath = this.rightChannelPath;
                this.isLeftChannel = 0;
                this.totalDuration = 60;
                kotlinx.coroutines.CoroutineScope v2_1 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
                if (v2_1 != null) {
                    kotlinx.coroutines.CoroutineScope v2_2 = v2_1.tvTotalTime;
                    if (v2_2 != null) {
                        v2_2.setText(this.formatTime(60));
                    }
                }
                kotlinx.coroutines.CoroutineScope v2_4 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
                if (v2_4 != null) {
                    kotlinx.coroutines.CoroutineScope v2_5 = v2_4.rangeView;
                    if (v2_5 != null) {
                        v2_5.setTotalDuration(60);
                    }
                }
                this.updateRangeDisplay(0, 30);
                String v0_15 = this.currentAudioPath;
                if (v0_15 != null) {
                    com.yunke.aioutbound.view.timbre.AudioClipViewModel v1_7 = this.getTAG();
                    v1_7.getClass();
                    com.yunke.lib_common.util.LogUtil.i(v1_7, "音频文件路径: ".concat(v0_15));
                    com.yunke.aioutbound.view.timbre.AudioClipViewModel v1_9 = ((com.yunke.aioutbound.view.timbre.AudioClipViewModel) this.viewModel());
                    if (v1_9 != null) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v1_9), kotlinx.coroutines.Dispatchers.getIO(), 0, new sh(v0_15, v1_9, 0), 2, 0);
                    }
                }
                this.setupProgressListener();
                this.setupRangeView();
                this.setupChannelSwitch();
                return;
            }
        }
        com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, this.getString(com.yunke.lib_common.R$string.audio_file_not_exist), 0, 4, 0);
        this.finish();
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onBackPressed()
    {
        int v0_0 = System.currentTimeMillis();
        if ((v0_0 - this.lastBackPressTime) >= this.backPressInterval) {
            this.lastBackPressTime = v0_0;
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, this.getString(com.yunke.lib_common.R$string.press_again_to_exit), 0, 4, 0);
            return;
        } else {
            super.onBackPressed();
            return;
        }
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
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.vbRecord;
            if (v0_3 != 0) {
                v0_3.b();
            }
        }
        oz4.j();
        this.runnable = 0;
        Runnable v1 = this.seekRunnable;
        if (v1 != null) {
            this.handler.removeCallbacks(v1);
        }
        this.seekRunnable = 0;
        return;
    }

    public void setListener()
    {
        oh v1_6;
        com.yunke.lib_common.listener.ViewClick v0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        oh v1_5 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        android.widget.TextView v2 = 0;
        if (v1_5 == null) {
            v1_6 = 0;
        } else {
            v1_6 = v1_5.ibPlay;
        }
        v0.setOnTouchListener(v1_6, new oh(this, 0));
        oh v1_1 = ((com.yunke.aioutbound.databinding.ActivityAudioClipBinding) this.viewBinding());
        if (v1_1 != null) {
            v2 = v1_1.tvConfirm;
        }
        v0.setOnTouchListener(v2, new oh(this, 1));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.timbre.AudioClipViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new z(2, new mh(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.timbre.AudioClipViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(2, new mh(this, 1)));
            }
        }
        return;
    }
}
