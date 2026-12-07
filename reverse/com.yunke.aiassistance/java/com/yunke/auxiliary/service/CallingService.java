package com.yunke.auxiliary.service;
public class CallingService extends android.app.Service {
    private static final long ASR_RETRY_DELAY_MS = 500;
    private static final String CHANNEL_ID = "channel_calling";
    private static final int MAX_ASR_RETRY_COUNT = 3;
    public static final String TAG = "CallingService";
    private int asrStartRetryCount;
    private int asrTokenRetryCount;
    private com.yunke.auxiliary.bean.CallStatusEnum callStatus;
    private long connectedTime;
    private com.yunke.auxiliary.http.bean.CustomerBean currCustomerBean;
    private String currPhone;
    private com.yunke.phonebridge.sdk.AudioDataListener downlinkAudioListener;
    private boolean isAsrPaused;
    private boolean isStartListening;
    private com.yunke.auxiliary.bean.CallTypeEnum mCallType;
    private android.os.CountDownTimer mCountTime;
    private com.yunke.auxiliary.speech.SpeechToText mDownlinkAsrClient;
    private com.yunke.auxiliary.speech.SpeechToTextManager mDownlinkAsrManager;
    private final java.util.concurrent.ExecutorService mExecutorService;
    private android.os.Handler mMainHandler;
    private android.telecom.TelecomManager mTelecomManager;
    private com.yunke.auxiliary.speech.SpeechToText mUplinkAsrClient;
    private com.yunke.auxiliary.speech.SpeechToTextManager mUplinkAsrManager;
    private com.yunke.auxiliary.model.CallingViewModel mViewModel;
    private android.os.Handler mWorkHandler;
    private android.os.HandlerThread mWorkHandlerThread;
    private com.yunke.auxiliary.http.bean.MetadataBean metadataBean;
    private long startAsrTime;
    private com.yunke.phonebridge.sdk.AudioDataListener uplinkAudioListener;
    private String userId;
    private String userName;
    private String userPhone;

    public static synthetic void $r8$lambda$4wW05izJmT8H9ooeGgAGyAuaT_c(com.yunke.auxiliary.service.CallingService p0, String p1, String p2)
    {
        p0.lambda$handleDownlinkResult$16(p1, p2);
        return;
    }

    public static synthetic void $r8$lambda$C5Rl-CyEJOI0mbd8Z195XRhFl34(com.yunke.auxiliary.service.CallingService p0)
    {
        p0.lambda$disconnect$10();
        return;
    }

    public static synthetic void $r8$lambda$C9AuyzDvn0x60-EjAn2VjUelLTk(com.yunke.auxiliary.service.CallingService p0, Boolean p1)
    {
        p0.lambda$setListenerLiveData$6(p1);
        return;
    }

    public static synthetic void $r8$lambda$EcPu8GYg57PBarjYVt3VsJsxi6U(com.yunke.auxiliary.service.CallingService p0, com.yunke.auxiliary.http.bean.AnalysisResultBean p1)
    {
        p0.lambda$setListenerLiveData$2(p1);
        return;
    }

    public static synthetic void $r8$lambda$GVULO72syNDQbKnBr8ZjKYhNC1I(com.yunke.auxiliary.service.CallingService p0)
    {
        p0.lambda$callConnected$9();
        return;
    }

    public static synthetic void $r8$lambda$GaBWlMLHm3IUDKPrMEqhZwUSZmc(com.yunke.auxiliary.service.CallingService p0)
    {
        p0.lambda$endCall$13();
        return;
    }

    public static synthetic void $r8$lambda$Iu-Mhd2ISSkpMQdsV5-_VlCzZbY(com.yunke.auxiliary.service.CallingService p0, String p1)
    {
        p0.lambda$setListenerLiveData$3(p1);
        return;
    }

    public static synthetic void $r8$lambda$J2SLKxaGBeWYvn9ODalzWet1SWk(com.yunke.auxiliary.service.CallingService p0, String p1, Runnable p2, String p3, Runnable p4)
    {
        p0.lambda$errorMessageTips$15(p1, p2, p3, p4);
        return;
    }

    public static synthetic void $r8$lambda$MP6WP5Czk43PYHmzlVoBZVYtwps(com.yunke.auxiliary.service.CallingService p0)
    {
        p0.lambda$initCallingData$7();
        return;
    }

    public static synthetic void $r8$lambda$N6vrEW6jCdrPUsjuUC30FNanJtU(com.yunke.auxiliary.service.CallingService p0)
    {
        p0.lambda$handleAsrError$20();
        return;
    }

    public static synthetic void $r8$lambda$OWtN9itkL31LQm8TXWyPenasOHA(com.yunke.auxiliary.service.CallingService p0, boolean p1)
    {
        p0.lambda$disconnect$11(p1);
        return;
    }

    public static synthetic void $r8$lambda$RFOb6Ccdi9-3PQk0-CD7zdz1WBg(com.yunke.auxiliary.service.CallingService p0)
    {
        p0.lambda$endCall$12();
        return;
    }

