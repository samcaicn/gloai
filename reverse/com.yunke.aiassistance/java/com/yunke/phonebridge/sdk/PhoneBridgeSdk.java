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
    private final android.os.Handler mainHandler;
    private int reconnectDelayMs;
    private final java.util.concurrent.atomic.AtomicBoolean reconnectScheduled;
    private com.yunke.phonebridge.IPhoneBridgeInterface remoteInterface;
    private final android.content.ServiceConnection serviceConnection;

    public static synthetic void $r8$lambda$5p-Bz0wYSLkrT0nEMbNdbxke5Ys(com.yunke.phonebridge.sdk.PhoneBridgeSdk p0)
    {
        p0.onServiceDied();
        return;
    }

    static bridge synthetic android.os.Handler -$$Nest$fgetmainHandler(com.yunke.phonebridge.sdk.PhoneBridgeSdk p0)
    {
        return p0.mainHandler;
    }

    static bridge synthetic void -$$Nest$fputremoteInterface(com.yunke.phonebridge.sdk.PhoneBridgeSdk p0, com.yunke.phonebridge.IPhoneBridgeInterface p1)
    {
        p0.remoteInterface = p1;
        return;
    }

    static bridge synthetic void -$$Nest$monConnected(com.yunke.phonebridge.sdk.PhoneBridgeSdk p0, com.yunke.phonebridge.IPhoneBridgeInterface p1)
    {
        p0.onConnected(p1);
        return;
    }

    static bridge synthetic void -$$Nest$mscheduleReconnect(com.yunke.phonebridge.sdk.PhoneBridgeSdk p0)
    {
        p0.scheduleReconnect();
        return;
    }

    private PhoneBridgeSdk(android.content.Context p3)
    {
        this.bound = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.reconnectScheduled = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.reconnectDelayMs = 2000;
        this.listenerToStub = new java.util.concurrent.ConcurrentHashMap();
        this.deathRecipient = new com.yunke.phonebridge.sdk.PhoneBridgeSdk$$ExternalSyntheticLambda1(this);
        this.serviceConnection = new com.yunke.phonebridge.sdk.PhoneBridgeSdk$1(this);
        this.applicationContext = p3.getApplicationContext();
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.bind();
        return;
    }

    private void doBind()
    {
        String v2_3 = new android.content.Intent("com.yunke.phonebridge.PHONE_BRIDGE");
        v2_3.setPackage("com.yunke.phonebridge");
        v2_3.putExtra("fromPackage", this.applicationContext.getPackageName());
        try {
            android.util.Log.i("PhoneBridgeSdk", new StringBuilder("bindService isSuc: ").append(this.applicationContext.bindService(v2_3, this.serviceConnection, 1)).toString());
            return;
        } catch (Exception v1_3) {
            android.util.Log.e("PhoneBridgeSdk", "bindService failed", v1_3);
            return;
        }
    }

    private void doUnbind()
    {
        this.remoteInterface = 0;
        try {
            this.applicationContext.unbindService(this.serviceConnection);
            return;
        } catch (Exception v0_2) {
            android.util.Log.w("PhoneBridgeSdk", "unbindService ignored", v0_2);
            return;
        }
    }

    public static com.yunke.phonebridge.sdk.PhoneBridgeSdk getInstance(android.content.Context p2)
    {
        if (com.yunke.phonebridge.sdk.PhoneBridgeSdk.INSTANCE == null) {
            try {
                if (com.yunke.phonebridge.sdk.PhoneBridgeSdk.INSTANCE == null) {
                    com.yunke.phonebridge.sdk.PhoneBridgeSdk.INSTANCE = new com.yunke.phonebridge.sdk.PhoneBridgeSdk(p2);
                }
            } catch (Throwable v2_2) {
                throw v2_2;
            }
        }
        return com.yunke.phonebridge.sdk.PhoneBridgeSdk.INSTANCE;
    }

    private void onConnected(com.yunke.phonebridge.IPhoneBridgeInterface p5)
    {
        this.remoteInterface = p5;
        this.reconnectDelayMs = 2000;
        try {
            p5.asBinder().linkToDeath(this.deathRecipient, 0);
        } catch (java.util.Iterator v1_5) {
            android.util.Log.w("PhoneBridgeSdk", "linkToDeath failed", v1_5);
        }
        java.util.Iterator v1_2 = this.listenerToStub.entrySet().iterator();
        while (v1_2.hasNext()) {
            try {
                p5.registerCallback(((com.yunke.phonebridge.IAudioDataCallback) ((java.util.Map$Entry) v1_2.next()).getValue()));
            } catch (android.os.RemoteException v2_6) {
                android.util.Log.w("PhoneBridgeSdk", "re-register callback failed", v2_6);
            }
        }
        return;
    }

    private void onServiceDied()
    {
        android.util.Log.w("PhoneBridgeSdk", "PhoneBridge service died, will reconnect");
        this.remoteInterface = 0;
        this.scheduleReconnect();
        return;
    }

    private com.yunke.phonebridge.IPhoneBridgeInterface requireInterface()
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
            this.mainHandler.postDelayed(new com.yunke.phonebridge.sdk.PhoneBridgeSdk$$ExternalSyntheticLambda0(this), ((long) this.reconnectDelayMs));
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
            this.requireInterface().flushAudioTrack();
            return;
        } catch (android.os.RemoteException v0_1) {
            android.util.Log.e("PhoneBridgeSdk", "flushAudioTrack err: ", v0_1);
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
        android.os.RemoteException v0_0 = this.remoteInterface;
        if (v0_0 != null) {
            try {
                return v0_0.isSupportDevice();
            } catch (android.os.RemoteException v0_2) {
                android.util.Log.e("PhoneBridgeSdk", "isSupportDevice err: ", v0_2);
                this.onServiceDied();
                return 0;
            }
        } else {
            return 0;
        }
    }

    synthetic void lambda$scheduleReconnect$0$com-yunke-phonebridge-sdk-PhoneBridgeSdk()
    {
        this.reconnectScheduled.set(0);
        if (this.bound.get()) {
            android.util.Log.i("PhoneBridgeSdk", new StringBuilder("reconnecting to PhoneBridge service, delay=").append(this.reconnectDelayMs).append("ms").toString());
            this.doBind();
            this.reconnectDelayMs = Math.min(((int) (((double) this.reconnectDelayMs) * 4609434218613702656)), 30000);
            return;
        } else {
            return;
        }
    }

    public void registerCallback(com.yunke.phonebridge.sdk.AudioDataListener p3)
    {
        if (((com.yunke.phonebridge.IAudioDataCallback) this.listenerToStub.get(p3)) == null) {
            String v0_5 = new com.yunke.phonebridge.sdk.PhoneBridgeSdk$2(this, p3);
            this.listenerToStub.put(p3, v0_5);
            android.os.RemoteException v3_2 = this.remoteInterface;
            if (v3_2 != null) {
                try {
                    v3_2.registerCallback(v0_5);
                    return;
                } catch (android.os.RemoteException v3_1) {
                    android.util.Log.e("PhoneBridgeSdk", "registerCallback err: ", v3_1);
                    this.onServiceDied();
                }
            }
        }
        return;
    }

    public boolean restartAudioInjection()
    {
        try {
            return this.requireInterface().restartAudioInjection();
        } catch (int v0_3) {
            android.util.Log.e("PhoneBridgeSdk", "restartAudioInjection err: ", v0_3);
            this.onServiceDied();
            return 0;
        }
    }

    public void setAiAmbientPaused(boolean p3)
    {
        try {
            this.requireInterface().setAiAmbientPaused(p3);
            return;
        } catch (android.os.RemoteException v3_1) {
            android.util.Log.e("PhoneBridgeSdk", "setAiAmbientPaused err: ", v3_1);
            this.onServiceDied();
            return;
        }
    }

    public void setModelChannelConfig(String p2, int p3, boolean p4)
    {
        try {
            this.requireInterface().setModelChannelConfig(p2, p3, p4);
            return;
        } catch (android.os.RemoteException v2_1) {
            android.util.Log.e("PhoneBridgeSdk", "setModelChannelConfig err: ", v2_1);
            this.onServiceDied();
            return;
        }
    }

    public void setNotSupportAmbientModel(String p2, boolean p3)
    {
        try {
            this.requireInterface().setNotSupportAmbientModel(p2, p3);
            return;
        } catch (android.os.RemoteException v2_1) {
            android.util.Log.e("PhoneBridgeSdk", "setNotSupportAmbientModel err: ", v2_1);
            this.onServiceDied();
            return;
        }
    }

    public void startPhoneBridge()
    {
        try {
            this.requireInterface().startPhoneBridgeCustom(16000, 0, 16000, 12, 4, 3);
            return;
        } catch (android.os.RemoteException v0_1) {
            android.util.Log.e("PhoneBridgeSdk", "startPhoneBridge err: ", v0_1);
            this.onServiceDied();
            return;
        }
    }

    public void startPhoneBridge(int p8, int p9, int p10)
    {
        try {
            this.requireInterface().startPhoneBridgeCustom(16000, 0, p8, p9, p10, 3);
            return;
        } catch (android.os.RemoteException v0_1) {
            android.util.Log.e("PhoneBridgeSdk", "startPhoneBridge err: ", v0_1);
            this.onServiceDied();
            return;
        }
    }

    public void startPhoneBridge(int p8, int p9, int p10, int p11)
    {
        try {
            android.os.RemoteException v0_0 = this.requireInterface();
        } catch (android.os.RemoteException v0_1) {
            android.util.Log.e("PhoneBridgeSdk", "startPhoneBridge err: ", v0_1);
            this.onServiceDied();
            return;
        }
        if (p11 <= 0) {
            p11 = 3;
        }
        v0_0.startPhoneBridgeCustom(16000, 0, p8, p9, p10, p11);
        return;
    }

    public void startPhoneBridge(int p9, int p10, int p11, int p12, int p13, int p14, boolean p15)
    {
        try {
            android.os.RemoteException v0_0 = this.requireInterface();
        } catch (android.os.RemoteException v0_1) {
            android.util.Log.e("PhoneBridgeSdk", "startPhoneBridge err: ", v0_1);
            this.onServiceDied();
            return;
        }
        if (p14 <= 0) {
            p14 = 3;
        }
        v0_0.startPhoneBridgeCustomV2(p9, p10, p11, p12, p13, p14, p15);
        return;
    }

    public void stopPhoneBridge()
    {
        try {
            this.requireInterface().stopPhoneBridge();
            return;
        } catch (android.os.RemoteException v0_1) {
            android.util.Log.e("PhoneBridgeSdk", "stopPhoneBridge err: ", v0_1);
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
        android.os.RemoteException v3_2 = ((com.yunke.phonebridge.IAudioDataCallback) this.listenerToStub.remove(p3));
        if (v3_2 != null) {
            String v0_2 = this.remoteInterface;
            if (v0_2 != null) {
                try {
                    v0_2.unregisterCallback(v3_2);
                    return;
                } catch (android.os.RemoteException v3_3) {
                    android.util.Log.w("PhoneBridgeSdk", "unregisterCallback err: ", v3_3);
                }
            }
        }
        return;
    }
}
