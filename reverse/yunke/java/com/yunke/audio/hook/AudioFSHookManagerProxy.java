package com.yunke.audio.hook;
public class AudioFSHookManagerProxy {
    private static final String REQUIRED_PERMISSION = "com.yunke.audio.hook.permission";
    private static final String SERVICE_ACTION = "com.yunke.audio.hook.AUDIO_HOOK_PROXY_SERVICE";
    private static final String SERVICE_PACKAGE = "com.yunke.seeder_director";
    private static final String TAG = "AudioFSHookManagerProxy";
    private static volatile com.yunke.audio.hook.AudioFSHookManagerProxy sInstance;
    private volatile android.hardware.HookAudioListener mCallback;
    private volatile com.yunke.audio.hook.AudioFSHookManagerProxy$ServiceConnectionCallback mConnectionCallback;
    private android.content.Context mContext;
    private final Object mLock;
    private com.yunke.audio.hook.IAudioHookProxyService mService;
    private boolean mServiceConnected;
    private final android.content.ServiceConnection mServiceConnection;
    private volatile com.yunke.audio.hook.AudioFSHookManagerProxy$IHookAudioListenerWrapper mWrapper;

    private AudioFSHookManagerProxy()
    {
        this.mLock = new Object();
        this.mServiceConnected = 0;
        this.mServiceConnection = new com.yunke.audio.hook.AudioFSHookManagerProxy$1(this);
        return;
    }

    public static bridge synthetic com.yunke.audio.hook.AudioFSHookManagerProxy$ServiceConnectionCallback a(com.yunke.audio.hook.AudioFSHookManagerProxy p0)
    {
        return p0.mConnectionCallback;
    }

    public static bridge synthetic Object b(com.yunke.audio.hook.AudioFSHookManagerProxy p0)
    {
        return p0.mLock;
    }

    public static bridge synthetic void c(com.yunke.audio.hook.AudioFSHookManagerProxy p0, android.hardware.HookAudioListener p1)
    {
        p0.mCallback = p1;
        return;
    }

    public static bridge synthetic void d(com.yunke.audio.hook.AudioFSHookManagerProxy p0, com.yunke.audio.hook.IAudioHookProxyService p1)
    {
        p0.mService = p1;
        return;
    }

    public static bridge synthetic void e(com.yunke.audio.hook.AudioFSHookManagerProxy p0, boolean p1)
    {
        p0.mServiceConnected = p1;
        return;
    }

    public static bridge synthetic void f(com.yunke.audio.hook.AudioFSHookManagerProxy p0, com.yunke.audio.hook.AudioFSHookManagerProxy$IHookAudioListenerWrapper p1)
    {
        p0.mWrapper = p1;
        return;
    }

    public static com.yunke.audio.hook.AudioFSHookManagerProxy getInstance()
    {
        if (com.yunke.audio.hook.AudioFSHookManagerProxy.sInstance == null) {
            if (com.yunke.audio.hook.AudioFSHookManagerProxy.sInstance == null) {
                com.yunke.audio.hook.AudioFSHookManagerProxy.sInstance = new com.yunke.audio.hook.AudioFSHookManagerProxy();
            }
        }
        return com.yunke.audio.hook.AudioFSHookManagerProxy.sInstance;
    }

    private void notifyConnectionFailed(String p1)
    {
        com.yunke.audio.hook.AudioFSHookManagerProxy$ServiceConnectionCallback v0_1 = this.mConnectionCallback;
        if (v0_1 != null) {
            v0_1.onServiceConnectionFailed(p1);
        }
        return;
    }

    private boolean unregisterHookListenerLocked()
    {
        if ((this.mCallback != null) && (this.mWrapper != null)) {
            String v0_10 = this.mService;
            if (v0_10 != null) {
                try {
                    v0_10.unRegisterHookListener(this.mWrapper);
                    String v4_0 = new Object[0];
                    timber.log.Timber.f("AudioFSHookManagerProxy").a("unregisterHookListener success", v4_0);
                } catch (String v0_4) {
                    timber.log.Timber$b v1_3 = timber.log.Timber.f("AudioFSHookManagerProxy");
                    String v3_4 = new StringBuilder("unregisterHookListener SecurityException: ");
                    v3_4.append(v0_4.getMessage());
                    Object[] v2_3 = new Object[0];
                    v1_3.r(v3_4.toString(), v2_3);
                } catch (String v0_3) {
                    Object[] v2_2 = new Object[0];
                    timber.log.Timber.f("AudioFSHookManagerProxy").t(v0_3, "unregisterHookListener RemoteException", v2_2);
                } catch (String v0_2) {
                    Object[] v2_0 = new Object[0];
                    timber.log.Timber.f("AudioFSHookManagerProxy").t(v0_2, "unregisterHookListener Exception", v2_0);
                }
            }
            this.mCallback = 0;
            this.mWrapper = 0;
            return 1;
        } else {
            String v0_9 = new Object[0];
            timber.log.Timber.f("AudioFSHookManagerProxy").r("No callback to unregister", v0_9);
            return 0;
        }
    }

