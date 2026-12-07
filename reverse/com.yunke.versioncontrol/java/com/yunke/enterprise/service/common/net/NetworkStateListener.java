package com.yunke.enterprise.service.common.net;
public class NetworkStateListener {
    private static final long CHECK_DELAY_MS = 1000;
    private static final String TAG = "DeviceStatusMonitor:NetworkStateListener";
    private final android.content.Context mContext;
    private final Runnable mDelayedCheck;
    private android.net.ConnectivityManager$NetworkCallback mNetworkCallback;
    private com.yunke.enterprise.service.common.performance.DeviceStatus sNetworkStatus;
    private final java.util.concurrent.atomic.AtomicBoolean sRegister;

    public NetworkStateListener(android.content.Context p3)
    {
        this.sRegister = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.mDelayedCheck = new com.yunke.enterprise.service.common.net.NetworkStateListener$4(this);
        this.mContext = p3;
        return;
    }

    public static bridge synthetic android.content.Context a(com.yunke.enterprise.service.common.net.NetworkStateListener p0)
    {
        return p0.mContext;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.performance.DeviceStatus b(com.yunke.enterprise.service.common.net.NetworkStateListener p0)
    {
        return p0.sNetworkStatus;
    }

    public static bridge synthetic java.util.concurrent.atomic.AtomicBoolean c(com.yunke.enterprise.service.common.net.NetworkStateListener p0)
    {
        return p0.sRegister;
    }

    public static bridge synthetic void d(com.yunke.enterprise.service.common.net.NetworkStateListener p0, com.yunke.enterprise.service.common.performance.DeviceStatus p1)
    {
        p0.sNetworkStatus = p1;
        return;
    }

    public static bridge synthetic void e(com.yunke.enterprise.service.common.net.NetworkStateListener p0, android.content.Context p1)
    {
        p0.registerInner(p1);
        return;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.performance.DeviceStatus f(com.yunke.enterprise.service.common.net.NetworkStateListener p0, android.content.Context p1)
    {
        return p0.resolveStatus(p1);
    }

    public static bridge synthetic void g(com.yunke.enterprise.service.common.net.NetworkStateListener p0, android.content.Context p1)
    {
        p0.unregisterInner(p1);
        return;
    }

    private android.net.ConnectivityManager getConnectivityManager(android.content.Context p2)
    {
        return ((android.net.ConnectivityManager) p2.getSystemService("connectivity"));
    }

    public static bridge synthetic void h(com.yunke.enterprise.service.common.net.NetworkStateListener p0, android.content.Context p1)
    {
        p0.updateStatus(p1);
        return;
    }

    private void registerInner(android.content.Context p3)
    {
        android.net.ConnectivityManager v0 = this.getConnectivityManager(p3);
        if (v0 != null) {
            this.mNetworkCallback = new com.yunke.enterprise.service.common.net.NetworkStateListener$2(this, p3);
            v0.registerNetworkCallback(new android.net.NetworkRequest$Builder().addCapability(12).build(), this.mNetworkCallback);
            return;
        } else {
            return;
        }
    }

    private com.yunke.enterprise.service.common.performance.DeviceStatus resolveStatus(android.content.Context p3)
    {
        com.yunke.enterprise.service.common.performance.DeviceStatus v3_1 = this.getConnectivityManager(p3);
        if (v3_1 != null) {
            com.yunke.enterprise.service.common.performance.DeviceStatus v3_10 = v3_1.getActiveNetworkInfo();
            if (v3_10 != null) {
                if (v3_10.isConnected()) {
                    if (v3_10.getType() != 1) {
                        if (v3_10.getType() != 0) {
                            return com.yunke.enterprise.service.common.performance.DeviceStatus.NETWORK_OTHER;
                        } else {
                            return com.yunke.enterprise.service.common.performance.DeviceStatus.NETWORK_MOBILE;
                        }
                    } else {
                        return com.yunke.enterprise.service.common.performance.DeviceStatus.NETWORK_WIFI;
                    }
                } else {
                }
            }
            return com.yunke.enterprise.service.common.performance.DeviceStatus.NETWORK_NONE;
        } else {
            return com.yunke.enterprise.service.common.performance.DeviceStatus.NETWORK_NONE;
        }
    }

    private void unregisterInner(android.content.Context p2)
    {
        if (this.mNetworkCallback != null) {
            int v2_1 = this.getConnectivityManager(p2);
            if (v2_1 != 0) {
                try {
                    v2_1.unregisterNetworkCallback(this.mNetworkCallback);
                } catch (Throwable) {
                }
                this.mNetworkCallback = 0;
                return;
            }
        }
        return;
    }

    private void updateStatus(android.content.Context p3)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.removeCallbacks(this.mDelayedCheck);
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(this.mDelayedCheck, 1000);
        return;
    }

    public com.yunke.enterprise.service.common.performance.DeviceStatus getStatus()
    {
        if (this.sNetworkStatus == null) {
            this.sNetworkStatus = this.resolveStatus(this.mContext);
        }
        return this.sNetworkStatus;
    }

    public void onStatusChanged(com.yunke.enterprise.service.common.performance.DeviceStatus p3)
    {
        String v0_1 = new StringBuilder("onStatusChanged: ");
        v0_1.append(p3);
        com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor:NetworkStateListener", v0_1.toString());
        return;
    }

    public void register(android.content.Context p2)
    {
        this.register(p2, 1);
        return;
    }

    public void register(android.content.Context p2, boolean p3)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.net.NetworkStateListener$1(this, p2, p3));
        return;
    }

    public void unregister(android.content.Context p2)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.net.NetworkStateListener$3(this, p2));
        return;
    }
}
