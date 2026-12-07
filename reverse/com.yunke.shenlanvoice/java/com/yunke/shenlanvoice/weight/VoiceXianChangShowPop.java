package com.yunke.shenlanvoice.weight;
public class VoiceXianChangShowPop extends com.lxj.xpopup.core.BottomPopupView {
    private android.widget.ImageView closeImageView;
    private android.widget.TextView endTextView;
    private final android.os.Handler handler;
    private final android.os.Handler handler2;
    private boolean isMyPlay;
    private boolean isPause;
    private final android.app.Application$ActivityLifecycleCallbacks lifecycleCallbacks;
    private com.kk.taurus.exoplayer.ExoMediaPlayer mediaPlayer;
    private long oldSystem;
    private com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean pageBean;
    private java.util.List pageBeans;
    private android.widget.ImageView playImageView;
    private com.warkiz.widget.IndicatorSeekBar seekBar;
    private android.widget.LinearLayout shangyitiaoxinxi;
    private android.widget.TextView startTextView;
    private android.widget.TextView titleTextView;
    private android.widget.TextView tvBeisu;
    Runnable updateThread;
    private android.widget.LinearLayout xiayitiaoluyin;

    public VoiceXianChangShowPop(android.content.Context p4)
    {
        super(p4);
        super.handler = new android.os.Handler(android.os.Looper.getMainLooper());
        super.handler2 = new android.os.Handler(android.os.Looper.getMainLooper());
        com.yunke.shenlanvoice.weight.VoiceXianChangShowPop$1 v0_2 = new com.yunke.shenlanvoice.weight.VoiceXianChangShowPop$1(super);
        super.lifecycleCallbacks = v0_2;
        super.oldSystem = System.currentTimeMillis();
        super.updateThread = new com.yunke.shenlanvoice.weight.VoiceXianChangShowPop$3(super);
        ((android.app.Activity) p4).getApplication().registerActivityLifecycleCallbacks(v0_2);
        return;
    }

    static synthetic void access$000(com.yunke.shenlanvoice.weight.VoiceXianChangShowPop p0)
    {
        p0.stopPlay();
        return;
    }

    static synthetic com.kk.taurus.exoplayer.ExoMediaPlayer access$100(com.yunke.shenlanvoice.weight.VoiceXianChangShowPop p0)
    {
        return p0.mediaPlayer;
    }

    static synthetic android.widget.TextView access$200(com.yunke.shenlanvoice.weight.VoiceXianChangShowPop p0)
    {
        return p0.startTextView;
    }

    static synthetic com.warkiz.widget.IndicatorSeekBar access$300(com.yunke.shenlanvoice.weight.VoiceXianChangShowPop p0)
    {
        return p0.seekBar;
    }

    static synthetic android.os.Handler access$400(com.yunke.shenlanvoice.weight.VoiceXianChangShowPop p0)
    {
        return p0.handler;
    }

    private void chongzhiIndex(int p4)
    {
        this.finishPlay();
        this.mediaPlayer.setSpeed(1065353216);
        this.tvBeisu.setText(this.getContext().getString(2131558491));
        this.mediaPlayer.stop();
        this.pageBean = ((com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean) this.pageBeans.get(p4));
        this.updateData();
        return;
    }

    private void finishPlay()
    {
        int v0_0 = this.handler;
        if (v0_0 != 0) {
            v0_0.removeCallbacksAndMessages(0);
        }
        this.seekBar.setProgress(0);
        this.startTextView.setText("00:00");
        this.playImageView.setImageResource(2131492874);
        this.isMyPlay = 0;
        return;
    }

    private void initPlayer()
    {
        com.kk.taurus.playerbase.config.PlayerLibrary.init(this.getContext());
        if (this.mediaPlayer == null) {
            this.mediaPlayer = new com.kk.taurus.exoplayer.ExoMediaPlayer();
        }
        return;
    }

