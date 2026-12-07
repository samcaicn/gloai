package com.yunke.module_auxiliary.service;
public class CallingService extends android.app.Service implements com.yunke.module_auxiliary.speech.SpeechTranscriberListener {
    private static final String CHANNEL_ID = "channel_calling";
    public static final String TAG = "CallingService";
    private String asrToken;
    private com.yunke.phonebridge.IAudioDataCallback audioDataCallback;
    private com.yunke.module_auxiliary.bean.CallStatusEnum callStatus;
    private long connectedTime;
    private java.util.List currFiledBeanList;
    private java.util.List currLabels;
    private String currPhone;
    private boolean isCallActive;
    private boolean isCallAssistantOn;
    private boolean isStartAudio;
    private boolean isStartListening;
    private String leadsId;
    private com.yunke.module_auxiliary.bean.CallTypeEnum mCallType;
    private android.os.CountDownTimer mCountTime;
    private final java.util.concurrent.ExecutorService mExecutorService;
    private android.os.Handler mMainHandler;
    private final android.content.ServiceConnection mServiceConnectionPhone;
    private com.yunke.module_auxiliary.speech.SpeechToTextManager mSpeechToTextManager;
    private android.telecom.TelecomManager mTelecomManager;
    private com.yunke.module_auxiliary.model.CallingViewModel mViewModel;
    private android.os.Handler mWorkHandler;
    private android.os.HandlerThread mWorkHandlerThread;
    private boolean openingRequested;
    private com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse openingResponse;
    private boolean openingShowing;
    private String openingTextCache;
    private com.yunke.phonebridge.IPhoneBridgeInterface phoneBridgeService;
    private String sEnterprisePackageName;
    private com.yunke.module_auxiliary.speech.SpeechToText speechToText;
    private long startAsrTime;
    private String userId;

    public CallingService()
    {
        this.callStatus = com.yunke.module_auxiliary.bean.CallStatusEnum.DISCONNECT;
        this.isStartListening = 0;
        this.isCallAssistantOn = 0;
        this.currPhone = "";
        this.userId = "";
        this.asrToken = "";
        this.mCallType = com.yunke.module_auxiliary.bean.CallTypeEnum.DIAL;
        this.currFiledBeanList = new java.util.ArrayList();
        this.currLabels = new java.util.ArrayList();
        this.openingRequested = 0;
        this.openingShowing = 0;
        this.isCallActive = 0;
        this.connectedTime = 0;
        this.startAsrTime = 0;
        this.mExecutorService = java.util.concurrent.Executors.newCachedThreadPool();
        this.mServiceConnectionPhone = new com.yunke.module_auxiliary.service.CallingService$3(this);
        return;
    }

    public static synthetic void A(com.yunke.module_auxiliary.service.CallingService p0, String p1)
    {
        p0.lambda$onTranscriberResult$24(p1);
        return;
    }

    public static synthetic void B(com.yunke.module_auxiliary.service.CallingService p0)
    {
        p0.lambda$endCall$21();
        return;
    }

    public static synthetic void C(com.yunke.module_auxiliary.service.CallingService p0, com.yunke.module_auxiliary.http.bean.AnalysisResultBean p1)
    {
        p0.lambda$setListenerLiveData$2(p1);
        return;
    }

    public static synthetic void D(com.yunke.module_auxiliary.service.CallingService p0)
    {
        p0.lambda$setListenerLiveData$4();
        return;
    }

    public static synthetic void E(com.yunke.module_auxiliary.service.CallingService p0, String p1, Runnable p2, String p3, Runnable p4)
    {
        p0.lambda$errorMessageTips$23(p1, p2, p3, p4);
        return;
    }

    public static bridge synthetic com.yunke.phonebridge.IAudioDataCallback F(com.yunke.module_auxiliary.service.CallingService p0)
    {
        return p0.audioDataCallback;
    }

    public static bridge synthetic com.yunke.module_auxiliary.bean.CallStatusEnum G(com.yunke.module_auxiliary.service.CallingService p0)
    {
        return p0.callStatus;
    }

    public static bridge synthetic long H(com.yunke.module_auxiliary.service.CallingService p2)
    {
        return p2.connectedTime;
    }

    public static bridge synthetic com.yunke.phonebridge.IPhoneBridgeInterface I(com.yunke.module_auxiliary.service.CallingService p0)
    {
        return p0.phoneBridgeService;
    }

    public static bridge synthetic com.yunke.module_auxiliary.speech.SpeechToText J(com.yunke.module_auxiliary.service.CallingService p0)
    {
        return p0.speechToText;
    }

    public static bridge synthetic void K(com.yunke.module_auxiliary.service.CallingService p0, com.yunke.phonebridge.IAudioDataCallback p1)
    {
        p0.audioDataCallback = p1;
        return;
    }

    public static bridge synthetic void L(com.yunke.module_auxiliary.service.CallingService p0, long p1)
    {
        p0.connectedTime = p1;
        return;
    }

    public static bridge synthetic void M(com.yunke.module_auxiliary.service.CallingService p1)
    {
        p1.isStartAudio = 0;
        return;
    }

    public static bridge synthetic void N(com.yunke.module_auxiliary.service.CallingService p0, com.yunke.phonebridge.IPhoneBridgeInterface p1)
    {
        p0.phoneBridgeService = p1;
        return;
    }

    public static bridge synthetic void O(com.yunke.module_auxiliary.service.CallingService p0)
    {
        p0.setConnectTime();
        return;
    }

    public static bridge synthetic void P(com.yunke.module_auxiliary.service.CallingService p0)
    {
        p0.startPhoneBridgeCustom();
        return;
    }

