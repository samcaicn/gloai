package com.yunke.enterprise.service.common.phone;
public class PhoneStateListenerManager {
    private static final com.yunke.enterprise.service.common.Singleton INSTANCE = None;
    private static final String TAG = "PhoneStateListenerManager";
    private final com.yunke.enterprise.service.common.scheduler.YkHandlerThread mHandlerThread;
    private android.net.ConnectivityManager$NetworkCallback mNetworkCallback;
    private final java.util.List mPhoneStateListeners;
    private android.content.BroadcastReceiver mReceiver;

    public static PhoneStateListenerManager()
    {
        com.yunke.enterprise.service.common.phone.PhoneStateListenerManager.INSTANCE = new com.yunke.enterprise.service.common.phone.PhoneStateListenerManager$1();
        return;
    }

    private PhoneStateListenerManager()
    {
        this.mHandlerThread = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread("PhoneStateListenerManager");
        this.mPhoneStateListeners = new java.util.ArrayList();
        return;
    }

    public synthetic PhoneStateListenerManager(int p1)
    {
        return;
    }

    public static synthetic void a(com.yunke.enterprise.service.common.phone.PhoneStateListenerManager p0, String p1)
    {
        p0.lambda$notifyPhoneStateChanged$0(p1);
        return;
    }

    public static bridge synthetic void b(com.yunke.enterprise.service.common.phone.PhoneStateListenerManager p0, String p1)
    {
        p0.notifyPhoneStateChanged(p1);
        return;
    }

    public static com.yunke.enterprise.service.common.phone.PhoneStateListenerManager getInstance()
    {
        return ((com.yunke.enterprise.service.common.phone.PhoneStateListenerManager) com.yunke.enterprise.service.common.phone.PhoneStateListenerManager.INSTANCE.get());
    }

    private void init(android.content.Context p4)
    {
        if (this.mReceiver == null) {
            this.mReceiver = new com.yunke.enterprise.service.common.phone.PhoneStateListenerManager$2(this);
            android.net.NetworkRequest v0_13 = new android.content.IntentFilter();
            v0_13.addAction("android.intent.action.SCREEN_ON");
            p4.registerReceiver(this.mReceiver, v0_13);
            com.elvishew.xlog.XLog$Log.d("PhoneStateListenerManager", "init screen on");
        }
        if (this.mNetworkCallback == null) {
            String v4_2 = ((android.net.ConnectivityManager) p4.getSystemService("connectivity"));
            if (v4_2 != null) {
                android.net.NetworkRequest v0_10 = new android.net.NetworkRequest$Builder().addCapability(12).addTransportType(1).addTransportType(0).build();
                com.yunke.enterprise.service.common.phone.PhoneStateListenerManager$3 v2_5 = new com.yunke.enterprise.service.common.phone.PhoneStateListenerManager$3(this);
                this.mNetworkCallback = v2_5;
                v4_2.registerNetworkCallback(v0_10, v2_5);
                com.elvishew.xlog.XLog$Log.d("PhoneStateListenerManager", "init network connected");
            } else {
                return;
            }
        }
        return;
    }

    private synthetic void lambda$notifyPhoneStateChanged$0(String p3)
    {
        java.util.Iterator v0_1 = this.mPhoneStateListeners.iterator();
        while (v0_1.hasNext()) {
            ((com.yunke.enterprise.service.common.phone.PhoneStateListenerManager$PhoneStateListener) v0_1.next()).onPhoneStateChanged(p3);
        }
        return;
    }

    private void notifyPhoneStateChanged(String p4)
    {
        this.mHandlerThread.post(new androidx.constraintlayout.motion.widget.a(this, p4, 20));
        return;
    }

    private void reset(android.content.Context p3)
    {
        android.net.ConnectivityManager$NetworkCallback v0_0 = this.mReceiver;
        if (v0_0 != null) {
            p3.unregisterReceiver(v0_0);
            com.elvishew.xlog.XLog$Log.d("PhoneStateListenerManager", "reset screen on");
        }
        if (this.mNetworkCallback != null) {
            String v3_2 = ((android.net.ConnectivityManager) p3.getSystemService("connectivity"));
            if (v3_2 != null) {
                v3_2.unregisterNetworkCallback(this.mNetworkCallback);
                com.elvishew.xlog.XLog$Log.d("PhoneStateListenerManager", "reset network connected");
            }
        }
        return;
    }

    public void addListener(android.content.Context p2, com.yunke.enterprise.service.common.phone.PhoneStateListenerManager$PhoneStateListener p3)
    {
        if ((p2 != null) && (p3 != null)) {
            try {
                if (!this.mPhoneStateListeners.contains(p3)) {
                    this.mPhoneStateListeners.add(p3);
                }
            } catch (Throwable v2_1) {
                throw v2_1;
            }
            this.init(p2);
            return;
        } else {
            com.elvishew.xlog.XLog$Log.e("PhoneStateListenerManager", "addListener: context or listener is null");
            return;
        }
    }

    public void removeListener(android.content.Context p2, com.yunke.enterprise.service.common.phone.PhoneStateListenerManager$PhoneStateListener p3)
    {
        if ((p2 != null) && (p3)) {
            try {
                this.mPhoneStateListeners.remove(p3);
            } catch (Throwable v2_1) {
                throw v2_1;
            }
            if (this.mPhoneStateListeners.isEmpty()) {
                this.reset(p2);
            }
            return;
        } else {
            com.elvishew.xlog.XLog$Log.e("PhoneStateListenerManager", "removeListener: context or listener is null");
            return;
        }
    }
}
