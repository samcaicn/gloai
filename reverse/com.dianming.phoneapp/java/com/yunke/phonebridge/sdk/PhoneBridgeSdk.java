package com.yunke.phonebridge.sdk;
public class PhoneBridgeSdk {
    private static final String ACTION_PHONE_BRIDGE = "com.yunke.phonebridge.PHONE_BRIDGE";
    private static volatile com.yunke.phonebridge.sdk.PhoneBridgeSdk INSTANCE = None;
    private static final double RECONNECT_BACKOFF = 16376;
    private static final int RECONNECT_DELAY_MS = 2000;
    private static final int RECONNECT_MAX_DELAY_MS = 30000;
    private static final String SERVICE_PACKAGE = "com.yunke.phonebridge";
    private static final String TAG = "PhoneBridgeSdk";
    private final android.content.Context applicationContext;
    private final java.util.concurrent.atomic.AtomicBoolean bound;
    private final android.os.IBinder$DeathRecipient deathRecipient;
    private final java.util.Map listenerToStub;
    private com.yunke.phonebridge.sdk.g logListener;
    private final android.os.Handler mainHandler;
    private int reconnectDelayMs;
    private final java.util.concurrent.atomic.AtomicBoolean reconnectScheduled;
    private com.yunke.phonebridge.b remoteInterface;
    private final android.content.ServiceConnection serviceConnection;

    private PhoneBridgeSdk(android.content.Context p3)
    {
        this.bound = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.reconnectScheduled = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.reconnectDelayMs = 2000;
        this.listenerToStub = new java.util.concurrent.ConcurrentHashMap();
        this.deathRecipient = new com.yunke.phonebridge.sdk.d(this);
        this.serviceConnection = new com.yunke.phonebridge.sdk.PhoneBridgeSdk$a(this);
        this.applicationContext = p3.getApplicationContext();
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.bind();
        return;
    }

    public static synthetic void a(com.yunke.phonebridge.sdk.PhoneBridgeSdk p0)
    {
        p0.onServiceDied();
        return;
    }

    static synthetic void access$000(com.yunke.phonebridge.sdk.PhoneBridgeSdk p0, com.yunke.phonebridge.b p1)
    {
        p0.onConnected(p1);
        return;
    }

    static synthetic void access$100(com.yunke.phonebridge.sdk.PhoneBridgeSdk p0, String p1)
    {
        p0.printLog(p1);
        return;
    }

    static synthetic com.yunke.phonebridge.b access$202(com.yunke.phonebridge.sdk.PhoneBridgeSdk p0, com.yunke.phonebridge.b p1)
    {
        p0.remoteInterface = p1;
        return p1;
    }

    static synthetic void access$300(com.yunke.phonebridge.sdk.PhoneBridgeSdk p0)
    {
        p0.scheduleReconnect();
        return;
    }

    static synthetic android.os.Handler access$400(com.yunke.phonebridge.sdk.PhoneBridgeSdk p0)
    {
        return p0.mainHandler;
    }

    public static synthetic void b(com.yunke.phonebridge.sdk.PhoneBridgeSdk p4)
    {
        p4.reconnectScheduled.set(0);
        if (p4.bound.get()) {
            int v0_10 = new StringBuilder();
            v0_10.append("reconnecting to PhoneBridge service, delay=");
            v0_10.append(p4.reconnectDelayMs);
            v0_10.append("ms");
            void v4_2 = p4.printLog(v0_10.toString()).doBind();
            v4_2.reconnectDelayMs = Math.min(((int) (((double) v4_2.reconnectDelayMs) * 4609434218613702656)), 30000);
            return;
        } else {
            return;
        }
    }

    private void doBind()
    {
        String v0_2 = new android.content.Intent("com.yunke.phonebridge.PHONE_BRIDGE");
        v0_2.setPackage("com.yunke.phonebridge");
        v0_2.putExtra("fromPackage", this.applicationContext.getPackageName());
        try {
            String v0_1 = this.applicationContext.bindService(v0_2, this.serviceConnection, 1);
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("bindService isSuc: ");
            v1_3.append(v0_1);
            this.printLog(v1_3.toString());
            return;
        } catch (String v0_4) {
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("bindService failed: ");
            v1_5.append(v0_4.getMessage());
            this.printLog(v1_5.toString());
            return;
        }
    }

    private void doUnbind()
    {
        this.remoteInterface = 0;
        try {
            this.applicationContext.unbindService(this.serviceConnection);
            return;
        } catch (String v0_4) {
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("unbindService ignored: ");
            v1_2.append(v0_4.getMessage());
            this.printLog(v1_2.toString());
            return;
        }
    }

