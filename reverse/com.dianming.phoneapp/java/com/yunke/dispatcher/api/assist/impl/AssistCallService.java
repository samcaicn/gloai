package com.yunke.dispatcher.api.assist.impl;
public class AssistCallService extends com.yunke.dispatcher.api.assist.api.DefaultAssistManager implements android.os.Handler$Callback {
    private static final long CHECK_BINDER_INTERVAL_STOP = 255;
    private static final int MSG_CHECK_BINDER = 1;
    private static final String TAG = "AssistCallService";
    private static volatile com.yunke.dispatcher.api.assist.impl.AssistCallService mManager;
    private final java.util.concurrent.atomic.AtomicBoolean isRegister;
    private final java.util.concurrent.atomic.AtomicBoolean isScreenOn;
    private com.yunke.dispatcher.api.assist.api.IAssistManager$AccessibilityListener mAccessibilityListener;
    private volatile long mBinderCheckInterval;
    private final android.os.Handler mCallHandler;
    private final android.os.Messenger mClientMessenger;
    private final android.os.Handler mEventHandler;
    private com.yunke.dispatcher.api.assist.api.IAssistManager$InitListener mInitListener;
    private com.yunke.dispatcher.api.base.ReceiverManager$ReceiveListener mScreenOnOffListener;
    private volatile android.os.Messenger mServerMessenger;
    private com.yunke.dispatcher.api.base.ReceiverManager$ReceiveListener mServiceReadyListener;

    private AssistCallService()
    {
        this.isRegister = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.mEventHandler = com.yunke.dispatcher.api.manager.Scheduler.getEventHandler();
        android.os.Looper v0_4 = com.yunke.dispatcher.api.manager.Scheduler.getCallHandler();
        this.mCallHandler = v0_4;
        this.isScreenOn = new java.util.concurrent.atomic.AtomicBoolean(1);
        this.mBinderCheckInterval = -1;
        this.mClientMessenger = new android.os.Messenger(new android.os.Handler(v0_4.getLooper(), this));
        return;
    }

