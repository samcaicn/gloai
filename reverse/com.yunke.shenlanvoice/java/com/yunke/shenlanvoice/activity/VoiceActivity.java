package com.yunke.shenlanvoice.activity;
public class VoiceActivity extends com.yunke.shenlanvoice.activity.BaseImmActivity implements android.view.View$OnClickListener {
    private com.yunke.shenlanvoice.weight.AudioView audioView;
    private android.widget.ImageView mIvBack;
    private android.widget.ImageView mIvLuyin;
    private android.widget.ImageView mIvShanchu;
    private android.widget.ImageView mTvBaocun;
    private android.widget.TextView mTvLishi;
    private android.widget.TextView mTvTime;
    private android.widget.TextView mTvTitle;
    private android.os.Handler mainHandler;
    private com.yunke.shenlanvoice.weight.PublicPopup popup;
    private android.telephony.PhoneStateListener stateListener;
    private android.telephony.TelephonyManager telephonyManager;

    public VoiceActivity()
    {
        this.stateListener = 0;
        this.popup = 0;
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    static synthetic void access$000(com.yunke.shenlanvoice.activity.VoiceActivity p0)
    {
        p0.resumeRecord();
        return;
    }

    static synthetic void access$100(com.yunke.shenlanvoice.activity.VoiceActivity p0)
    {
        p0.pasueRecord();
        return;
    }

    static synthetic void access$200(com.yunke.shenlanvoice.activity.VoiceActivity p0)
    {
        p0.recordClick();
        return;
    }

    static synthetic android.widget.TextView access$300(com.yunke.shenlanvoice.activity.VoiceActivity p0)
    {
        return p0.mTvTime;
    }

    static synthetic com.yunke.shenlanvoice.weight.AudioView access$400(com.yunke.shenlanvoice.activity.VoiceActivity p0)
    {
        return p0.audioView;
    }

    static synthetic void access$500(com.yunke.shenlanvoice.activity.VoiceActivity p0)
    {
        p0.deleVoiceRecord();
        return;
    }

    static synthetic void access$600(com.yunke.shenlanvoice.activity.VoiceActivity p0)
    {
        p0.stopRecorder();
        return;
    }

    static synthetic android.os.Handler access$700(com.yunke.shenlanvoice.activity.VoiceActivity p0)
    {
        return p0.mainHandler;
    }

    private void deleVoiceRecord()
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.sendRecordBtnToWidget(3);
        this.stopRecorder();
        return;
    }

    private void deleluyin()
    {
        this.showDialog("您确认删除录音吗？", "删除", 10);
        return;
    }

    private void enterTheRecordingList()
    {
        int v0_0 = this.stateListener;
        if (v0_0 != 0) {
            this.telephonyManager.listen(v0_0, 0);
        }
        if (!com.yunke.shenlanvoice.Utils.RecordUtils.isIdle()) {
            this.showDialog("您确认放弃录音吗？", "确定", 30);
        } else {
            this.startActivityForResult(new android.content.Intent(this, com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity), 0);
        }
        return;
    }

    private void getReceiver(android.content.Intent p8)
    {
        boolean v8_2 = p8.getStringExtra("start");
        if (!android.text.TextUtils.equals(v8_2, "start")) {
            if (android.text.TextUtils.equals(v8_2, "stop")) {
                this.saveRecord();
            }
        } else {
            com.yunke.shenlanvoice.http.PhoneUtil.getInstance().vibrator(this, 200, 10);
            com.yunke.shenlanvoice.Utils.UIAppManager.finishSingleActivity();
            this.startRecord();
            this.moveTaskToBack(1);
        }
        return;
    }

    private void initRecordEvent()
    {
        if (!com.yunke.shenlanvoice.Utils.RecordUtils.isRecord()) {
            if (!com.yunke.shenlanvoice.Utils.RecordUtils.isPause()) {
                this.mIvLuyin.setImageResource(2131492867);
                android.widget.TextView v0_7 = this.mTvTime;
                if (v0_7 != null) {
                    v0_7.setText("00:00");
                }
            } else {
                this.mIvLuyin.setImageResource(2131492867);
            }
        } else {
            this.mIvLuyin.setImageResource(2131492873);
        }
        com.yunke.shenlanvoice.Utils.RecordUtils.registerDataCallback(new com.yunke.shenlanvoice.activity.VoiceActivity$3(this));
        return;
    }