    public static synthetic void a()
    {
        com.yunke.module_auxiliary.service.CallingService.lambda$setListenerLiveData$3();
        return;
    }

    public static synthetic void b(com.yunke.module_auxiliary.service.CallingService p0)
    {
        p0.setCustomer();
        return;
    }

    private java.util.List buildConversationContext(java.util.List p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList(10);
        if ((p6 != null) && (!p6.isEmpty())) {
            int v1_2 = Math.max(0, (p6.size() - 10));
            while (v1_2 < p6.size()) {
                String v2_2 = ((com.yunke.module_auxiliary.bean.ChatBean) p6.get(v1_2));
                if ((v2_2 != null) && (!android.text.TextUtils.isEmpty(v2_2.getContent()))) {
                    String v3_3;
                    if (v2_2.getType() != com.yunke.module_auxiliary.bean.ChatEnum.ME) {
                        v3_3 = "customer";
                    } else {
                        v3_3 = "sales";
                    }
                    v0_1.add(new com.yunke.module_auxiliary.http.bean.CallScriptTurn(v3_3, v2_2.getContent()));
                }
                v1_2++;
            }
        }
        return v0_1;
    }

    public static synthetic void c(com.yunke.module_auxiliary.service.CallingService p0, Boolean p1)
    {
        p0.lambda$setListenerLiveData$11(p1);
        return;
    }