    public static synthetic void a(com.yunke.dispatcher.api.assist.impl.AssistCallService p4, com.yunke.dispatcher.api.assist.api.IAssistManager$AssistManagerListener p5)
    {
        boolean v0_2;
        if (!p4.isRegister.get()) {
            v0_2 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.unregister();
            String v2_2 = new StringBuilder();
            v2_2.append("unregister: ");
            v2_2.append(v0_2);
            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", v2_2.toString());
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "unregister ignored");
            v0_2 = 0;
        }
        if (p5 != null) {
            p5.onRelease(v0_2);
        }
        return;
    }

    public static synthetic void b(com.yunke.dispatcher.api.assist.impl.AssistCallService p0, android.content.Context p1, com.yunke.dispatcher.api.base.ReceiverConst$Type p2, String p3, android.content.Intent p4)
    {
        p0.mCallHandler.post(new v2.c(p0, p3));
        return;
    }

    public static synthetic void c(com.yunke.dispatcher.api.assist.impl.AssistCallService p2, String p3)
    {
        p2.getClass();
        if ("com.yun.access.assist.process.start".equals(p3)) {
            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "onReceive: ACTION_ACCESS_PROCESS_START, retryConnect");
            try {
                p2.retryConnect();
                return;
            } catch (String v2_1) {
                StringBuilder v0_2 = new StringBuilder();
                v0_2.append("ACTION_ACCESS_PROCESS_START retryConnect e: ");
                v0_2.append(v2_1);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallService", v0_2.toString());
            }
        }
        return;
    }

    private void checkBinderAlive()
    {
        try {
        } catch (String v0_9) {
            try {
                StringBuilder v2_3 = new StringBuilder();
                v2_3.append("checkBinderAlive e: ");
                v2_3.append(v0_9);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallService", v2_3.toString());
            } catch (String v0_11) {
                this.startBinderCheck(this.mBinderCheckInterval);
                throw v0_11;
            }
            this.startBinderCheck(this.mBinderCheckInterval);
            return;
        }
        if ((this.isRegister()) && (this.isScreenOn.get())) {
            if (!this.isStopBinderCheck()) {
                String v0_1 = this.mServerMessenger;
                if (v0_1 == null) {
                    com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "checkBinderAlive: binder is dead, retryConnect");
                    try {
                        this.retryConnect();
                    } catch (String v0_4) {
                        StringBuilder v2_1 = new StringBuilder();
                        v2_1.append("checkBinderAlive retryConnect e: ");
                        v2_1.append(v0_4);
                        com.yunke.dispatcher.api.AssistLog.info("AssistCallService", v2_1.toString());
                    }
                } else {
                    if (!com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(v0_1)) {
                    }
                }
            } else {
            }
        }
        this.stopBinderCheck();
        this.startBinderCheck(this.mBinderCheckInterval);
        return;
    }

    public static synthetic void d(com.yunke.dispatcher.api.assist.impl.AssistCallService p4, String p5)
    {
        p4.getClass();
        if ((!"android.intent.action.USER_PRESENT".equals(p5)) && (!"android.intent.action.SCREEN_ON".equals(p5))) {
            if (("android.intent.action.SCREEN_OFF".equals(p5)) && (p4.isScreenOn.get())) {
                p4.isScreenOn.set(0);
                p4.stopBinderCheck();
                com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "onReceive: SCREEN_OFF, stopBinderCheck");
                return;
            }
        } else {
            if (!p4.isScreenOn.get()) {
                p4.isScreenOn.set(1);
                p4.startBinderCheck(0);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "onReceive: USER_PRESENT, startBinderCheck");
            }
        }
        return;
    }

    public static synthetic void e(com.yunke.dispatcher.api.assist.impl.AssistCallService p0, android.os.Bundle p1)
    {
        p0.handleNotifyEvent(p1);
        return;
    }

    public static synthetic void f(com.yunke.dispatcher.api.assist.impl.AssistCallService p0, android.content.Context p1, com.yunke.dispatcher.api.base.ReceiverConst$Type p2, String p3, android.content.Intent p4)
    {
        p0.mCallHandler.post(new v2.g(p0, p3));
        return;
    }

    public static synthetic boolean g(com.yunke.dispatcher.api.assist.impl.AssistCallService p0)
    {
        return p0.registerSync();
    }

    public static com.yunke.dispatcher.api.assist.impl.AssistCallService get()
    {
        if (com.yunke.dispatcher.api.assist.impl.AssistCallService.mManager == null) {
            if (com.yunke.dispatcher.api.assist.impl.AssistCallService.mManager == null) {
                com.yunke.dispatcher.api.assist.impl.AssistCallService.mManager = new com.yunke.dispatcher.api.assist.impl.AssistCallService();
            }
        }
        return com.yunke.dispatcher.api.assist.impl.AssistCallService.mManager;
    }

    public static synthetic void h(com.yunke.dispatcher.api.assist.impl.AssistCallService p0)
    {
        p0.checkBinderAlive();
        return;
    }

    private void handle(android.os.Bundle p6)
    {
        try {
            android.os.Handler v0_1 = p6.getInt("EXTRA_RESULT_INT", -10000);
            v2.h v1_4 = p6.getString("EXTRA_RESULT_STRING_KEY");
        } catch (Throwable) {
            return;
        }
        if (v0_1 != 1001) {
            String v3_1 = new StringBuilder();
            v3_1.append("handle keyInt: ");
            v3_1.append(v0_1);
            v3_1.append(" key: ");
            v3_1.append(v1_4);
            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", v3_1.toString());
            if (!android.text.TextUtils.isEmpty(v1_4)) {
                switch (v0_1) {
                    case 1002:
                        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.handleFindNodeInfo(v1_4, p6);
                        return;
                    case 1003:
                        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.handleFindNodeInfos(v1_4, p6);
                        return;
                    case 1004:
                    default:
                        return;
                    case 1005:
                        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.handleFindWindowInfo(v1_4, p6);
                        return;
                    case 1006:
                        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.handleFindWindowInfos(v1_4, p6);
                        return;
                    case 1007:
                        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.handlePerformActionResult(v1_4, p6);
                        return;
                    case 1008:
                        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.handleFindNodeMap(v1_4, p6);
                        return;
                    case 1009:
                        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.handleWxChatBox(v1_4, p6);
                        return;
                    case 1010:
                        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.handleVersionCode(v1_4, p6);
                        return;
                    case 1011:
                        com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.handleError(v1_4, p6);
                        return;
                }
            } else {
                return;
            }
        } else {
            if (!this.isRegister()) {
                return;
            } else {
                this.mEventHandler.post(new v2.h(this, p6));
                return;
            }
        }
    }

    private void handleNotifyEvent(android.os.Bundle p3)
    {
        try {
            if (this.isRegister()) {
                String v0_2 = this.mAccessibilityListener;
                if (v0_2 != null) {
                    android.view.accessibility.AccessibilityEvent v3_4 = p3.getParcelable("EXTRA_RESULT_DATA");
                    if ((v3_4 instanceof android.view.accessibility.AccessibilityEvent)) {
                        v0_2.onAccessibilityEvent(((android.view.accessibility.AccessibilityEvent) v3_4));
                    }
                } else {
                    com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "handleNotifyEvent mAccessibilityListener is null");
                    return;
                }
            }
        } catch (Throwable) {
        }
        return;
    }

    private boolean isStopBinderCheck()
    {
        try {
            int v0_2;
            if (this.mBinderCheckInterval != -1) {
                v0_2 = 0;
            } else {
                v0_2 = 1;
            }
        } catch (int v0_3) {
            throw v0_3;
        }
        return v0_2;
    }

    private void registerScreenOnOffListener(android.content.Context p5)
    {
        if (this.mScreenOnOffListener == null) {
            this.mScreenOnOffListener = new v2.d(this);
            com.yunke.dispatcher.api.base.ReceiverManager.get().register(p5, com.yunke.dispatcher.api.base.ReceiverConst$Type.ScreenOnOff, this.mScreenOnOffListener);
            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "registerScreenOnOffListener");
            return;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "registerScreenOnOffListener ignore");
            return;
        }
    }

    private void registerServiceReadyListener(android.content.Context p5)
    {
        if (this.mServiceReadyListener == null) {
            this.mServiceReadyListener = new v2.f(this);
            com.yunke.dispatcher.api.base.ReceiverManager.get().register(p5, com.yunke.dispatcher.api.base.ReceiverConst$Type.ServiceReady, this.mServiceReadyListener);
            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "registerServiceReadyListener");
            return;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "registerServiceReadyListener ignore");
            return;
        }
    }

    private boolean registerSync()
    {
        if (com.yunke.dispatcher.api.base.AppEnv.isInitContext()) {
            try {
            } catch (boolean v0_18) {
                String v3_5 = new StringBuilder();
                v3_5.append("register e: ");
                v3_5.append(v0_18);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallService", v3_5.toString());
                return 0;
            }
            if (this.isRegister()) {
                if (!this.isSupport()) {
                    boolean v0_1 = this.mInitListener;
                    if ((!v0_1) || (v0_1.onInit())) {
                        boolean v0_4 = com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.register(this.mClientMessenger);
                        if (v0_4) {
                            String v2_1 = v0_4.getBoolean("EXTRA_RESULT_BOOL");
                            String v4_1 = new StringBuilder();
                            v4_1.append("register success: ");
                            v4_1.append(v2_1);
                            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", v4_1.toString());
                            boolean v0_6 = ((android.os.Messenger) v0_4.getParcelable("EXTRA_RESULT_MESSENGER"));
                            if (v0_6) {
                                if ((this.mServerMessenger == null) || (!com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(this.mServerMessenger))) {
                                    this.mServerMessenger = new android.os.Messenger(v0_6.getBinder());
                                }
                                boolean v0_8 = this.isSupport();
                                String v3_2 = new StringBuilder();
                                v3_2.append("register mServerMessenger: ");
                                v3_2.append(this.mServerMessenger);
                                v3_2.append(" isSupport: ");
                                v3_2.append(v0_8);
                                com.yunke.dispatcher.api.AssistLog.info("AssistCallService", v3_2.toString());
                                return v0_8;
                            } else {
                                com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "register serverMessenger is null");
                                return 0;
                            }
                        } else {
                            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "register result is null");
                            return 0;
                        }
                    } else {
                        com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "onInit not init");
                        return 0;
                    }
                } else {
                    com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "registerSync isSupport true");
                    return 1;
                }
            } else {
                com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "registerSync not register");
                return 0;
            }
        } else {
            return 0;
        }
    }

    private void startBinderCheck(long p5)
    {
        if ((this.isRegister()) && (!this.isStopBinderCheck())) {
            this.mCallHandler.removeMessages(1);
            if (p5 >= 0) {
                this.mCallHandler.sendEmptyMessageDelayed(1, p5);
            }
        }
        return;
    }

    private void stopBinderCheck()
    {
        this.mCallHandler.removeMessages(1);
        return;
    }

    private void unregisterScreenOnOffListener()
    {
        if (this.mScreenOnOffListener != null) {
            com.yunke.dispatcher.api.base.ReceiverManager.get().unregister(this.mScreenOnOffListener);
            this.mScreenOnOffListener = 0;
            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "unregisterScreenOnOffListener set null");
            return;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "unregisterScreenOnOffListener is null");
            return;
        }
    }

    private void unregisterServiceReadyListener()
    {
        if (this.mServiceReadyListener != null) {
            com.yunke.dispatcher.api.base.ReceiverManager.get().unregister(this.mServiceReadyListener);
            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "unregisterServiceReadyListener set null");
            this.mServiceReadyListener = 0;
            return;
        } else {
            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "unregisterServiceReadyListener is null");
            return;
        }
    }

    public void disableAutoRetry()
    {
        try {
            this.mBinderCheckInterval = -1;
            this.stopBinderCheck();
            this.unregisterScreenOnOffListener();
            this.unregisterServiceReadyListener();
            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", "disableAutoRetry");
            return;
        } catch (Throwable v0_2) {
            throw v0_2;
        }
    }

    public boolean dispatchGesture(int p2, int p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.dispatchGesture(this.mServerMessenger, p2, p3);
        } else {
            return 0;
        }
    }

    public boolean dispatchGesture(android.accessibilityservice.GestureDescription p1, android.accessibilityservice.AccessibilityService$GestureResultCallback p2, android.os.Handler p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.dispatchGesture(this.mServerMessenger, p1, p2);
        } else {
            return 0;
        }
    }

    public void enableAutoRetry(long p3)
    {
        if (this.isRegister()) {
            if (p3 > 0) {
                this.mBinderCheckInterval = p3;
            }
            Throwable v3_4 = com.yunke.dispatcher.api.base.AppEnv.getAppContext();
            this.registerScreenOnOffListener(v3_4);
            this.registerServiceReadyListener(v3_4);
            this.startBinderCheck(this.mBinderCheckInterval);
            String v4_1 = new StringBuilder();
            v4_1.append("enableAutoRetry intervalMillis: ");
            v4_1.append(this.mBinderCheckInterval);
            com.yunke.dispatcher.api.AssistLog.info("AssistCallService", v4_1.toString());
            return;
        } else {
            return;
        }
    }

    public java.util.List findAccessibilityNodeInfosByText(android.view.accessibility.AccessibilityNodeInfo p2, String p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.findAccessibilityNodeInfosByText(this.mServerMessenger, p2, p3);
        } else {
            return new java.util.ArrayList();
        }
    }

    public java.util.List findAccessibilityNodeInfosByViewId(android.view.accessibility.AccessibilityNodeInfo p2, String p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.findAccessibilityNodeInfosByViewId(this.mServerMessenger, p2, p3);
        } else {
            return new java.util.ArrayList();
        }
    }

    public android.view.accessibility.AccessibilityNodeInfo getChild(android.view.accessibility.AccessibilityNodeInfo p2, int p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getChild(this.mServerMessenger, p2, p3);
        } else {
            return 0;
        }
    }

    public java.util.Map getMatchAllDescListByCurRootView(java.util.List p2, long p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchAllDescListByCurRootView(this.mServerMessenger, p2, p3);
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public java.util.Map getMatchAllDescListByEachInfo(java.util.List p2, long p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchAllDescListByEachInfo(this.mServerMessenger, p2, p3);
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public java.util.Map getMatchAllTextListByCurRootView(java.util.List p2, long p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchAllTextListByCurRootView(this.mServerMessenger, p2, p3);
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public java.util.Map getMatchAllTextListByEachInfo(java.util.List p2, long p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchAllTextListByEachInfo(this.mServerMessenger, p2, p3);
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public java.util.List getMatchDescListByCurRootView(java.util.List p2, long p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchDescListByCurRootView(this.mServerMessenger, p2, p3);
        } else {
            return new java.util.ArrayList();
        }
    }

    public java.util.List getMatchDescListByEachInfo(java.util.List p2, long p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchDescListByEachInfo(this.mServerMessenger, p2, p3);
        } else {
            return new java.util.ArrayList();
        }
    }

    public java.util.Map getMatchListByEachInfo(java.util.List p2, boolean p3, long p4)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchListByEachInfo(this.mServerMessenger, p2, p3, p4);
        } else {
            return new java.util.LinkedHashMap();
        }
    }

    public java.util.List getMatchTextListByCurRootView(java.util.List p2, long p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchTextListByCurRootView(this.mServerMessenger, p2, p3);
        } else {
            return new java.util.ArrayList();
        }
    }

    public java.util.List getMatchTextListByEachInfo(java.util.List p2, long p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getMatchTextListByEachInfo(this.mServerMessenger, p2, p3);
        } else {
            return new java.util.ArrayList();
        }
    }

    public android.view.accessibility.AccessibilityNodeInfo getParent(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getParent(this.mServerMessenger, p2);
        } else {
            return 0;
        }
    }

    public android.view.accessibility.AccessibilityNodeInfo getRootInActiveWindow()
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getRootInActiveWindow(this.mServerMessenger);
        } else {
            return 0;
        }
    }

    public int getVersionCode()
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getVersionCode(this.mServerMessenger);
        } else {
            return 0;
        }
    }

    public android.view.accessibility.AccessibilityWindowInfo getWindow(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getWindow(this.mServerMessenger, p2);
        } else {
            return 0;
        }
    }

    public android.view.accessibility.AccessibilityWindowInfo getWindowChild(android.view.accessibility.AccessibilityWindowInfo p2, int p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getWindowChild(this.mServerMessenger, p2, p3);
        } else {
            return 0;
        }
    }

    public android.view.accessibility.AccessibilityWindowInfo getWindowParent(android.view.accessibility.AccessibilityWindowInfo p2)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getWindowParent(this.mServerMessenger, p2);
        } else {
            return 0;
        }
    }

    public android.view.accessibility.AccessibilityNodeInfo getWindowRoot(android.view.accessibility.AccessibilityWindowInfo p2)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getWindowRoot(this.mServerMessenger, p2);
        } else {
            return 0;
        }
    }

    public java.util.List getWindows()
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getWindows(this.mServerMessenger);
        } else {
            return new java.util.ArrayList();
        }
    }

    public com.yunke.dispatcher.api.wx.bean.WxChatBox getWxChatBoxNow(long p2)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getWxChatBoxNow(this.mServerMessenger, p2);
        } else {
            return new com.yunke.dispatcher.api.wx.bean.WxChatBox();
        }
    }

    public com.yunke.dispatcher.api.wx.bean.WxChatBox getWxChatBoxNow(long p2, String p4)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.getWxChatBoxNow(this.mServerMessenger, p2, p4);
        } else {
            return new com.yunke.dispatcher.api.wx.bean.WxChatBox();
        }
    }

    public boolean handleMessage(android.os.Message p3)
    {
        if (p3 != null) {
            if (p3.what != 1) {
                android.os.Bundle v3_2 = p3.getData();
                if (v3_2 != null) {
                    this.handle(v3_2);
                    return 1;
                } else {
                    return 1;
                }
            } else {
                this.mCallHandler.post(new v2.e(this));
                return 1;
            }
        } else {
            return 1;
        }
    }

    public boolean isRegister()
    {
        return this.isRegister.get();
    }

    public boolean isSupport()
    {
        if ((!this.isRegister()) || ((this.mServerMessenger == null) || ((!com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.isMessengerValid(this.mServerMessenger)) || (!com.yunke.dispatcher.api.base.AppEnv.isInitContext())))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isSupportOrRetryConnect()
    {
        if ((!this.isSupport()) && (!this.retryConnect())) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean performAction(android.view.accessibility.AccessibilityNodeInfo p2, int p3)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.performAction(this.mServerMessenger, p2, p3);
        } else {
            return 0;
        }
    }

    public boolean performAction(android.view.accessibility.AccessibilityNodeInfo p2, int p3, android.os.Bundle p4)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.performAction(this.mServerMessenger, p2, p3, p4);
        } else {
            return 0;
        }
    }

    public boolean performGlobalAction(int p2)
    {
        if (this.isSupportOrRetryConnect()) {
            return com.yunke.dispatcher.api.assist.wrapper.AssistCallWrapper.performGlobalAction(this.mServerMessenger, p2);
        } else {
            return 0;
        }
    }

    public boolean register(android.content.Context p4, com.yunke.dispatcher.api.assist.api.IAssistManager$AccessibilityListener p5)
    {
        if (com.yunke.dispatcher.api.base.AppEnv.isInitContext()) {
            try {
            } catch (android.os.Handler v4_4) {
                int v1_1 = new StringBuilder();
                v1_1.append("register e: ");
                v1_1.append(v4_4);
                com.yunke.dispatcher.api.AssistLog.info("AssistCallService", v1_1.toString());
                return 0;
            }
            if (!this.isSupport()) {
                if (p5 != null) {
                    this.mAccessibilityListener = p5;
                }
                this.isRegister.set(1);
                this.mCallHandler.post(new v2.b(this));
                return 1;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public void registerInitListener(com.yunke.dispatcher.api.assist.api.IAssistManager$InitListener p1)
    {
        try {
            this.mInitListener = p1;
            return;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    public boolean retryConnect()
    {
        if (this.isRegister()) {
            return this.registerSync();
        } else {
            return 0;
        }
    }

    public void unregister(com.yunke.dispatcher.api.assist.api.IAssistManager$AssistManagerListener p3)
    {
        if (com.yunke.dispatcher.api.base.AppEnv.isInitContext()) {
            if (this.isRegister.get()) {
                this.isRegister.set(0);
                this.mServerMessenger = 0;
                this.mAccessibilityListener = 0;
                this.mInitListener = 0;
                this.disableAutoRetry();
                this.mCallHandler.post(new v2.a(this, p3));
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public void unregisterInitListener()
    {
        try {
            this.mInitListener = 0;
            return;
        } catch (Throwable v0_1) {
            throw v0_1;
        }
    }
}