    private void pasueRecord()
    {
        this.mIvLuyin.setImageResource(2131492867);
        com.yunke.shenlanvoice.Utils.RecordUtils.pauseRecord();
        return;
    }

    private void pushStartRecorder(android.content.Intent p3)
    {
        int v3_1 = p3.getIntExtra("recording", -1);
        if (v3_1 != 1) {
            if (v3_1 == 0) {
                this.saveRecord();
            }
        } else {
            this.requestPermission();
        }
        return;
    }

    private void recordClick()
    {
        boolean v0_1 = new String[1];
        v0_1[0] = new StringBuilder().append("打印下录音的状态").append(com.yunke.shenlanvoice.Utils.RecordUtils.getRecordState()).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        if (!com.yunke.shenlanvoice.Utils.RecordUtils.isRecord()) {
            if (!com.yunke.shenlanvoice.Utils.RecordUtils.isPause()) {
                this.startRecord();
                this.setPhoneStateListener();
            } else {
                this.resumeRecord();
            }
        } else {
            this.pasueRecord();
        }
        return;
    }

    private void requestPermission()
    {
        com.hjq.permissions.XXPermissions.with(this).permission("android.permission.RECORD_AUDIO").permission("android.permission.WRITE_EXTERNAL_STORAGE").permission("android.permission.READ_EXTERNAL_STORAGE").permission("android.permission.READ_PHONE_STATE").request(new com.yunke.shenlanvoice.activity.VoiceActivity$2(this));
        return;
    }

    private void resumeRecord()
    {
        this.mIvLuyin.setImageResource(2131492873);
        com.yunke.shenlanvoice.Utils.RecordUtils.resumeRecord();
        return;
    }