    private void callConnected(String p4)
    {
        this.currPhone = p4;
        int v1_0 = com.yunke.module_auxiliary.bean.CallStatusEnum.CONNECT;
        if (this.callStatus != v1_0) {
            this.callStatus = v1_0;
            java.util.concurrent.ExecutorService v4_5 = g.w("callConnected  接听电话 phone=", p4, " mCallType=");
            v4_5.append(this.mCallType);
            v4_5.append("  time=");
            v4_5.append(System.currentTimeMillis());
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v4_5.toString());
            this.mCountTime.start();
            this.destroySpeech();
            this.initSpeechToText();
            this.mExecutorService.execute(new com.yunke.module_auxiliary.service.a(this, 5));
            return;
        } else {
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "callConnected  已经是接听状态，可能收到重复广播");
            return;
        }
    }

    public static synthetic void d(com.yunke.module_auxiliary.service.CallingService p0, String p1)
    {
        p0.lambda$setListenerLiveData$12(p1);
        return;
    }

    private void destroySpeech()
    {
        int v0_0 = this.mSpeechToTextManager;
        if (v0_0 != 0) {
            v0_0.destroy();
            this.mSpeechToTextManager = 0;
        }
        return;
    }

    private void disconnect(boolean p6)
    {
        this.isCallActive = 0;
        this.callStatus = com.yunke.module_auxiliary.bean.CallStatusEnum.DISCONNECT;
        this.isCallAssistantOn = 0;
        this.destroySpeech();
        this.openingRequested = 0;
        this.openingTextCache = 0;
        this.openingShowing = 0;
        this.openingResponse = 0;
        String v2_0 = this.phoneBridgeService;
        if (v2_0 != null) {
            try {
                v2_0.stopPhoneBridge();
                com.elvishew.xlog.XLog$Log.d("CallingService", "stopPhoneBridge!!!");
            } catch (String v2_2) {
                StringBuilder v3_1 = new StringBuilder("stopPhoneBridge 异常: ");
                v3_1.append(v2_2.getMessage());
                com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v3_1.toString());
            }
        }
        this.isStartAudio = 0;
        this.mExecutorService.execute(new androidx.work.impl.b(this, p6, com.yunke.module_auxiliary.util.WindowManage.getChatList(), 1));
        return;
    }

    public static synthetic void e(String p0)
    {
        com.yunke.module_auxiliary.service.CallingService.lambda$setListenerLiveData$1(p0);
        return;
    }

    private void endCall()
    {
        this.mExecutorService.execute(new com.yunke.module_auxiliary.service.a(this, 4));
        return;
    }

    private void ensureOpeningInContext(java.util.List p6)
    {
        int v0_0 = this.getOpeningScript();
        if ((!android.text.TextUtils.isEmpty(v0_0)) && (p6.size() < 10)) {
            com.yunke.module_auxiliary.http.bean.CallScriptTurn v1_0 = p6.iterator();
            while (v1_0.hasNext()) {
                boolean v2_2 = ((com.yunke.module_auxiliary.http.bean.CallScriptTurn) v1_0.next());
                if (("sales".equals(v2_2.getRole())) && (v0_0.equals(v2_2.getText()))) {
                    return;
                }
            }
            p6.add(0, new com.yunke.module_auxiliary.http.bean.CallScriptTurn("sales", v0_0));
        }
        return;
    }

    private void errorMessageTips(String p10, Runnable p11, String p12, Runnable p13)
    {
        android.os.Handler v0 = this.mWorkHandler;
        androidx.work.impl.e v8 = new androidx.work.impl.e;
        v8(this, p10, p11, p12, p13, 2);
        v0.postDelayed(v8, 1000);
        return;
    }

    public static synthetic void f(com.yunke.module_auxiliary.service.CallingService p0)
    {
        p0.lambda$endCall$20();
        return;
    }

    private void finishOpeningIfShowing()
    {
        try {
            if (this.openingShowing) {
                this.openingShowing = 0;
                this.openingTextCache = 0;
                this.mMainHandler.post(new i.a(7));
            } else {
                return;
            }
        } catch (android.os.Handler v0_1) {
            i.a v1_1 = new StringBuilder("finishOpeningIfShowing error: ");
            v1_1.append(v0_1.getMessage());
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v1_1.toString());
        }
        return;
    }

    public static synthetic void g(com.yunke.module_auxiliary.service.CallingService p0)
    {
        p0.lambda$callConnected$15();
        return;
    }

    private void getCustomer(String p3)
    {
        if ((p3 != null) && (!p3.isEmpty())) {
            this.openingRequested = 0;
            this.openingTextCache = 0;
            this.openingShowing = 0;
            this.openingResponse = 0;
            this.currPhone = p3;
            this.userId = com.yunke.module_auxiliary.util.AccountUtil.getUserId();
            this.tryPrefetchOpening();
        }
        if ((p3 != null) && (!p3.isEmpty())) {
            com.yunke.module_auxiliary.model.CallingViewModel v0_2 = this.mViewModel;
            if (v0_2 != null) {
                v0_2.getPlanCustomer(p3);
            }
        }
        return;
    }

    private String getOpeningScript()
    {
        int v0_1;
        int v0_0 = this.openingResponse;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.getOpening_script();
        }
        return v0_1;
    }

    public static synthetic void h(com.yunke.module_auxiliary.service.CallingService p0, boolean p1, java.util.List p2)
    {
        p0.lambda$disconnect$19(p1, p2);
        return;
    }

    private void handleCustomerMessage(String p4, java.util.List p5)
    {
        if (this.mViewModel != null) {
            this.openAnalysisNew(this.currPhone, new androidx.camera.core.processing.j(this, 4, p4, p5));
            return;
        } else {
            return;
        }
    }

    public static synthetic void i(com.yunke.module_auxiliary.service.CallingService p0)
    {
        p0.lambda$callConnected$14();
        return;
    }

    private void incomingCall()
    {
        this.mCallType = com.yunke.module_auxiliary.bean.CallTypeEnum.ACCEPT;
        this.isCallAssistantOn = com.yunke.module_auxiliary.AuxiliaryUtil.isOpenAI();
        this.isCallActive = 1;
        this.initCallingData();
        return;
    }

    private void initAidlService()
    {
        if (!this.isBoundService()) {
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "初始化 initAidlService ");
            try {
                StringBuilder v1_7 = new android.content.Intent("com.yunke.phonebridge.PHONE_BRIDGE");
                v1_7.setPackage("com.yunke.phonebridge");
                v1_7.putExtra("fromPackage", "com.yunke.aiauxiliary");
                this.bindService(v1_7, this.mServiceConnectionPhone, 1);
                StringBuilder v1_1 = new StringBuilder("绑定 PHONE_BRIDGE Aidl服务  isBound=");
                v1_1.append(this.isBoundService());
                com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v1_1.toString());
            } catch (String v0_3) {
                StringBuilder v1_4 = new StringBuilder("绑定Aidl服务  异常=");
                v1_4.append(v0_3.getMessage());
                com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v1_4.toString());
            }
            return;
        } else {
            return;
        }
    }

    private void initCallingData()
    {
        long v2;
        if (this.phoneBridgeService != null) {
            v2 = 0;
        } else {
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "initCallData   初始化  phoneBridgeService  ");
            this.initAidlService();
            v2 = 500;
        }
        this.leadsId = 0;
        com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "initCallData  startPhoneBridgeCustom");
        this.mExecutorService.execute(new com.google.android.exoplayer2.audio.a(this, v2, 2));
        return;
    }

    private void initCountTimer()
    {
        com.yunke.module_auxiliary.service.CallingService$1 v6 = new com.yunke.module_auxiliary.service.CallingService$1;
        v6(this, 9223372036854775807, 1000);
        this.mCountTime = v6;
        return;
    }

    private void initData()
    {
        if (this.mTelecomManager == null) {
            this.mTelecomManager = ((android.telecom.TelecomManager) this.getSystemService("telecom"));
        }
        if (this.mViewModel == null) {
            this.mViewModel = new com.yunke.module_auxiliary.model.CallingViewModel();
            this.setListenerLiveData();
            this.mViewModel.getToken();
            this.startAnotherApp();
            this.initAidlService();
        }
        return;
    }

    private void initSpeechToText()
    {
        try {
            this.startAsrTime = 0;
            String v2_9 = this.mViewModel;
        } catch (String v1_9) {
            v1_9.printStackTrace();
            String v2_11 = new StringBuilder("获取语音识别initSpeechToText()     异常:");
            v2_11.append(v1_9.getMessage());
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v2_11.toString());
            return;
        }
        if (v2_9 != null) {
            v2_9.clearAsrList();
        }
        if (this.speechToText == null) {
            this.speechToText = new com.yunke.module_auxiliary.speech.FunAsrClient();
        }
        com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "callConnected  初始化语音识别  initSpeechToText");
        if (this.mSpeechToTextManager != null) {
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "获取语音识别initSpeechToText()     mSpeechToTextManager != null  ");
        } else {
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "获取语音识别initSpeechToText()     初始化  mSpeechToTextManager    ");
            String v2_6 = new StringBuilder("获取语音识别initSpeechToText()    token=");
            v2_6.append(this.asrToken);
            v2_6.append("    ");
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v2_6.toString());
            String v1_6 = new com.yunke.module_auxiliary.speech.SpeechToTextManager(this, this.speechToText);
            this.mSpeechToTextManager = v1_6;
            v1_6.initSpeechToText(this.asrToken, 3);
            this.mSpeechToTextManager.setSpeechListener(this);
            this.isStartListening = 0;
        }
        this.startListening();
        return;
    }

    private boolean isBoundService()
    {
        int v0_1;
        if (this.phoneBridgeService == null) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        return v0_1;
    }

    public static synthetic void j(com.yunke.module_auxiliary.service.CallingService p0, java.util.List p1)
    {
        p0.lambda$setListenerLiveData$7(p1);
        return;
    }

    public static synthetic void k(com.yunke.module_auxiliary.service.CallingService p0)
    {
        p0.lambda$setListenerLiveData$6();
        return;
    }

    public static synthetic void l()
    {
        com.yunke.module_auxiliary.service.CallingService.lambda$onErrorResult$28();
        return;
    }

    private synthetic void lambda$callConnected$14()
    {
        this.mMainHandler.postDelayed(new com.yunke.module_auxiliary.service.a(this, 9), 200);
        if ((!android.text.TextUtils.isEmpty(this.openingTextCache)) && (this.isCallAssistantOn)) {
            this.updateOpeningText(this.openingTextCache);
        }
        this.tryPrefetchOpening();
        return;
    }

    private synthetic void lambda$callConnected$15()
    {
        this.mMainHandler.post(new com.yunke.module_auxiliary.service.a(this, 6));
        return;
    }

    private synthetic void lambda$disconnect$18()
    {
        com.yunke.module_auxiliary.util.WindowManage.dismissAll();
        this.currFiledBeanList.clear();
        this.currLabels.clear();
        return;
    }

    private synthetic void lambda$disconnect$19(boolean p3, java.util.List p4)
    {
        this.mCountTime.cancel();
        if (p3 == null) {
            com.yunke.module_auxiliary.model.CallingViewModel v3_1 = this.mViewModel;
            if (v3_1 != null) {
                v3_1.saveAIAsr(this.currPhone);
                this.mViewModel.analysis(p4);
            }
        }
        this.mMainHandler.postDelayed(new com.yunke.module_auxiliary.service.a(this, 0), 1000);
        return;
    }

    private synthetic void lambda$endCall$20()
    {
        android.telecom.TelecomManager v0_0 = com.yunke.module_auxiliary.util.AppUtil.getPhoneType();
        if ((v0_0 != com.yunke.module_auxiliary.bean.PhoneBrandEnum.XIAOMI) && (v0_0 != com.yunke.module_auxiliary.bean.PhoneBrandEnum.MOTOROLA)) {
            com.yunke.module_auxiliary.util.YunkeUtil.endCall(this);
        } else {
            if (androidx.core.content.ContextCompat.checkSelfPermission(this, "android.permission.ANSWER_PHONE_CALLS") == 0) {
                android.telecom.TelecomManager v0_1 = this.mTelecomManager;
                if ((v0_1 != null) && (v0_1.isInCall())) {
                    com.baidu.location.c.h.t(this.mTelecomManager);
                }
            }
        }
        return;
    }

    private synthetic void lambda$endCall$21()
    {
        this.mMainHandler.post(new com.yunke.module_auxiliary.service.a(this, 8));
        return;
    }

    private static synthetic void lambda$errorMessageTips$22(String p1, Runnable p2, String p3, Runnable p4)
    {
        com.yunke.module_auxiliary.util.WindowManage.showMessageWindow(com.yunke.module_auxiliary.AuxiliaryUtil.getContext(), p1, p2, p3, p4);
        return;
    }

    private synthetic void lambda$errorMessageTips$23(String p9, Runnable p10, String p11, Runnable p12)
    {
        android.os.Handler v0 = this.mMainHandler;
        com.alibaba.dashscope.audio.asr.recognition.a v7 = new com.alibaba.dashscope.audio.asr.recognition.a;
        v7(6, p9, p10, p11, p12);
        v0.post(v7);
        return;
    }

    private synthetic void lambda$handleCustomerMessage$25(String p2, java.util.List p3, String p4, com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse p5)
    {
        if ((android.text.TextUtils.equals(this.currPhone, p4)) && ((this.callStatus == com.yunke.module_auxiliary.bean.CallStatusEnum.CONNECT) && (this.openingResponse == null))) {
            this.openingResponse = p5;
        }
        this.sendMessageWithOpening(p2, p3);
        return;
    }

    private synthetic void lambda$initCallingData$13(long p3)
    {
        this.connectedTime = 0;
        this.mMainHandler.postDelayed(new com.yunke.module_auxiliary.service.CallingService$2(this), p3);
        return;
    }

    private static synthetic void lambda$onErrorResult$26()
    {
        return;
    }

    private synthetic void lambda$onErrorResult$27()
    {
        com.yunke.module_auxiliary.model.CallingViewModel v0 = this.mViewModel;
        if (v0 != null) {
            v0.getToken();
        }
        return;
    }

    private static synthetic void lambda$onErrorResult$28()
    {
        return;
    }

    private synthetic void lambda$onErrorResult$29()
    {
        com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "启动失败 点击重试  initSpeechToText()");
        com.yunke.module_auxiliary.model.CallingViewModel v0_1 = this.mViewModel;
        if (v0_1 != null) {
            v0_1.getToken();
        }
        return;
    }

    private synthetic void lambda$onTranscriberResult$24(String p11)
    {
        java.util.List v0_1 = this.buildConversationContext(com.yunke.module_auxiliary.util.WindowManage.getChatList());
        com.yunke.module_auxiliary.util.WindowManage.addChatData(new com.yunke.module_auxiliary.bean.ChatBean(p11, com.yunke.module_auxiliary.bean.ChatEnum.OTHER, 1));
        long v1_0 = new StringBuilder("onTranscriberResult  result=");
        v1_0.append(p11);
        com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v1_0.toString());
        long v1_2 = this.mViewModel;
        if (v1_2 != 0) {
            com.yunke.module_auxiliary.bean.AIAsrBean v9 = new com.yunke.module_auxiliary.bean.AIAsrBean;
            v9(this.startAsrTime, System.currentTimeMillis(), 1, p11);
            v1_2.addAsrBean(v9);
        }
        this.startAsrTime = 0;
        this.handleCustomerMessage(p11, v0_1);
        return;
    }

    private static synthetic void lambda$setListenerLiveData$0(Boolean p0)
    {
        if ((p0) && (p0.booleanValue())) {
            com.yunke.module_auxiliary.util.WindowManage.sendEnd();
        }
        return;
    }

    private static synthetic void lambda$setListenerLiveData$1(String p2)
    {
        if (p2 != null) {
            com.yunke.module_auxiliary.util.WindowManage.addChatData(new com.yunke.module_auxiliary.bean.ChatBean(p2, com.yunke.module_auxiliary.bean.ChatEnum.ME));
        }
        return;
    }

    private synthetic void lambda$setListenerLiveData$10(String p2)
    {
        if ((p2 != null) && (!p2.isEmpty())) {
            this.openingTextCache = p2;
            this.updateOpeningText(p2);
        }
        return;
    }

    private synthetic void lambda$setListenerLiveData$11(Boolean p1)
    {
        if ((p1) && (p1.booleanValue())) {
            this.finishOpeningIfShowing();
        }
        return;
    }

    private synthetic void lambda$setListenerLiveData$12(String p3)
    {
        if (p3 != 0) {
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "tokenLd   token=".concat(p3));
            this.asrToken = p3;
            if (this.callStatus == com.yunke.module_auxiliary.bean.CallStatusEnum.CONNECT) {
                this.initAidlService();
                this.speechToText = 0;
                this.mSpeechToTextManager = 0;
                this.initSpeechToText();
            }
        }
        return;
    }

    private synthetic void lambda$setListenerLiveData$2(com.yunke.module_auxiliary.http.bean.AnalysisResultBean p2)
    {
        if (p2 != null) {
            String v0_0 = this.currPhone;
            if ((v0_0 != null) && (!v0_0.isEmpty())) {
                com.yunke.module_auxiliary.service.CallingDataManage.putData(this.currPhone, p2);
            }
        }
        return;
    }

    private static synthetic void lambda$setListenerLiveData$3()
    {
        return;
    }

    private synthetic void lambda$setListenerLiveData$4()
    {
        com.yunke.module_auxiliary.model.CallingViewModel v0 = this.mViewModel;
        if (v0 != null) {
            v0.getToken();
        }
        return;
    }

    private synthetic void lambda$setListenerLiveData$5(String p4)
    {
        if (p4 != null) {
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "错误提示：".concat(p4));
            this.errorMessageTips(p4, new i.a(6), "重试", new com.yunke.module_auxiliary.service.a(this, 3));
        }
        return;
    }

    private synthetic void lambda$setListenerLiveData$6()
    {
        if (this.isCallActive) {
            com.yunke.module_auxiliary.util.WindowManage.showAuxiliaryWindow(com.yunke.module_auxiliary.AuxiliaryUtil.getContext());
        }
        return;
    }

    private synthetic void lambda$setListenerLiveData$7(java.util.List p3)
    {
        if ((p3 != null) && (!p3.isEmpty())) {
            this.currFiledBeanList = p3;
        }
        this.setCustomer();
        this.mMainHandler.post(new com.yunke.module_auxiliary.service.a(this, 7));
        return;
    }

    private synthetic void lambda$setListenerLiveData$8(java.util.List p2)
    {
        if ((p2 != null) && (!p2.isEmpty())) {
            this.currLabels = p2;
            com.yunke.module_auxiliary.util.WindowManage.setLabel(p2);
        }
        return;
    }

    private synthetic void lambda$setListenerLiveData$9(String p1)
    {
        this.leadsId = p1;
        com.yunke.module_auxiliary.util.WindowManage.setLeadsId(p1);
        return;
    }

    private synthetic void lambda$tryPrefetchOpening$16(String p2, com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse p3)
    {
        if (android.text.TextUtils.equals(p2, this.currPhone)) {
            this.openingResponse = p3;
        }
        return;
    }

    private static synthetic void lambda$updateOpeningText$17(boolean p1, String p2)
    {
        if (p1 != null) {
            com.yunke.module_auxiliary.util.WindowManage.sendEnd();
        }
        com.yunke.module_auxiliary.util.WindowManage.addChatData(new com.yunke.module_auxiliary.bean.ChatBean(p2, com.yunke.module_auxiliary.bean.ChatEnum.ME));
        return;
    }

    public static synthetic void m(com.yunke.module_auxiliary.service.CallingService p0)
    {
        p0.lambda$onErrorResult$29();
        return;
    }

    private String mapCallScriptScene()
    {
        String v0_3;
        String v0_0 = this.openingResponse;
        if (v0_0 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_0.getOpening_scenario();
        }
        if (v0_3 != null) {
            int v3 = -1;
            switch (v0_3.hashCode()) {
                case -251025147:
                    if (v0_3.equals("opp_re_invite")) {
                        v3 = 0;
                    } else {
                    }
                    break;
                case 1546399876:
                    if (v0_3.equals("opp_first_callback")) {
                        v3 = 1;
                    } else {
                    }
                    break;
                case 2069587314:
                    if (v0_3.equals("lead_re_invite")) {
                        v3 = 2;
                    } else {
                    }
                    break;
                default:
            }
            switch (v3) {
                case 0:
                    return "OPP_REINVITE";
                case 1:
                    return "OPP_FIRST_CALLBACK";
                case 2:
                    return "LEAD_REINVITE";
                default:
                    return "LEAD_FIRST_INVITE";
            }
        } else {
            return "LEAD_FIRST_INVITE";
        }
    }

    public static synthetic void n(com.yunke.module_auxiliary.service.CallingService p0, String p1)
    {
        p0.lambda$setListenerLiveData$9(p1);
        return;
    }

    public static synthetic void o(com.yunke.module_auxiliary.service.CallingService p0)
    {
        p0.lambda$onErrorResult$27();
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
            int v1_2 = new StringBuilder("通知栏错误:");
            v1_2.append(v0_1);
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v1_2.toString());
            return;
        }
        if (v5_1 != null) {
            v5_1.createNotificationChannel(v2_5);
        }
        this.startForeground(1, new androidx.core.app.NotificationCompat$Builder(this, "channel_calling").setChannelId("channel_calling").setSmallIcon(com.yunke.module_auxiliary.R$mipmap.ic_app_logo).setContentTitle("AI实时辅助").setContentText("AI实时辅助").setAutoCancel(1).setPriority(0).setOngoing(1).setDefaults(8).setOnlyAlertOnce(1).build());
        return;
    }

    private void openAnalysisNew(String p4, com.yunke.module_auxiliary.service.CallingRequestManager$CallingAnalysisNewListener p5)
    {
        if (p5 != null) {
            java.util.concurrent.ExecutorService v0_0 = this.openingResponse;
            if (v0_0 == null) {
                com.yunke.module_auxiliary.service.CallingRequestManager.openAnalysisNew(this.mViewModel, this.mExecutorService, this.currPhone, this.userId, p5);
                return;
            } else {
                p5.onFinish(p4, v0_0);
                return;
            }
        } else {
            return;
        }
    }

    private void outgoingCall()
    {
        this.mCallType = com.yunke.module_auxiliary.bean.CallTypeEnum.DIAL;
        this.isCallAssistantOn = com.yunke.module_auxiliary.AuxiliaryUtil.isOpenAI();
        this.isCallActive = 1;
        this.initCallingData();
        return;
    }

    public static synthetic void p(Boolean p0)
    {
        com.yunke.module_auxiliary.service.CallingService.lambda$setListenerLiveData$0(p0);
        return;
    }

    private void pauseSpeech()
    {
        com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "pauseSpeech 开始暂停ASR识别");
        this.isCallAssistantOn = 0;
        com.yunke.module_auxiliary.speech.SpeechToTextManager v1_1 = this.mSpeechToTextManager;
        if (v1_1 != null) {
            v1_1.stopListening();
            this.isStartListening = 0;
        }
        return;
    }

    public static synthetic void q(com.yunke.module_auxiliary.service.CallingService p0, java.util.List p1)
    {
        p0.lambda$setListenerLiveData$8(p1);
        return;
    }

    public static synthetic void r(com.yunke.module_auxiliary.service.CallingService p0, long p1)
    {
        p0.lambda$initCallingData$13(p1);
        return;
    }

    private void resumeSpeech()
    {
        com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "resumeSpeech 开始恢复ASR识别");
        this.isCallAssistantOn = 1;
        if (this.callStatus == com.yunke.module_auxiliary.bean.CallStatusEnum.CONNECT) {
            this.initSpeechToText();
            if ((!android.text.TextUtils.isEmpty(this.openingTextCache)) && (!this.openingShowing)) {
                this.updateOpeningText(this.openingTextCache);
            }
        }
        return;
    }

    public static synthetic void s(com.yunke.module_auxiliary.service.CallingService p0, String p1)
    {
        p0.lambda$setListenerLiveData$5(p1);
        return;
    }

    private void sendMessageWithOpening(String p4, java.util.List p5)
    {
        if (this.mViewModel != null) {
            this.ensureOpeningInContext(p5);
            this.mViewModel.sendMessageNew(p4, this.mapCallScriptScene(), 0, p5);
            return;
        } else {
            return;
        }
    }

    private void setConnectTime()
    {
        com.yunke.module_auxiliary.util.WindowManage.setConnectTime(this.connectedTime);
        String v0_3 = new StringBuilder("setConnectTime connectedTime=");
        v0_3.append(this.connectedTime);
        v0_3.append(" ");
        com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v0_3.toString());
        return;
    }

    private void setCustomer()
    {
        com.yunke.module_auxiliary.util.WindowManage.setNumber(this.currPhone, this.currFiledBeanList);
        this.setConnectTime();
        return;
    }

    private void setListenerLiveData()
    {
        androidx.lifecycle.MutableLiveData v0_0 = this.mViewModel;
        if (v0_0 != null) {
            v0_0.getChatEndLd().observeForever(new com.yunke.module_auxiliary.service.b(0));
            this.mViewModel.getChatLd().observeForever(new com.yunke.module_auxiliary.service.b(1));
            this.mViewModel.getResultLd().observeForever(new com.yunke.module_auxiliary.service.c(this, 0));
            this.mViewModel.getErrorLd().observeForever(new com.yunke.module_auxiliary.service.c(this, 1));
            this.mViewModel.getCustomerLd().observeForever(new com.yunke.module_auxiliary.service.c(this, 2));
            this.mViewModel.getLabelLd().observeForever(new com.yunke.module_auxiliary.service.c(this, 3));
            this.mViewModel.getLeadsIdLd().observeForever(new com.yunke.module_auxiliary.service.c(this, 4));
            this.mViewModel.getVoyahChatLd().observeForever(new com.yunke.module_auxiliary.service.c(this, 5));
            this.mViewModel.getVoyahChatEndLd().observeForever(new com.yunke.module_auxiliary.service.c(this, 6));
            this.mViewModel.getTokenLd().observeForever(new com.yunke.module_auxiliary.service.c(this, 7));
            return;
        } else {
            return;
        }
    }

    private void startAnotherApp()
    {
        try {
            android.widget.Toast v3_7 = new android.content.Intent();
            v3_7.setComponent(new android.content.ComponentName(this.getEnterprisePackageName(this), "com.yunke.enterprisep.service.activity.TransparentActivity1"));
            v3_7.setFlags(268435456);
        } catch (String v0_2) {
            v0_2.printStackTrace();
            android.widget.Toast v3_5 = new StringBuilder("启动phone bridge应用失败  ");
            v3_5.append(v0_2.getMessage());
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v3_5.toString());
            android.content.Context v1_1 = com.yunke.module_auxiliary.AuxiliaryUtil.getContext();
            android.widget.Toast v3_9 = new StringBuilder("启动phone bridge应用失败 ");
            v3_9.append(v0_2.getMessage());
            android.widget.Toast.makeText(v1_1, v3_9.toString(), 1).show();
            return;
        }
        if (v3_7.resolveActivity(this.getPackageManager()) == null) {
            android.widget.Toast.makeText(com.yunke.module_auxiliary.AuxiliaryUtil.getContext(), "启动phone bridge 失败，未安装", 1).show();
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "启动phone bridge 失败，未安装");
            return;
        } else {
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "启动phone bridge应用成功");
            this.startActivity(v3_7);
            android.os.SystemClock.sleep(500);
            return;
        }
    }

    private void startListening()
    {
        String v1_7;
        com.yunke.module_auxiliary.speech.SpeechToTextManager v0_2 = new StringBuilder("startListening()    是否正在通话=");
        com.yunke.module_auxiliary.bean.CallStatusEnum v2 = com.yunke.module_auxiliary.bean.CallStatusEnum.CONNECT;
        if (this.callStatus != v2) {
            v1_7 = 0;
        } else {
            v1_7 = 1;
        }
        v0_2.append(v1_7);
        v0_2.append("    isStartListening=");
        v0_2.append(this.isStartListening);
        v0_2.append("    isCallAssistantOn=");
        v0_2.append(this.isCallAssistantOn);
        com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v0_2.toString());
        if ((this.callStatus == v2) && ((!this.isStartListening) && (this.isCallAssistantOn))) {
            this.isStartListening = 1;
            com.yunke.module_auxiliary.speech.SpeechToTextManager v0_6 = this.mSpeechToTextManager;
            if (v0_6 != null) {
                v0_6.startListening();
            }
        }
        return;
    }

    private void startPhoneBridgeCustom()
    {
        long v0 = android.os.SystemClock.elapsedRealtime();
        while ((!this.startPhoneBridgeCustomInner()) && ((android.os.SystemClock.elapsedRealtime() - v0) <= 10000)) {
            android.os.SystemClock.sleep(1000);
        }
        return;
    }

    private boolean startPhoneBridgeCustomInner()
    {
        if (!this.isStartAudio) {
            String v3_1 = this.phoneBridgeService;
            if (v3_1 != null) {
                try {
                    v3_1.startPhoneBridgeCustom(16000, 0, 16000, 16, 3, 3);
                    this.isStartAudio = 1;
                    com.elvishew.xlog.XLog$Log.d("CallingService", "startPhoneBridgeCustom!!!");
                } catch (String v1_2) {
                    v1_2.printStackTrace();
                    StringBuilder v2_2 = new StringBuilder("startPhoneBridgeCustom 异常: ");
                    v2_2.append(v1_2.getMessage());
                    com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v2_2.toString());
                }
            }
            return this.isStartAudio;
        } else {
            return 1;
        }
    }

    public static synthetic void t(com.yunke.module_auxiliary.service.CallingService p0)
    {
        p0.lambda$disconnect$18();
        return;
    }

    private void tryPrefetchOpening()
    {
        try {
            if (!this.openingRequested) {
                if (this.mViewModel != null) {
                    if (!android.text.TextUtils.isEmpty(this.currPhone)) {
                        this.openingRequested = 1;
                        this.openAnalysisNew(this.currPhone, new f(this, 27));
                        return;
                    } else {
                        return;
                    }
                } else {
                }
            }
        } catch (String v0_2) {
            f v1_3 = new StringBuilder("tryPrefetchOpening error: ");
            v1_3.append(v0_2.getMessage());
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v1_3.toString());
            return;
        }
        return;
    }

    public static synthetic void u(String p0, Runnable p1, String p2, Runnable p3)
    {
        com.yunke.module_auxiliary.service.CallingService.lambda$errorMessageTips$22(p0, p1, p2, p3);
        return;
    }

    private void updateOpeningText(String p5)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p5)) {
                if (this.callStatus == com.yunke.module_auxiliary.bean.CallStatusEnum.CONNECT) {
                    if (this.isCallAssistantOn) {
                        int v0_1 = (this.openingShowing ^ 1);
                        if (v0_1 != 0) {
                            this.openingShowing = 1;
                        }
                        this.mMainHandler.post(new androidx.camera.camera2.interop.b(v0_1, p5, 5));
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } catch (String v5_1) {
            int v0_3 = new StringBuilder("updateOpeningText error: ");
            v0_3.append(v5_1.getMessage());
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v0_3.toString());
        }
        return;
    }

    public static synthetic void v(com.yunke.module_auxiliary.service.CallingService p0, String p1, com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse p2)
    {
        p0.lambda$tryPrefetchOpening$16(p1, p2);
        return;
    }

    public static synthetic void w(com.yunke.module_auxiliary.service.CallingService p0, String p1)
    {
        p0.lambda$setListenerLiveData$10(p1);
        return;
    }

    public static synthetic void x()
    {
        com.yunke.module_auxiliary.service.CallingService.lambda$onErrorResult$26();
        return;
    }

    public static synthetic void y(com.yunke.module_auxiliary.service.CallingService p0, String p1, java.util.List p2, String p3, com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse p4)
    {
        p0.lambda$handleCustomerMessage$25(p1, p2, p3, p4);
        return;
    }

    public static synthetic void z(String p0, boolean p1)
    {
        com.yunke.module_auxiliary.service.CallingService.lambda$updateOpeningText$17(p1, p0);
        return;
    }

    public String getEnterprisePackageName(android.content.Context p3)
    {
        String v0_0 = this.sEnterprisePackageName;
        if (v0_0 == null) {
            try {
                String v3_6 = p3.getPackageManager().resolveContentProvider("com.yunke.enterprisep.service.provider.EnterpriseProvider", 0);
            } catch (String v3_7) {
                String v0_2 = new StringBuilder("getEnterpriseUri cause exception: ");
                v0_2.append(v3_7.getMessage());
                com.elvishew.xlog.XLog$Log.e("CallingService", v0_2.toString());
                return this.sEnterprisePackageName;
            }
            if (v3_6 == null) {
                return this.sEnterprisePackageName;
            } else {
                this.sEnterprisePackageName = v3_6.packageName;
                return this.sEnterprisePackageName;
            }
        } else {
            return v0_0;
        }
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onCreate()
    {
        super.onCreate();
        this.mMainHandler = new android.os.Handler(this.getMainLooper());
        android.os.Handler v0_5 = new android.os.HandlerThread("CallingServiceWorkThread");
        this.mWorkHandlerThread = v0_5;
        v0_5.start();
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
            if (this.isBoundService()) {
                this.unbindService(this.mServiceConnectionPhone);
                this.phoneBridgeService = 0;
            }
        } catch (java.util.concurrent.ExecutorService v1_6) {
            String v2_0 = new StringBuilder("解绑服务异常: ");
            v2_0.append(v1_6.getMessage());
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v2_0.toString());
        }
        java.util.concurrent.ExecutorService v1_3 = this.mWorkHandlerThread;
        if (v1_3 != null) {
            v1_3.quitSafely();
        }
        this.mExecutorService.shutdown();
        this.mTelecomManager = 0;
        this.destroySpeech();
        return;
    }

    public void onErrorResult(com.yunke.module_auxiliary.bean.CodeEnum p6, String p7)
    {
        if (p6 != null) {
            com.yunke.module_auxiliary.service.a v0_7 = com.yunke.module_auxiliary.service.CallingService$4.$SwitchMap$com$yunke$module_auxiliary$bean$CodeEnum[p6.ordinal()];
            if (v0_7 == 1) {
                com.yunke.module_auxiliary.util.LogUtil.w("CallingService", "初始化失败,重新初始化  ");
            } else {
                if (v0_7 == 2) {
                    i.a v6_2 = new StringBuilder("asr token失败 message=");
                    v6_2.append(p7);
                    com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v6_2.toString());
                    i.a v6_5 = new StringBuilder("ASR_");
                    v6_5.append(p7);
                    this.errorMessageTips(v6_5.toString(), new i.a(4), "重试", new com.yunke.module_auxiliary.service.a(this, 1));
                } else {
                    if (v0_7 == 3) {
                        i.a v6_8 = new StringBuilder("启动失败 ");
                        v6_8.append(p7);
                        com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v6_8.toString());
                        if ((p7 != null) && (!p7.isEmpty())) {
                            this.errorMessageTips(p7, new i.a(5), "重试", new com.yunke.module_auxiliary.service.a(this, 2));
                        }
                    } else {
                        StringBuilder v7_4 = new StringBuilder("语音识别错误，code=");
                        v7_4.append(p6);
                        com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v7_4.toString());
                    }
                }
            }
            return;
        } else {
            return;
        }
    }

    public int onStartCommand(android.content.Intent p5, int p6, int p7)
    {
        this.onNotification();
        if ((p5 != 0) && (p5.getAction() != null)) {
            int v0_1;
            int v0_12 = p5.getAction();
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
                    this.pauseSpeech();
                    break;
                case 8:
                    this.resumeSpeech();
                    break;
                default:
            }
        }
        return super.onStartCommand(p5, p6, p7);
    }

    public void onTranscriberResult(String p5, boolean p6)
    {
        String v0_1 = new StringBuilder("onTranscriberResult  result=");
        v0_1.append(p5);
        v0_1.append("   isFinal=");
        v0_1.append(p6);
        com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v0_1.toString());
        try {
            if (p6 == null) {
                if (this.startAsrTime == 0) {
                    this.startAsrTime = System.currentTimeMillis();
                }
            } else {
                this.mMainHandler.post(new androidx.constraintlayout.motion.widget.a(this, p5, 22));
            }
        } catch (long v5_4) {
            v5_4.printStackTrace();
            StringBuilder v6_3 = new StringBuilder("onTranscriberResult  异常=");
            v6_3.append(v5_4.getMessage());
            com.yunke.module_auxiliary.util.LogUtil.w("CallingService", v6_3.toString());
        }
        return;
    }
}