    private void playVoice(String p4, Integer p5)
    {
        if ((!android.text.TextUtils.isEmpty(p4)) && (p4.startsWith("http://"))) {
            p4 = p4.replace("http://", "https://");
        }
        try {
            this.initPlayer();
            this.mediaPlayer.reset();
            this.mediaPlayer.setDataSource(new com.kk.taurus.playerbase.entity.DataSource(p4));
            this.mediaPlayer.start();
            this.mediaPlayer.setOnBufferingListener(new com.yunke.shenlanvoice.weight.VoiceXianChangShowPop$$ExternalSyntheticLambda6(this, p5));
            this.mediaPlayer.setOnPlayerEventListener(new com.yunke.shenlanvoice.weight.VoiceXianChangShowPop$$ExternalSyntheticLambda5(this));
            this.seekBar.setOnSeekChangeListener(new com.yunke.shenlanvoice.weight.VoiceXianChangShowPop$2(this));
        } catch (String v4_5) {
            String[] v5_6 = new String[1];
            v5_6[0] = new StringBuilder().append("显示错误展示").append(v4_5.getMessage()).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v5_6);
        }
        return;
    }

    private void stopPlay()
    {
        android.os.Handler v0_0 = this.mediaPlayer;
        if (v0_0 != null) {
            v0_0.stop();
            this.mediaPlayer = 0;
        }
        android.os.Handler v0_1 = this.handler;
        if (v0_1 != null) {
            v0_1.removeCallbacksAndMessages(0);
        }
        return;
    }

    private void updateData()
    {
        this.seekBar.setMax(((float) this.pageBean.getVoicetime()));
        this.seekBar.setProgress(0);
        this.endTextView.setText(com.yunke.shenlanvoice.Utils.LLAllToos.getRunTime(this.pageBean.getVoicetime()));
        this.titleTextView.setText(this.pageBean.getTheme());
        this.playImageView.setOnClickListener(new com.yunke.shenlanvoice.weight.VoiceXianChangShowPop$$ExternalSyntheticLambda3(this));
        this.closeImageView.setOnClickListener(new com.yunke.shenlanvoice.weight.VoiceXianChangShowPop$$ExternalSyntheticLambda4(this));
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131427424;
    }

    protected int getPopupHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.XPopupUtils.getScreenHeight(this.getContext())) * 1057803469));
    }

    public synthetic void lambda$onCreate$0$VoiceXianChangShowPop(android.view.View p3)
    {
        android.widget.TextView v3_0 = this.mediaPlayer;
        if ((v3_0 != null) && (v3_0.isPlaying())) {
            if (!this.tvBeisu.getText().toString().equals("倍速2X")) {
                this.mediaPlayer.setSpeed(1073741824);
                this.tvBeisu.setText(this.getContext().getString(2131558492));
            } else {
                this.mediaPlayer.setSpeed(1065353216);
                this.tvBeisu.setText(this.getContext().getString(2131558491));
            }
        }
        return;
    }

    public synthetic void lambda$onCreate$1$VoiceXianChangShowPop(android.view.View p4)
    {
        String v4_4 = this.pageBeans.indexOf(this.pageBean);
        int v0_3 = new String[1];
        v0_3[0] = new StringBuilder().append("ddddd === ").append(v4_4).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_3);
        String v4_1 = (v4_4 - 1);
        if (v4_1 >= null) {
            this.chongzhiIndex(v4_1);
            return;
        } else {
            com.yunke.shenlanvoice.Utils.MSToast.showCenter(this.getContext().getString(2131558490));
            return;
        }
    }

    public synthetic void lambda$onCreate$2$VoiceXianChangShowPop(android.view.View p5)
    {
        String v5_4 = (this.pageBeans.indexOf(this.pageBean) + 1);
        int v1_3 = new String[1];
        v1_3[0] = new StringBuilder().append("ddddd === ").append(v5_4).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v1_3);
        if (v5_4 <= (this.pageBeans.size() - 1)) {
            this.chongzhiIndex(v5_4);
            return;
        } else {
            com.yunke.shenlanvoice.Utils.MSToast.showCenter(this.getContext().getString(2131558490));
            return;
        }
    }

    public synthetic void lambda$playVoice$5$VoiceXianChangShowPop()
    {
        this.playImageView.setImageResource(2131492889);
        return;
    }

    public synthetic void lambda$playVoice$6$VoiceXianChangShowPop(Integer p3, int p4, android.os.Bundle p5)
    {
        ((android.app.Activity) this.getContext()).runOnUiThread(new com.yunke.shenlanvoice.weight.VoiceXianChangShowPop$$ExternalSyntheticLambda7(this));
        com.warkiz.widget.IndicatorSeekBar v4_6 = this.mediaPlayer;
        if (v4_6 != null) {
            com.warkiz.widget.IndicatorSeekBar v4_1 = ((long) v4_6.getDuration());
            android.util.Log.e("打印时长", new StringBuilder().append(this.mediaPlayer.getDuration()).append("").toString());
            if (v4_1 == 0) {
                if (p3 != 0) {
                    this.seekBar.setMax(((float) p3.intValue()));
                }
            } else {
                this.seekBar.setMax(((float) v4_1));
            }
        }
        float v3_4 = this.handler;
        if (v3_4 != 0) {
            v3_4.post(this.updateThread);
        }
        return;
    }

    public synthetic void lambda$playVoice$7$VoiceXianChangShowPop(int p1, android.os.Bundle p2)
    {
        if (p1 == -99016) {
            this.finishPlay();
        }
        return;
    }

    public synthetic void lambda$updateData$3$VoiceXianChangShowPop(android.view.View p4)
    {
        if ((!this.isMyPlay) || (this.isPause)) {
            if (!this.isPause) {
                this.playVoice(this.pageBean.getVoice_Url(), Integer.valueOf(this.pageBean.getVoicetime()));
                this.isMyPlay = 1;
            } else {
                android.os.Handler v4_2 = this.mediaPlayer;
                if (v4_2 != null) {
                    v4_2.resume();
                }
                this.isPause = 0;
                this.isMyPlay = 1;
            }
            this.playImageView.setImageResource(2131492889);
            android.os.Handler v4_4 = this.handler;
            if (v4_4 != null) {
                v4_4.post(this.updateThread);
            }
        } else {
            if (this.mediaPlayer.isPlaying()) {
                this.mediaPlayer.pause();
            }
            this.playImageView.setImageResource(2131492874);
            android.os.Handler v4_9 = this.handler;
            if (v4_9 != null) {
                v4_9.removeCallbacksAndMessages(0);
            }
            this.isMyPlay = 0;
            this.isPause = 1;
        }
        return;
    }

    public synthetic void lambda$updateData$4$VoiceXianChangShowPop(android.view.View p1)
    {
        this.dismiss();
        return;
    }

    protected void onCreate()
    {
        super.onCreate();
        this.titleTextView = ((android.widget.TextView) this.findViewById(2131231117));
        this.closeImageView = ((android.widget.ImageView) this.findViewById(2131230833));
        this.startTextView = ((android.widget.TextView) this.findViewById(2131231078));
        this.seekBar = ((com.warkiz.widget.IndicatorSeekBar) this.findViewById(2131231045));
        this.endTextView = ((android.widget.TextView) this.findViewById(2131230877));
        this.shangyitiaoxinxi = ((android.widget.LinearLayout) this.findViewById(2131231049));
        this.playImageView = ((android.widget.ImageView) this.findViewById(2131231001));
        this.xiayitiaoluyin = ((android.widget.LinearLayout) this.findViewById(2131231180));
        android.widget.LinearLayout v0_23 = ((android.widget.TextView) this.findViewById(2131231135));
        this.tvBeisu = v0_23;
        v0_23.setOnClickListener(new com.yunke.shenlanvoice.weight.VoiceXianChangShowPop$$ExternalSyntheticLambda0(this));
        this.initPlayer();
        this.updateData();
        this.shangyitiaoxinxi.setOnClickListener(new com.yunke.shenlanvoice.weight.VoiceXianChangShowPop$$ExternalSyntheticLambda1(this));
        this.xiayitiaoluyin.setOnClickListener(new com.yunke.shenlanvoice.weight.VoiceXianChangShowPop$$ExternalSyntheticLambda2(this));
        return;
    }

    protected void onDismiss()
    {
        super.onDismiss();
        this.stopPlay();
        android.os.Handler v0 = this.handler2;
        if (v0 != null) {
            v0.removeCallbacksAndMessages(0);
        }
        return;
    }

    public void setVoicePageAndPage(com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p3, java.util.List p4)
    {
        this.pageBean = p3;
        this.pageBeans = p4;
        String[] v4_2 = new String[1];
        v4_2[0] = new StringBuilder().append("打印下数据").append(p3).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v4_2);
        return;
    }

    public void showPopup()
    {
        com.lxj.xpopup.XPopup$Builder v1_0 = new String[1];
        v1_0[0] = new StringBuilder().append("打印下弹框").append(this.getClass().getSimpleName()).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v1_0);
        new com.lxj.xpopup.XPopup$Builder(this.getContext()).moveUpToKeyboard(Boolean.valueOf(0)).dismissOnTouchOutside(Boolean.valueOf(1)).asCustom(this).show();
        return;
    }
}