    public static synthetic void $r8$lambda$TJ372yKC8816edvQ8eoGuJ5ssw0(com.yunke.auxiliary.service.CallingService p0, com.yunke.auxiliary.http.bean.MetadataBean p1)
    {
        p0.lambda$setListenerLiveData$5(p1);
        return;
    }

    public static synthetic void $r8$lambda$_cS5uazSLP5fCOSXjxOQeKe2x0I(com.yunke.auxiliary.service.CallingService p0, com.yunke.auxiliary.http.bean.CustomerBean p1)
    {
        p0.lambda$setListenerLiveData$4(p1);
        return;
    }

    public static synthetic void $r8$lambda$h1ZeFHuA2PUhPqlS1U1GANPwP70(com.yunke.auxiliary.service.CallingService p0)
    {
        p0.setCustomer();
        return;
    }

    public static synthetic void $r8$lambda$jVR8BLyZKkZkkWr-G5P8tLS7few(com.yunke.auxiliary.service.CallingService p0)
    {
        p0.lambda$handleAsrError$19();
        return;
    }

    public static synthetic void $r8$lambda$oppS8xBoLjHAIF4tjvpPf_nixW8(com.yunke.auxiliary.service.CallingService p0)
    {
        p0.lambda$callConnected$8();
        return;
    }

    public static synthetic void $r8$lambda$qBurac7pkhgdIID41WVoj5zye80(com.yunke.auxiliary.service.CallingService p0)
    {
        p0.startRecordingWithRetry();
        return;
    }

    public static synthetic void $r8$lambda$zrGvP4-KsjJHgC8JTCzC3_AjlyY(com.yunke.auxiliary.service.CallingService p0, String p1)
    {
        p0.lambda$onUplinkResult$17(p1);
        return;
    }

    static bridge synthetic com.yunke.auxiliary.bean.CallStatusEnum -$$Nest$fgetcallStatus(com.yunke.auxiliary.service.CallingService p0)
    {
        return p0.callStatus;
    }

    static bridge synthetic long -$$Nest$fgetconnectedTime(com.yunke.auxiliary.service.CallingService p2)
    {
        return p2.connectedTime;
    }

    static bridge synthetic com.yunke.auxiliary.speech.SpeechToText -$$Nest$fgetmDownlinkAsrClient(com.yunke.auxiliary.service.CallingService p0)
    {
        return p0.mDownlinkAsrClient;
    }

    static bridge synthetic com.yunke.auxiliary.speech.SpeechToText -$$Nest$fgetmUplinkAsrClient(com.yunke.auxiliary.service.CallingService p0)
    {
        return p0.mUplinkAsrClient;
    }

    static bridge synthetic void -$$Nest$fputconnectedTime(com.yunke.auxiliary.service.CallingService p0, long p1)
    {
        p0.connectedTime = p1;
        return;
    }

    static bridge synthetic void -$$Nest$mhandleAsrError(com.yunke.auxiliary.service.CallingService p0, String p1, com.yunke.auxiliary.bean.CodeEnum p2, String p3)
    {
        p0.handleAsrError(p1, p2, p3);
        return;
    }

    static bridge synthetic void -$$Nest$mhandleDownlinkKeyword(com.yunke.auxiliary.service.CallingService p0, String p1, java.util.List p2)
    {
        p0.handleDownlinkKeyword(p1, p2);
        return;
    }

    static bridge synthetic void -$$Nest$mhandleDownlinkResult(com.yunke.auxiliary.service.CallingService p0, String p1, boolean p2, String p3)
    {
        p0.handleDownlinkResult(p1, p2, p3);
        return;
    }

    static bridge synthetic void -$$Nest$monUplinkResult(com.yunke.auxiliary.service.CallingService p0, String p1, boolean p2)
    {
        p0.onUplinkResult(p1, p2);
        return;
    }

    static bridge synthetic void -$$Nest$msetConnectTime(com.yunke.auxiliary.service.CallingService p0)
    {
        p0.setConnectTime();
        return;
    }

    public CallingService()
    {
        this.callStatus = com.yunke.auxiliary.bean.CallStatusEnum.DISCONNECT;
        this.isStartListening = 0;
        this.currPhone = "";
        this.userPhone = "";
        this.userName = "";
        this.userId = "";
        this.mCallType = com.yunke.auxiliary.bean.CallTypeEnum.DIAL;
        this.connectedTime = 0;
        this.startAsrTime = 0;
        this.mExecutorService = java.util.concurrent.Executors.newCachedThreadPool();
        this.isAsrPaused = 0;
        this.asrTokenRetryCount = 0;
        this.asrStartRetryCount = 0;
        return;
    }

