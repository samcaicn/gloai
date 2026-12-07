package com.yunke.enterprise.service.common.packagechange;
public class PackageStateListener implements com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener {
    private static final String TAG = "DeviceStatusMonitor:PackageStateListener";
    private com.yunke.enterprise.service.common.performance.DeviceStatus sPackageStatus;
    private final java.util.concurrent.atomic.AtomicBoolean sRegister;

    static bridge synthetic java.util.concurrent.atomic.AtomicBoolean -$$Nest$fgetsRegister(com.yunke.enterprise.service.common.packagechange.PackageStateListener p0)
    {
        return p0.sRegister;
    }

    public PackageStateListener()
    {
        this.sRegister = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    private String getPackageName(android.content.Intent p1)
    {
        String v1_2;
        String v1_1 = p1.getData();
        if (v1_1 != null) {
            v1_2 = v1_1.getSchemeSpecificPart();
        } else {
            v1_2 = 0;
        }
        return v1_2;
    }

    public com.yunke.enterprise.service.common.performance.DeviceStatus getStatus()
    {
        if (this.sPackageStatus == null) {
            this.sPackageStatus = com.yunke.enterprise.service.common.performance.DeviceStatus.DEFAULT;
        }
        return this.sPackageStatus;
    }

    public void onReceive(android.content.Context p5, com.yunke.enterprise.service.common.constant.ReceiverConst$Type p6, String p7, android.content.Intent p8)
    {
        if ((!android.text.TextUtils.isEmpty(p7)) && (p8 != null)) {
            com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor:PackageStateListener", new StringBuilder("onReceive: ").append(p7).toString());
            try {
                int v7_2;
                Throwable v5_2 = this.getPackageName(p8);
                String v0_0 = p7.hashCode();
            } catch (Throwable v5_4) {
                com.elvishew.xlog.XLog$Log.e("DeviceStatusMonitor:PackageStateListener", "onReceive cause error ", v5_4);
            }
            if (v0_0 == 525384130) {
                if (!p7.equals("android.intent.action.PACKAGE_REMOVED")) {
                    v7_2 = -1;
                } else {
                    v7_2 = 1;
                }
            } else {
                if (v0_0 == 1544582882) {
                    if (!p7.equals("android.intent.action.PACKAGE_ADDED")) {
                    } else {
                        v7_2 = 0;
                    }
                } else {
                }
            }
            int v7_5;
            if (v7_2 == 0) {
                if (!p8.getBooleanExtra("android.intent.extra.REPLACING", 0)) {
                    v7_5 = com.yunke.enterprise.service.common.performance.DeviceStatus.PACKAGE_INSTALLED;
                } else {
                    v7_5 = com.yunke.enterprise.service.common.performance.DeviceStatus.PACKAGE_REPLACED;
                }
            } else {
                if (v7_2 == 1) {
                    if (p8.getBooleanExtra("android.intent.extra.REPLACING", 0)) {
                        v7_5 = 0;
                    } else {
                        v7_5 = com.yunke.enterprise.service.common.performance.DeviceStatus.PACKAGE_REMOVED;
                    }
                } else {
                    return;
                }
            }
            if (v7_5 != 0) {
                v7_5.packageName = v5_2;
                this.sPackageStatus = v7_5;
                this.onStatusChanged(v7_5);
            }
        }
        return;
    }

    public void onStatusChanged(com.yunke.enterprise.service.common.performance.DeviceStatus p3)
    {
        com.elvishew.xlog.XLog$Log.i("DeviceStatusMonitor:PackageStateListener", new StringBuilder("onStatusChanged: ").append(p3).toString());
        return;
    }

    public void register(android.content.Context p2)
    {
        this.register(p2, 1);
        return;
    }

    public void register(android.content.Context p1, boolean p2)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.packagechange.PackageStateListener$1(this, p1));
        return;
    }

    public void unregister(android.content.Context p1)
    {
        com.yunke.enterprise.service.common.scheduler.Scheduler.runOnUI(new com.yunke.enterprise.service.common.packagechange.PackageStateListener$2(this));
        return;
    }
}