    public boolean connectService()
    {
        StringBuilder v4_12 = new Object[0];
        timber.log.Timber.f("AudioFSHookManagerProxy").a("connectService", v4_12);
        if ((!this.mServiceConnected) || (this.mService == null)) {
            if (this.mContext != null) {
                if (this.hasRequiredPermission()) {
                    try {
                        StringBuilder v4_5 = new android.content.Intent("com.yunke.audio.hook.AUDIO_HOOK_PROXY_SERVICE");
                        v4_5.setPackage("com.yunke.seeder_director");
                        this.mContext.startService(v4_5);
                        StringBuilder v4_6 = this.mContext.bindService(v4_5, this.mServiceConnection, 65);
                        timber.log.Timber.f("AudioFSHookManagerProxy").a("bindService result: %s", new Object[] {Boolean.valueOf(v4_6)}));
                    } catch (SecurityException v1_1) {
                        Object[] v6_3 = new Object[0];
                        timber.log.Timber.f("AudioFSHookManagerProxy").t(v1_1, "connectService SecurityException", v6_3);
                        StringBuilder v4_15 = new StringBuilder("Security exception: ");
                        v4_15.append(v1_1.getMessage());
                        this.notifyConnectionFailed(v4_15.toString());
                        return 0;
                    } catch (String v0_1) {
                        Object[] v6_2 = new Object[0];
                        timber.log.Timber.f("AudioFSHookManagerProxy").t(v0_1, "connectService error", v6_2);
                        StringBuilder v4_10 = new StringBuilder("Exception: ");
                        v4_10.append(v0_1.getMessage());
                        this.notifyConnectionFailed(v4_10.toString());
                        return 0;
                    }
                    if (v4_6 == null) {
                        this.notifyConnectionFailed("Failed to bind service - service may not be available");
                    }
                    return v4_6;
                } else {
                    StringBuilder v4_16 = new Object[0];
                    timber.log.Timber.f("AudioFSHookManagerProxy").r("Missing required permission: com.yunke.audio.hook.permission", v4_16);
                    this.notifyConnectionFailed("Missing required permission: com.yunke.audio.hook.permission");
                    return 0;
                }
            } else {
                StringBuilder v4_17 = new Object[0];
                timber.log.Timber.f("AudioFSHookManagerProxy").r("Context not initialized", v4_17);
                this.notifyConnectionFailed("Context not initialized");
                return 0;
            }
        } else {
            SecurityException v1_5 = new Object[0];
            timber.log.Timber.f("AudioFSHookManagerProxy").a("Service already connected", v1_5);
            return 1;
        }
    }

    public void disconnectService()
    {
        Exception v2_4 = new Object[0];
        timber.log.Timber.f("AudioFSHookManagerProxy").a("disconnectService", v2_4);
        try {
            if ((this.mContext != null) && (this.mServiceConnected)) {
                if (this.mCallback != null) {
                    this.unregisterHookListener();
                }
                try {
                    this.mContext.unbindService(this.mServiceConnection);
                } catch (Exception v2_3) {
                    Object[] v5 = new Object[0];
                    timber.log.Timber.f("AudioFSHookManagerProxy").t(v2_3, "unbindService error", v5);
                }
                this.mServiceConnected = 0;
                this.mService = 0;
            }
        } catch (Throwable v6_1) {
            throw v6_1;
        }
        return;
    }

    public String getRequiredPermission()
    {
        return "com.yunke.audio.hook.permission";
    }

    public boolean hasRegisteredListener()
    {
        if (this.mCallback == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasRequiredPermission()
    {
        return 1;
    }

    public void initialize(android.content.Context p4)
    {
        Object[] v1_1 = new Object[0];
        timber.log.Timber.f("AudioFSHookManagerProxy").a("initialize", v1_1);
        this.mContext = p4.getApplicationContext();
        return;
    }

    public boolean isServiceConnected()
    {
        if ((!this.mServiceConnected) || (this.mService == null)) {
            int v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        return v2_2;
    }

    public boolean registerHookListener(android.hardware.HookAudioListener p7)
    {
        Object[] v3_11 = new Object[0];
        timber.log.Timber.f("AudioFSHookManagerProxy").a("registerHookListener", v3_11);
        if (p7 != null) {
            try {
                if (this.mServiceConnected) {
                    if (this.mService != null) {
                        if (this.mCallback != null) {
                            Object[] v5 = new Object[0];
                            timber.log.Timber.f("AudioFSHookManagerProxy").r("registerHookListener: replacing existing callback", v5);
                            this.unregisterHookListenerLocked();
                        }
                        this.mWrapper = new com.yunke.audio.hook.AudioFSHookManagerProxy$IHookAudioListenerWrapper(p7);
                        this.mService.registerHookListener(this.mWrapper);
                        this.mCallback = p7;
                        Object[] v3_8 = new Object[0];
                        timber.log.Timber.f("AudioFSHookManagerProxy").a("registerHookListener success", v3_8);
                        return 1;
                    } else {
                    }
                }
            } catch (String v6_11) {
                throw v6_11;
            }
            String v0_4 = new Object[0];
            timber.log.Timber.f("AudioFSHookManagerProxy").r("Service not connected", v0_4);
            return 0;
        } else {
            timber.log.Timber$b v7_9 = new Object[0];
            timber.log.Timber.f("AudioFSHookManagerProxy").r("registerHookListener: callback is null", v7_9);
            return 0;
        }
    }

    public void setServiceConnectionCallback(com.yunke.audio.hook.AudioFSHookManagerProxy$ServiceConnectionCallback p1)
    {
        this.mConnectionCallback = p1;
        return;
    }

    public boolean unregisterHookListener()
    {
        Object[] v1_1 = new Object[0];
        timber.log.Timber.f("AudioFSHookManagerProxy").a("unregisterHookListener", v1_1);
        try {
            return this.unregisterHookListenerLocked();
        } catch (Throwable v3_1) {
            throw v3_1;
        }
    }
}