    private void callConnected(String p5)
    {
        this.currPhone = p5;
        if (this.callStatus != com.yunke.auxiliary.bean.CallStatusEnum.CONNECT) {
            com.yunke.auxiliary.service.CallingDataManage.clearData();
            this.metadataBean = 0;
            com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda14 v0_16 = com.yunke.auxiliary.bean.CallStatusEnum.CONNECT;
            this.callStatus = v0_16;
            this.asrTokenRetryCount = 0;
            this.asrStartRetryCount = 0;
            this.isAsrPaused = 0;
            try {
                com.yunke.auxiliary.util.WindowManage.setCallStatus(v0_16);
            } catch (com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda14 v0_1) {
                com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("WindowManage.setCallStatus failed: ").append(v0_1.getMessage()).toString());
            }
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("callConnected  接听电话 phone=").append(p5).append(" mCallType=").append(this.mCallType).append("  time=").append(System.currentTimeMillis()).toString());
            this.destroySpeech();
            this.initSpeechToText();
            this.initPhoneBridge();
            this.mExecutorService.execute(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda13(this));
            this.mExecutorService.execute(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda14(this));
            return;
        } else {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", "callConnected  已经是接听状态，可能收到重复广播");
            return;
        }
    }

    private boolean checkCaptureAudioOutputPermission()
    {
        if (androidx.core.content.ContextCompat.checkSelfPermission(this, "android.permission.CAPTURE_AUDIO_OUTPUT") != 0) {
            com.yunke.auxiliary.util.LogUtil.w("PermissionCheck", "未获得 CAPTURE_AUDIO_OUTPUT 权限");
            return 0;
        } else {
            com.yunke.auxiliary.util.LogUtil.i("PermissionCheck", "已获得 CAPTURE_AUDIO_OUTPUT 权限");
            return 1;
        }
    }

    private void destroySpeech()
    {
        com.yunke.auxiliary.speech.SpeechToTextManager v0_0 = this.mDownlinkAsrManager;
        if (v0_0 != null) {
            v0_0.destroy();
            this.mDownlinkAsrManager = 0;
        }
        com.yunke.auxiliary.speech.SpeechToTextManager v0_1 = this.mUplinkAsrManager;
        if (v0_1 != null) {
            v0_1.destroy();
            this.mUplinkAsrManager = 0;
        }
        this.mDownlinkAsrClient = 0;
        this.mUplinkAsrClient = 0;
        return;
    }

    private void disconnect(boolean p5)
    {
        this.metadataBean = 0;
        String v1_9 = com.yunke.auxiliary.bean.CallStatusEnum.DISCONNECT;
        this.callStatus = v1_9;
        try {
            com.yunke.auxiliary.util.WindowManage.setCallStatus(v1_9);
            com.yunke.auxiliary.util.WindowManage.hideInsufficientBalanceHint();
        } catch (String v1_17) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("WindowManage.setCallStatus(disconnect) failed: ").append(v1_17.getMessage()).toString());
        }
        this.destroySpeech();
        try {
            if (this.downlinkAudioListener == null) {
                if (this.uplinkAudioListener != null) {
                    com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE.unregisterCallback(this.uplinkAudioListener);
                }
                com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE.stopRecording();
                com.elvishew.xlog.XLog$Log.d("CallingService", "stopRecording!!!");
            } else {
                com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE.unregisterCallback(this.downlinkAudioListener);
            }
        } catch (String v1_8) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("stopRecording 异常: ").append(v1_8.getMessage()).toString());
        }
        this.mExecutorService.execute(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda9(this, p5));
        return;
    }

    private void endCall()
    {
        this.mExecutorService.execute(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda23(this));
        return;
    }

    private void ensureAudioListenerRegistered()
    {
        if (this.downlinkAudioListener == null) {
            this.downlinkAudioListener = new com.yunke.auxiliary.service.CallingService$2(this);
        }
        if (this.uplinkAudioListener == null) {
            this.uplinkAudioListener = new com.yunke.auxiliary.service.CallingService$3(this);
        }
        try {
            com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE.registerCallback(this.downlinkAudioListener);
            com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE.registerCallback(this.uplinkAudioListener);
            return;
        } catch (String v0_3) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("注册音频回调失败: ").append(v0_3.getMessage()).toString());
            return;
        }
    }

    private void errorMessageTips(String p8, Runnable p9, String p10, Runnable p11)
    {
        this.mWorkHandler.postDelayed(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda20(this, p8, p9, p10, p11), 1000);
        return;
    }

    private void getCustomer(String p2)
    {
        if ((p2 != null) && (!p2.isEmpty())) {
            com.yunke.auxiliary.model.CallingViewModel v0_1 = this.mViewModel;
            if (v0_1 != null) {
                v0_1.getPlanCustomer(p2);
            }
        }
        return;
    }

    private void getUserInfo()
    {
        this.userPhone = com.yunke.auxiliary.util.AccountUtil.getUserPhone();
        this.userName = com.yunke.auxiliary.util.AccountUtil.getUserName();
        this.userId = com.yunke.auxiliary.util.AccountUtil.getUserId();
        return;
    }

    private void handleAsrError(String p9, com.yunke.auxiliary.bean.CodeEnum p10, String p11)
    {
        if (p10 != null) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder().append(p9).append(" ASR error: code=").append(p10).append(" msg=").append(p11).toString());
            String v0_6 = com.yunke.auxiliary.service.CallingService$6.$SwitchMap$com$yunke$auxiliary$bean$CodeEnum[p10.ordinal()];
            if (v0_6 == 1) {
                com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder().append(p9).append(" 初始化失败,重新初始化  ").toString());
                return;
            } else {
                if (v0_6 == 2) {
                    com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder().append(p9).append(" asr token失败 message=").append(p11).append(", retryCount=").append(this.asrTokenRetryCount).toString());
                    String v10_20 = this.asrTokenRetryCount;
                    if (v10_20 >= 3) {
                        com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder().append(p9).append(" ASR token重试次数超限，停止重试").toString());
                        return;
                    } else {
                        this.asrTokenRetryCount = (v10_20 + 1);
                        this.mMainHandler.postDelayed(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda17(this), 500);
                        return;
                    }
                } else {
                    if (v0_6 == 3) {
                        com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder().append(p9).append(" 启动失败 ").append(p11).append(", retryCount=").append(this.asrStartRetryCount).toString());
                        String v10_35 = this.asrStartRetryCount;
                        if (v10_35 >= 3) {
                            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder().append(p9).append(" ASR启动重试次数超限，停止重试").toString());
                            return;
                        } else {
                            this.asrStartRetryCount = (v10_35 + 1);
                            this.mMainHandler.postDelayed(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda18(this), 500);
                            return;
                        }
                    } else {
                        if (v0_6 == 4) {
                            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder().append(p9).append(" 启动失败 ").append(p11).toString());
                            com.yunke.auxiliary.AuxiliaryUtil.setOpenAI(0);
                            this.mMainHandler.post(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda16());
                            return;
                        } else {
                            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder().append(p9).append(" 语音识别错误，code=").append(p10).toString());
                            return;
                        }
                    }
                }
            }
        } else {
            return;
        }
    }

    private void handleDownlinkKeyword(String p3, java.util.List p4)
    {
        com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("handleDownlinkKeyword itemId=").append(p3).append(" keywords=").append(p4).toString());
        if ((p4 != null) && (!p4.isEmpty())) {
            this.mMainHandler.post(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda11(p3, p4));
        }
        return;
    }

    private void handleDownlinkResult(String p5, boolean p6, String p7)
    {
        com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("handleDownlinkResult  result=").append(p5).append("   isFinal=").append(p6).append("  itemId=").append(p7).toString());
        this.asrTokenRetryCount = 0;
        this.asrStartRetryCount = 0;
        try {
            if (p6 == null) {
                if (this.startAsrTime == 0) {
                    this.startAsrTime = System.currentTimeMillis();
                    return;
                }
            } else {
                this.mMainHandler.post(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda10(this, p5, p7));
                return;
            }
        } catch (long v5_4) {
            v5_4.printStackTrace();
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("handleDownlinkResult  异常=").append(v5_4.getMessage()).toString());
        }
        return;
    }

    private void incomingCall()
    {
        this.mCallType = com.yunke.auxiliary.bean.CallTypeEnum.ACCEPT;
        this.initCallingData();
        return;
    }

    private void initCallingData()
    {
        com.yunke.auxiliary.util.LogUtil.w("CallingService", "initCallData  startCountTimerOnly (wait for CONNECT to start phone bridge)");
        this.mExecutorService.execute(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda15(this));
        return;
    }

    private void initCountTimer()
    {
        this.mCountTime = new com.yunke.auxiliary.service.CallingService$1(this, 9223372036854775807, 1000);
        return;
    }

    private void initData()
    {
        try {
            if (!com.yunke.auxiliary.AuxiliaryUtil.isAIAuxiliaryActive()) {
                com.yunke.auxiliary.util.LogUtil.w("CallingService", "initData skipped: feature disabled");
                this.stopSelf();
                return;
            }
        } catch (String v1_4) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("initData caught: ").append(v1_4.getMessage()).toString());
        }
        if (this.mTelecomManager == null) {
            this.mTelecomManager = ((android.telecom.TelecomManager) this.getSystemService("telecom"));
        }
        if (this.mViewModel == null) {
            this.mViewModel = new com.yunke.auxiliary.model.CallingViewModel();
            this.setListenerLiveData();
            this.mViewModel.getAiAuxiliaryApiKey();
            this.initPhoneBridge();
        }
        this.getUserInfo();
        return;
    }

    private void initPhoneBridge()
    {
        try {
            com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE.init(this.getApplicationContext());
            this.ensureAudioListenerRegistered();
            com.yunke.auxiliary.util.LogUtil.w("CallingService", "initPhoneBridge 完成");
            return;
        } catch (String v1_5) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("initPhoneBridge 异常: ").append(v1_5.getMessage()).toString());
            return;
        }
    }

    private void initSpeechToText()
    {
        try {
            this.startAsrTime = 0;
            com.yunke.auxiliary.speech.SpeechToTextManager v1_2 = this.mViewModel;
        } catch (com.yunke.auxiliary.speech.SpeechToTextManager v1_4) {
            v1_4.printStackTrace();
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("获取语音识别initSpeechToText()     异常:").append(v1_4.getMessage()).toString());
            return;
        }
        if (v1_2 != null) {
            v1_2.clearAsrList();
        }
        com.yunke.auxiliary.speech.SpeechToTextManager v1_1;
        com.yunke.auxiliary.speech.SpeechToTextManager v1_6 = this.mViewModel;
        if (v1_6 == null) {
            v1_1 = "";
        } else {
            v1_1 = v1_6.getApiKey();
        }
        if (this.mDownlinkAsrClient == null) {
            this.mDownlinkAsrClient = new com.yunke.auxiliary.speech.YunkeMeteringAsrClient();
        }
        com.yunke.auxiliary.util.LogUtil.w("CallingService", "callConnected  初始化语音识别  initSpeechToText");
        if (this.mDownlinkAsrManager != null) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", "获取语音识别initSpeechToText()     mDownlinkAsrManager != null  ");
        } else {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", "获取语音识别initSpeechToText()     初始化  mDownlinkAsrManager    ");
            com.yunke.auxiliary.service.CallingService$5 v2_8 = new com.yunke.auxiliary.speech.SpeechToTextManager(this, this.mDownlinkAsrClient);
            this.mDownlinkAsrManager = v2_8;
            v2_8.initSpeechToText(v1_1, 4);
            this.mDownlinkAsrManager.setSpeechListener(new com.yunke.auxiliary.service.CallingService$4(this));
            this.isStartListening = 0;
        }
        if (this.mUplinkAsrClient == null) {
            this.mUplinkAsrClient = new com.yunke.auxiliary.speech.YunkeMeteringAsrClient();
        }
        if (this.mUplinkAsrManager == null) {
            com.yunke.auxiliary.service.CallingService$5 v2_16 = new com.yunke.auxiliary.speech.SpeechToTextManager(this, this.mUplinkAsrClient);
            this.mUplinkAsrManager = v2_16;
            v2_16.initSpeechToText(v1_1, 4);
            this.mUplinkAsrManager.setSpeechListener(new com.yunke.auxiliary.service.CallingService$5(this));
        }
        this.startListening();
        return;
    }

    private synthetic void lambda$callConnected$8()
    {
        try {
            com.yunke.auxiliary.util.WindowManage.setCallType(this.mCallType);
            com.yunke.auxiliary.util.WindowManage.showAuxiliaryWindow(com.yunke.auxiliary.AuxiliaryUtil.getContext());
        } catch (android.os.Handler v0_6) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("showAuxiliaryWindow failed: ").append(v0_6.getMessage()).toString());
        }
        this.mMainHandler.postDelayed(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda21(this), 200);
        return;
    }

    private synthetic void lambda$callConnected$9()
    {
        this.mMainHandler.post(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda8(this));
        return;
    }

    private synthetic void lambda$disconnect$10()
    {
        com.yunke.auxiliary.util.WindowManage.dismissAll();
        this.currCustomerBean = 0;
        com.yunke.auxiliary.util.YunkeUtil.INSTANCE.setPopWindowShow(com.yunke.auxiliary.AuxiliaryUtil.getContext(), 1);
        return;
    }

    private synthetic void lambda$disconnect$11(boolean p4)
    {
        this.mCountTime.cancel();
        if ((p4 == null) && (com.yunke.auxiliary.AuxiliaryUtil.isAIAuxiliaryActive())) {
            com.yunke.auxiliary.model.CallingViewModel v4_4 = this.mViewModel;
            if (v4_4 != null) {
                v4_4.saveAIAsr(this.currPhone);
                com.yunke.auxiliary.model.CallingViewModel v4_1 = this.mViewModel;
                v4_1.analysis(v4_1.getAnalysisChatList());
            }
        }
        this.mMainHandler.postDelayed(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda19(this), 1000);
        return;
    }

    private synthetic void lambda$endCall$12()
    {
        android.telecom.TelecomManager v0_0 = com.yunke.auxiliary.util.AppUtil.getPhoneType();
        if ((v0_0 != com.yunke.auxiliary.bean.PhoneBrandEnum.XIAOMI) && (v0_0 != com.yunke.auxiliary.bean.PhoneBrandEnum.MOTOROLA)) {
            com.yunke.auxiliary.util.YunkeUtil.endCall(this);
            return;
        } else {
            if (androidx.core.app.ActivityCompat.checkSelfPermission(this, "android.permission.ANSWER_PHONE_CALLS") == 0) {
                android.telecom.TelecomManager v0_2 = this.mTelecomManager;
                if ((v0_2 != null) && (v0_2.isInCall())) {
                    this.mTelecomManager.endCall();
                }
            }
            return;
        }
    }

    private synthetic void lambda$endCall$13()
    {
        this.mMainHandler.post(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda12(this));
        return;
    }

    static synthetic void lambda$errorMessageTips$14(String p1, Runnable p2, String p3, Runnable p4)
    {
        try {
            com.yunke.auxiliary.util.WindowManage.showMessageWindow(com.yunke.auxiliary.AuxiliaryUtil.getContext(), p1, p2, p3, p4);
            return;
        } catch (String v1_3) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("showMessageWindow failed: ").append(v1_3.getMessage()).toString());
            return;
        }
    }

    private synthetic void lambda$errorMessageTips$15(String p3, Runnable p4, String p5, Runnable p6)
    {
        this.mMainHandler.post(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda22(p3, p4, p5, p6));
        return;
    }

    private synthetic void lambda$handleAsrError$19()
    {
        if (this.callStatus == com.yunke.auxiliary.bean.CallStatusEnum.CONNECT) {
            com.yunke.auxiliary.model.CallingViewModel v0_1 = this.mViewModel;
            if (v0_1 != null) {
                v0_1.getAiAuxiliaryApiKey();
            }
        }
        return;
    }

    private synthetic void lambda$handleAsrError$20()
    {
        if (this.callStatus == com.yunke.auxiliary.bean.CallStatusEnum.CONNECT) {
            com.yunke.auxiliary.model.CallingViewModel v0_1 = this.mViewModel;
            if (v0_1 != null) {
                v0_1.getAiAuxiliaryApiKey();
                this.destroySpeech();
                this.initSpeechToText();
            }
        }
        return;
    }

    static synthetic void lambda$handleDownlinkKeyword$18(String p0, java.util.List p1)
    {
        com.yunke.auxiliary.util.WindowManage.updateChatKeywords(p0, p1);
        return;
    }

    private synthetic void lambda$handleDownlinkResult$16(String p14, String p15)
    {
        com.yunke.auxiliary.bean.ChatEnum v0_3 = new com.yunke.auxiliary.bean.ChatBean(p14, com.yunke.auxiliary.bean.ChatEnum.OTHER, 1);
        v0_3.setItemId(p15);
        com.yunke.auxiliary.util.WindowManage.addChatData(v0_3);
        com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("handleDownlinkResult  result=").append(p14).toString());
        if (this.mViewModel != null) {
            com.yunke.auxiliary.bean.ChatBean v15_5;
            com.yunke.auxiliary.bean.ChatBean v15_4 = this.metadataBean;
            if (v15_4 == null) {
                v15_5 = 0;
            } else {
                v15_5 = v15_4.getConversation_id();
            }
            this.mViewModel.sendMessage(p14, this.userId, this.userPhone, this.userName, v15_5);
            this.mViewModel.addAsrBean(new com.yunke.auxiliary.bean.AIAsrBean(this.startAsrTime, System.currentTimeMillis(), 1, p14));
            this.mViewModel.addAnalysisChat(new com.yunke.auxiliary.bean.ChatBean(p14, com.yunke.auxiliary.bean.ChatEnum.OTHER));
        }
        this.startAsrTime = 0;
        return;
    }

    private synthetic void lambda$initCallingData$7()
    {
        this.connectedTime = 0;
        this.mCountTime.start();
        return;
    }

    private synthetic void lambda$onUplinkResult$17(String p4)
    {
        this.mViewModel.addAnalysisChat(new com.yunke.auxiliary.bean.ChatBean(p4, com.yunke.auxiliary.bean.ChatEnum.ME));
        return;
    }

    static synthetic void lambda$setListenerLiveData$0(Boolean p0)
    {
        if ((p0) && (p0.booleanValue())) {
            com.yunke.auxiliary.util.WindowManage.sendEnd();
        }
        return;
    }

    static synthetic void lambda$setListenerLiveData$1(String p2)
    {
        if (p2 != null) {
            com.yunke.auxiliary.util.WindowManage.addChatData(new com.yunke.auxiliary.bean.ChatBean(p2, com.yunke.auxiliary.bean.ChatEnum.ME));
        }
        return;
    }

    private synthetic void lambda$setListenerLiveData$2(com.yunke.auxiliary.http.bean.AnalysisResultBean p2)
    {
        if (p2 != null) {
            String v0_0 = this.currPhone;
            if ((v0_0 != null) && (!v0_0.isEmpty())) {
                com.yunke.auxiliary.service.CallingDataManage.putData(this.currPhone, p2);
            }
        }
        return;
    }

    private synthetic void lambda$setListenerLiveData$3(String p3)
    {
        if (p3 != null) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("启动失败：").append(p3).toString());
            this.destroySpeech();
            com.yunke.auxiliary.AuxiliaryUtil.setOpenAI(0);
            this.mMainHandler.post(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda16());
        }
        return;
    }

    private synthetic void lambda$setListenerLiveData$4(com.yunke.auxiliary.http.bean.CustomerBean p1)
    {
        if (p1 != null) {
            this.currCustomerBean = p1;
            this.setCustomer();
        }
        return;
    }

    private synthetic void lambda$setListenerLiveData$5(com.yunke.auxiliary.http.bean.MetadataBean p1)
    {
        this.metadataBean = p1;
        return;
    }

    private synthetic void lambda$setListenerLiveData$6(Boolean p2)
    {
        if ((p2 != null) && ((p2.booleanValue()) && (this.callStatus == com.yunke.auxiliary.bean.CallStatusEnum.CONNECT))) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", "API Key 获取成功，重新初始化 ASR");
            this.destroySpeech();
            this.initSpeechToText();
        }
        return;
    }

    private void onNotification()
    {
        try {
            int v2_5 = new android.app.NotificationChannel("channel_calling", "AI实时辅助", 0);
            v2_5.enableLights(1);
            v2_5.setShowBadge(1);
            v2_5.setLockscreenVisibility(1);
            android.app.NotificationManager v5_1 = ((android.app.NotificationManager) this.getSystemService("notification"));
        } catch (android.app.Notification v0_1) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("通知栏错误:").append(v0_1).toString());
            return;
        }
        if (v5_1 != null) {
            v5_1.createNotificationChannel(v2_5);
        }
        this.startForeground(1, new androidx.core.app.NotificationCompat$Builder(this, "channel_calling").setChannelId("channel_calling").setSmallIcon(com.yunke.auxiliary.R$mipmap.ic_app_logo).setContentTitle("AI实时辅助").setContentText("AI实时辅助").setAutoCancel(1).setPriority(0).setOngoing(1).setDefaults(8).setOnlyAlertOnce(1).build());
        return;
    }

    private void onUplinkResult(String p3, boolean p4)
    {
        com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("onUplinkResult  result=").append(p3).append("   isFinal=").append(p4).toString());
        this.asrTokenRetryCount = 0;
        this.asrStartRetryCount = 0;
        try {
            if ((p4 != null) && (this.mViewModel != null)) {
                this.mMainHandler.post(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda0(this, p3));
                return;
            }
        } catch (String v3_1) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("onUplinkResult  异常=").append(v3_1.getMessage()).toString());
        }
        return;
    }

    private void outgoingCall()
    {
        this.mCallType = com.yunke.auxiliary.bean.CallTypeEnum.DIAL;
        this.initCallingData();
        return;
    }

    private void pauseSpeech()
    {
        com.yunke.auxiliary.util.LogUtil.w("CallingService", "pauseSpeech 开始暂停ASR识别");
        int v0_1 = this.mDownlinkAsrManager;
        if (v0_1 != 0) {
            v0_1.stopListening();
        }
        int v0_2 = this.mUplinkAsrManager;
        if (v0_2 != 0) {
            v0_2.stopListening();
        }
        this.isStartListening = 0;
        return;
    }

    private void resumeSpeech()
    {
        com.yunke.auxiliary.util.LogUtil.w("CallingService", "resumeSpeech 开始恢复ASR识别");
        if (this.callStatus == com.yunke.auxiliary.bean.CallStatusEnum.CONNECT) {
            this.initSpeechToText();
        }
        return;
    }

    private void setConnectTime()
    {
        try {
            com.yunke.auxiliary.util.WindowManage.setConnectTime(this.connectedTime);
        } catch (String v1_8) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("WindowManage.setConnectTime failed: ").append(v1_8.getMessage()).toString());
        }
        com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("setConnectTime connectedTime=").append(this.connectedTime).append(" ").toString());
        return;
    }

    private void setCustomer()
    {
        try {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("setCustomer: phone=").append(this.currPhone).append(", customerBean=").append(this.currCustomerBean).toString());
            com.yunke.auxiliary.util.WindowManage.setNumber(this.currPhone, this.currCustomerBean);
        } catch (String v1_4) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("WindowManage.setNumber failed: ").append(v1_4.getMessage()).toString());
        }
        this.setConnectTime();
        return;
    }

    private void setListenerLiveData()
    {
        androidx.lifecycle.MutableLiveData v0_0 = this.mViewModel;
        if (v0_0 != null) {
            v0_0.getChatEndLd().observeForever(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda1());
            this.mViewModel.getChatLd().observeForever(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda2());
            this.mViewModel.getResultLd().observeForever(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda3(this));
            this.mViewModel.getErrorLd().observeForever(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda4(this));
            this.mViewModel.getCustomerLd().observeForever(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda5(this));
            this.mViewModel.getMetadataLd().observeForever(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda6(this));
            this.mViewModel.getTokenLd().observeForever(new com.yunke.auxiliary.service.CallingService$$ExternalSyntheticLambda7(this));
            return;
        } else {
            return;
        }
    }

    private void startListening()
    {
        com.yunke.auxiliary.bean.CallStatusEnum v1_6;
        com.yunke.auxiliary.speech.SpeechToTextManager v0_5 = new StringBuilder("startListening()    是否正在通话=");
        if (this.callStatus != com.yunke.auxiliary.bean.CallStatusEnum.CONNECT) {
            v1_6 = 0;
        } else {
            v1_6 = 1;
        }
        com.yunke.auxiliary.util.LogUtil.w("CallingService", v0_5.append(v1_6).append("    isStartListening=").append(this.isStartListening).toString());
        if ((this.callStatus == com.yunke.auxiliary.bean.CallStatusEnum.CONNECT) && (!this.isStartListening)) {
            this.isStartListening = 1;
            com.yunke.auxiliary.speech.SpeechToTextManager v0_8 = this.mDownlinkAsrManager;
            if (v0_8 != null) {
                v0_8.startListening();
            }
            com.yunke.auxiliary.speech.SpeechToTextManager v0_9 = this.mUplinkAsrManager;
            if (v0_9 != null) {
                v0_9.startListening();
            }
        }
        return;
    }

    private void startRecordingWithRetry()
    {
        String v0_0 = android.os.SystemClock.elapsedRealtime();
        while (this.callStatus == com.yunke.auxiliary.bean.CallStatusEnum.CONNECT) {
            if ((android.os.SystemClock.elapsedRealtime() - v0_0) <= 10000) {
                try {
                    if (com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE.startRecording(12, 4, 16000)) {
                        com.elvishew.xlog.XLog$Log.d("CallingService", "startRecordingWithRetry 成功");
                        break;
                    }
                    android.os.SystemClock.sleep(1000);
                } catch (long v2_2) {
                    com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("startRecordingWithRetry 异常: ").append(v2_2.getMessage()).toString());
                }
            } else {
                com.yunke.auxiliary.util.LogUtil.w("CallingService", "startRecordingWithRetry 超时，放弃");
                break;
            }
        }
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onCreate()
    {
        super.onCreate();
        try {
            if (com.yunke.auxiliary.AuxiliaryUtil.isInitialized()) {
                if (!com.yunke.auxiliary.AuxiliaryUtil.isAIAuxiliaryActive()) {
                    com.yunke.auxiliary.util.LogUtil.w("CallingService", "CallingService onCreate: feature disabled, stopSelf()");
                    this.stopSelf();
                    return;
                }
            } else {
                com.yunke.auxiliary.AuxiliaryUtil.init(this.getApplicationContext());
            }
        } catch (String v1_0) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("CallingService onCreate guard caught: ").append(v1_0.getMessage()).toString());
        }
        this.mMainHandler = new android.os.Handler(this.getMainLooper());
        android.os.Handler v0_4 = new android.os.HandlerThread("CallingServiceWorkThread");
        this.mWorkHandlerThread = v0_4;
        v0_4.start();
        this.mWorkHandler = new android.os.Handler(this.mWorkHandlerThread.getLooper());
        this.initData();
        this.initCountTimer();
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        int v0_0 = this.mCountTime;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        try {
            if (this.downlinkAudioListener == null) {
                if (this.uplinkAudioListener != null) {
                    com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE.unregisterCallback(this.uplinkAudioListener);
                    this.uplinkAudioListener = 0;
                }
                com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE.stopRecording();
            } else {
                com.yunke.enterprisep.service.record.CallRecordBridgeMgr.INSTANCE.unregisterCallback(this.downlinkAudioListener);
                this.downlinkAudioListener = 0;
            }
        } catch (java.util.concurrent.ExecutorService v1_2) {
            com.yunke.auxiliary.util.LogUtil.w("CallingService", new StringBuilder("注销回调/停止录音异常: ").append(v1_2.getMessage()).toString());
        }
        java.util.concurrent.ExecutorService v1_7 = this.mWorkHandlerThread;
        if (v1_7 != null) {
            v1_7.quitSafely();
        }
        this.mExecutorService.shutdown();
        this.mTelecomManager = 0;
        this.destroySpeech();
        return;
    }

    public int onStartCommand(android.content.Intent p5, int p6, int p7)
    {
        this.onNotification();
        if ((p5 != 0) && (p5.getAction() != null)) {
            boolean v0_1;
            boolean v0_12 = p5.getAction();
            switch (v0_12.hashCode()) {
                case -1243052143:
                    if (!v0_12.equals("action_call_connected")) {
                        v0_1 = -1;
                    } else {
                        v0_1 = 3;
                    }
                    break;
                case -1239384824:
                    if (!v0_12.equals("action_outgoing_call")) {
                    } else {
                        v0_1 = 1;
                    }
                    break;
                case -229741545:
                    if (!v0_12.equals("action_call_reject")) {
                    } else {
                        v0_1 = 5;
                    }
                    break;
                case -138251147:
                    if (!v0_12.equals("action_asr_resume")) {
                    } else {
                        v0_1 = 8;
                    }
                    break;
                case 436235443:
                    if (!v0_12.equals("action_call_disconnected")) {
                    } else {
                        v0_1 = 4;
                    }
                    break;
                case 570172259:
                    if (!v0_12.equals("action_call_end")) {
                    } else {
                        v0_1 = 6;
                    }
                    break;
                case 1583419769:
                    if (!v0_12.equals("action_init")) {
                    } else {
                        v0_1 = 0;
                    }
                    break;
                case 1583739131:
                    if (!v0_12.equals("action_test")) {
                    } else {
                        v0_1 = 9;
                    }
                    break;
                case 1794691246:
                    if (!v0_12.equals("action_asr_pause")) {
                    } else {
                        v0_1 = 7;
                    }
                    break;
                case 2143657102:
                    if (!v0_12.equals("action_incoming_call")) {
                    } else {
                        v0_1 = 2;
                    }
                    break;
                default:
            }
            switch (v0_1) {
                case 0:
                    this.initData();
                    break;
                case 1:
                    this.getCustomer(p5.getStringExtra("intent_number"));
                    this.outgoingCall();
                    break;
                case 2:
                    this.getCustomer(p5.getStringExtra("intent_number"));
                    this.incomingCall();
                    break;
                case 3:
                    this.callConnected(p5.getStringExtra("intent_number"));
                    break;
                case 4:
                    this.disconnect(0);
                    break;
                case 5:
                    this.disconnect(1);
                    break;
                case 6:
                    if (android.os.Build$VERSION.SDK_INT >= 28) {
                        this.endCall();
                    }
                    break;
                case 7:
                    if (!com.yunke.auxiliary.AuxiliaryUtil.isExitConsumePoints()) {
                        this.pauseSpeech();
                        this.isAsrPaused = 1;
                    }
                    break;
                case 8:
                    if (this.isAsrPaused) {
                        this.resumeSpeech();
                        this.isAsrPaused = 0;
                    }
                    break;
                default:
            }
        }
        return super.onStartCommand(p5, p6, p7);
    }
}