    private void setPhoneStateListener()
    {
        this.telephonyManager = ((android.telephony.TelephonyManager) this.getSystemService("phone"));
        if (this.stateListener == null) {
            this.stateListener = new com.yunke.shenlanvoice.activity.VoiceActivity$1(this);
        }
        com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"通话状态监听 注册"}));
        this.telephonyManager.listen(this.stateListener, 0);
        this.telephonyManager.listen(this.stateListener, 32);
        return;
    }

    private void showDialog(String p3, String p4, int p5)
    {
        if ((com.yunke.shenlanvoice.Utils.RecordUtils.isRecord()) || (com.yunke.shenlanvoice.Utils.RecordUtils.isPause())) {
            int v3_2 = new com.yunke.shenlanvoice.weight.PublicPopup(this).setTitle("").setContent(p3).setSubmitText(p4);
            this.popup = v3_2;
            v3_2.setListner(new com.yunke.shenlanvoice.activity.VoiceActivity$4(this, p5));
            this.popup.showPublicPop();
            com.yunke.shenlanvoice.Utils.RecordUtils.setIsShowActivity(1);
        }
        return;
    }

    private void startRecord()
    {
        this.mIvLuyin.setImageResource(2131492873);
        com.yunke.shenlanvoice.Utils.RecordUtils.startRecord();
        com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"startRecord , 准备启动时间同步"}));
        return;
    }

    private void stopRecorder()
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.stopRecord();
        this.mIvLuyin.setImageResource(2131492867);
        com.yunke.shenlanvoice.weight.AudioView v0_1 = this.mTvTime;
        if (v0_1 != null) {
            v0_1.setText("00:00");
        }
        com.yunke.shenlanvoice.weight.AudioView v0_2 = this.audioView;
        if (v0_2 != null) {
            v0_2.setWaveData(0);
        }
        return;
    }

    protected void initData()
    {
        this.mTvTitle.setText("现场录音");
        this.mTvLishi.setText("录音列表");
        this.pushStartRecorder(this.getIntent());
        this.getReceiver(this.getIntent());
        return;
    }

    public void initImmersionBar()
    {
        com.gyf.immersionbar.ImmersionBar.with(this).titleBar(2131231120).statusBarDarkFont(1).init();
        return;
    }

    protected void initView()
    {
        super.initView();
        com.yunke.shenlanvoice.weight.AudioView v0_17 = ((android.widget.ImageView) this.findViewById(2131230926));
        this.mIvBack = v0_17;
        v0_17.setOnClickListener(this);
        com.yunke.shenlanvoice.weight.AudioView v0_1 = ((android.widget.TextView) this.findViewById(2131231151));
        this.mTvLishi = v0_1;
        v0_1.setOnClickListener(this);
        com.yunke.shenlanvoice.weight.AudioView v0_4 = ((android.widget.ImageView) this.findViewById(2131230932));
        this.mIvShanchu = v0_4;
        v0_4.setOnClickListener(this);
        this.mTvTime = ((android.widget.TextView) this.findViewById(2131230817));
        com.yunke.shenlanvoice.weight.AudioView v0_10 = ((android.widget.ImageView) this.findViewById(2131230927));
        this.mIvLuyin = v0_10;
        v0_10.setOnClickListener(this);
        com.yunke.shenlanvoice.weight.AudioView v0_14 = ((android.widget.ImageView) this.findViewById(2131231134));
        this.mTvBaocun = v0_14;
        v0_14.setOnClickListener(this);
        this.mIvLuyin.setImageResource(2131492867);
        this.mIvLuyin.setTag(Integer.valueOf(2131492867));
        this.mTvTitle = ((android.widget.TextView) this.findViewById(2131231160));
        this.mTvLishi.setVisibility(0);
        this.audioView = ((com.yunke.shenlanvoice.weight.AudioView) this.findViewById(2131230800));
        return;
    }

    public boolean isImmersionBarEnabled()
    {
        return 0;
    }

    public boolean isTelephonyCalling()
    {
        int v0_3 = ((android.telephony.TelephonyManager) this.getSystemService("phone"));
        int v2 = 1;
        if ((2 != v0_3.getCallState()) && (1 != v0_3.getCallState())) {
            v2 = 0;
        }
        return v2;
    }

    public void onClick(android.view.View p3)
    {
        int v3_1 = p3.getId();
        if (v3_1 != 2131230926) {
            if (v3_1 != 2131231151) {
                if (v3_1 != 2131230932) {
                    if (v3_1 != 2131230927) {
                        if (v3_1 == 2131231134) {
                            this.saveRecord();
                        }
                    } else {
                        this.requestPermission();
                    }
                } else {
                    this.deleluyin();
                }
            } else {
                this.enterTheRecordingList();
            }
        } else {
            if (!com.yunke.shenlanvoice.Utils.RecordUtils.isIdle()) {
                this.showDialog("是否放弃保存录音？", "确定", 20);
            } else {
                this.finish();
            }
        }
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        android.telephony.PhoneStateListener v0 = this.stateListener;
        if (v0 != null) {
            this.telephonyManager.listen(v0, 0);
        }
        return;
    }

    public boolean onKeyDown(int p2, android.view.KeyEvent p3)
    {
        if (p2 == 4) {
            if (!com.yunke.shenlanvoice.Utils.RecordUtils.isIdle()) {
                this.showDialog("是否放弃保存录音？", "确定", 20);
            } else {
                this.finish();
            }
        }
        return 0;
    }

    protected void onNewIntent(android.content.Intent p1)
    {
        super.onNewIntent(p1);
        this.pushStartRecorder(p1);
        this.getReceiver(p1);
        return;
    }

    protected void onPause()
    {
        super.onPause();
        com.yunke.shenlanvoice.Utils.RecordUtils.unregisterDataCallback();
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.initRecordEvent();
        return;
    }

    public void saveRecord()
    {
        com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"点击保存的数据 --- saveRecord"}));
        this.stopRecorder();
        android.telephony.PhoneStateListener v0_2 = this.stateListener;
        if (v0_2 != null) {
            this.telephonyManager.listen(v0_2, 0);
        }
        return;
    }

    protected int setContentView()
    {
        return 2131427371;
    }
}