    public static com.yunke.phonebridge.sdk.PhoneBridgeSdk getInstance(android.content.Context p2)
    {
        if (com.yunke.phonebridge.sdk.PhoneBridgeSdk.INSTANCE == null) {
            if (com.yunke.phonebridge.sdk.PhoneBridgeSdk.INSTANCE == null) {
                com.yunke.phonebridge.sdk.PhoneBridgeSdk.INSTANCE = new com.yunke.phonebridge.sdk.PhoneBridgeSdk(p2);
            }
        }
        return com.yunke.phonebridge.sdk.PhoneBridgeSdk.INSTANCE;
    }

    private void onConnected(com.yunke.phonebridge.b p5)
    {
        this.remoteInterface = p5;
        this.reconnectDelayMs = 2000;
        try {
            p5.asBinder().linkToDeath(this.deathRecipient, 0);
        } catch (java.util.Iterator v0_7) {
            String v1_0 = new StringBuilder();
            v1_0.append("linkToDeath failed: ");
            v1_0.append(v0_7.getMessage());
            this.printLog(v1_0.toString());
        }
        java.util.Iterator v0_5 = this.listenerToStub.entrySet().iterator();
        while (v0_5.hasNext()) {
            try {
                p5.n0(((com.yunke.phonebridge.a) ((java.util.Map$Entry) v0_5.next()).getValue()));
            } catch (String v1_6) {
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("re-register callback failed: ");
                v2_2.append(v1_6.getMessage());
                this.printLog(v2_2.toString());
            }
        }
        return;
    }

    private void onServiceDied()
    {
        this.printLog("PhoneBridge service died, will reconnect");
        this.remoteInterface = 0;
        this.scheduleReconnect();
        return;
    }

    private void printLog(String p2)
    {
        com.yunke.phonebridge.sdk.g v0 = this.logListener;
        if (v0 != null) {
            v0.a(p2);
        }
        return;
    }

    private com.yunke.phonebridge.b requireInterface()
    {
        IllegalStateException v0_0 = this.remoteInterface;
        if (v0_0 == null) {
            throw new IllegalStateException("未连接至 PhoneBridge 服务，请先调用 bind() 并确保服务端应用已安装并运行");
        } else {
            return v0_0;
        }
    }

    private void scheduleReconnect()
    {
        if ((this.bound.get()) && (!this.reconnectScheduled.getAndSet(1))) {
            this.mainHandler.postDelayed(new com.yunke.phonebridge.sdk.c(this), ((long) this.reconnectDelayMs));
        }
        return;
    }

    public void bind()
    {
        if (!this.isConnected()) {
            this.bound.set(1);
            this.doBind();
            return;
        } else {
            return;
        }
    }

    public void flushAudioTrack()
    {
        try {
            this.requireInterface().l0();
            return;
        } catch (String v0_3) {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("flushAudioTrack err: ");
            v1_1.append(v0_3.getMessage());
            this.printLog(v1_1.toString());
            this.onServiceDied();
            return;
        }
    }

    public boolean isConnected()
    {
        if (this.remoteInterface == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isSupportDevice()
    {
        String v0_0 = this.remoteInterface;
        if (v0_0 != null) {
            try {
                return v0_0.j0();
            } catch (String v0_4) {
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("isSupportDevice err: ");
                v2_1.append(v0_4.getMessage());
                this.printLog(v2_1.toString());
                this.onServiceDied();
                return 0;
            }
        } else {
            return 0;
        }
    }

    public void registerCallback(com.yunke.phonebridge.sdk.AudioDataListener p3)
    {
        if (((com.yunke.phonebridge.a) this.listenerToStub.get(p3)) == null) {
            StringBuilder v0_6 = new com.yunke.phonebridge.sdk.PhoneBridgeSdk$b(this, p3);
            this.listenerToStub.put(p3, v0_6);
            String v3_4 = this.remoteInterface;
            if (v3_4 != null) {
                try {
                    v3_4.n0(v0_6);
                    return;
                } catch (String v3_1) {
                    StringBuilder v0_2 = new StringBuilder();
                    v0_2.append("registerCallback err: ");
                    v0_2.append(v3_1.getMessage());
                    this.printLog(v0_2.toString());
                    this.onServiceDied();
                }
            }
        }
        return;
    }

    public boolean restartAudioInjection()
    {
        try {
            return this.requireInterface().F();
        } catch (int v0_5) {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("restartAudioInjection err: ");
            v1_1.append(v0_5.getMessage());
            this.printLog(v1_1.toString());
            this.onServiceDied();
            return 0;
        }
    }

    public void sendAudioData(byte[] p3)
    {
        try {
            this.requireInterface().A0(p3);
            return;
        } catch (String v3_3) {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("sendAudioData err: ");
            v0_2.append(v3_3.getMessage());
            this.printLog(v0_2.toString());
            this.onServiceDied();
            return;
        }
    }

    public void setAiAmbientPaused(boolean p3)
    {
        try {
            this.requireInterface().v0(p3);
            return;
        } catch (String v3_3) {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("setAiAmbientPaused err: ");
            v0_2.append(v3_3.getMessage());
            this.printLog(v0_2.toString());
            this.onServiceDied();
            return;
        }
    }

    public void setModelChannelConfig(String p2, int p3, boolean p4)
    {
        try {
            this.requireInterface().Z(p2, p3, p4);
            return;
        } catch (String v2_3) {
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("setModelChannelConfig err: ");
            v3_2.append(v2_3.getMessage());
            this.printLog(v3_2.toString());
            this.onServiceDied();
            return;
        }
    }

    public void setNotSupportAmbientModel(String p2, boolean p3)
    {
        try {
            this.requireInterface().d0(p2, p3);
            return;
        } catch (String v2_3) {
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("setNotSupportAmbientModel err: ");
            v3_2.append(v2_3.getMessage());
            this.printLog(v3_2.toString());
            this.onServiceDied();
            return;
        }
    }

    public void startLogCatch(com.yunke.phonebridge.sdk.g p1)
    {
        this.logListener = p1;
        return;
    }

    public void startPhoneBridge()
    {
        try {
            this.requireInterface().N(16000, 0, 16000, 12, 4, 3);
            return;
        } catch (String v0_1) {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("startPhoneBridge err: ");
            v1_1.append(v0_1.getMessage());
            this.printLog(v1_1.toString());
            this.onServiceDied();
            return;
        }
    }

    public void startPhoneBridge(int p8, int p9, int p10)
    {
        try {
            this.requireInterface().N(16000, 0, p8, p9, p10, 3);
            return;
        } catch (android.os.RemoteException v0_1) {
            String v8_1 = v0_1;
            StringBuilder v9_2 = new StringBuilder();
            v9_2.append("startPhoneBridge err: ");
            v9_2.append(v8_1.getMessage());
            this.printLog(v9_2.toString());
            this.onServiceDied();
            return;
        }
    }

    public void startPhoneBridge(int p8, int p9, int p10, int p11)
    {
        try {
            android.os.RemoteException v0_0 = this.requireInterface();
        } catch (android.os.RemoteException v0_1) {
            String v8_3 = v0_1;
            StringBuilder v9_2 = new StringBuilder();
            v9_2.append("startPhoneBridge err: ");
            v9_2.append(v8_3.getMessage());
            this.printLog(v9_2.toString());
            this.onServiceDied();
            return;
        }
        if (p11 <= 0) {
            p11 = 3;
        }
        v0_0.N(16000, 0, p8, p9, p10, p11);
        return;
    }

    public void startPhoneBridge(int p9, int p10, int p11, int p12, int p13, int p14, boolean p15)
    {
        try {
            android.os.RemoteException v0_0 = this.requireInterface();
        } catch (android.os.RemoteException v0_1) {
            String v9_3 = v0_1;
            StringBuilder v10_2 = new StringBuilder();
            v10_2.append("startPhoneBridge err: ");
            v10_2.append(v9_3.getMessage());
            this.printLog(v10_2.toString());
            this.onServiceDied();
            return;
        }
        if (p14 <= 0) {
            p14 = 3;
        }
        v0_0.o0(p9, p10, p11, p12, p13, p14, p15);
        return;
    }

    public void stopPhoneBridge()
    {
        try {
            this.requireInterface().a0();
            return;
        } catch (String v0_3) {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("stopPhoneBridge err: ");
            v1_1.append(v0_3.getMessage());
            this.printLog(v1_1.toString());
            this.onServiceDied();
            return;
        }
    }

    public void unbind()
    {
        this.reconnectScheduled.set(0);
        this.bound.set(0);
        this.doUnbind();
        return;
    }

    public void unregisterCallback(com.yunke.phonebridge.sdk.AudioDataListener p3)
    {
        String v3_4 = ((com.yunke.phonebridge.a) this.listenerToStub.remove(p3));
        if (v3_4 != null) {
            StringBuilder v0_3 = this.remoteInterface;
            if (v0_3 != null) {
                try {
                    v0_3.Y(v3_4);
                    return;
                } catch (String v3_5) {
                    StringBuilder v0_2 = new StringBuilder();
                    v0_2.append("unregisterCallback err: ");
                    v0_2.append(v3_5.getMessage());
                    this.printLog(v0_2.toString());
                }
            }
        }
        return;
    }
}
