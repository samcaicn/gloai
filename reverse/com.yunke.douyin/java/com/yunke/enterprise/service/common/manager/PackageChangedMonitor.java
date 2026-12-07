package com.yunke.enterprise.service.common.manager;
public class PackageChangedMonitor implements com.yunke.enterprise.service.common.manager.ReceiverManager$ReceiveListener {
    private static final String TAG = "PackageChangedMonitor";
    private Boolean sInstalled;
    private com.yunke.enterprise.service.common.manager.PackageChangedMonitor$PackageChangedCallback sPackageChangedCallback;
    private String sPackageName;
    private final java.util.concurrent.atomic.AtomicBoolean sRegister;

    public PackageChangedMonitor()
    {
        this.sRegister = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.sInstalled = 0;
        return;
    }

    private void updateState(android.content.Context p3)
    {
        String v3_2 = com.yunke.enterprise.service.common.AppUtils.isAppInstalled(p3, this.sPackageName);
        String v0_7 = this.sInstalled;
        if ((v0_7 == null) || (v3_2 != v0_7.booleanValue())) {
            this.sInstalled = Boolean.valueOf(v3_2);
            String v0_1 = this.sPackageChangedCallback;
            if (v0_1 != null) {
                v0_1.onPackageInstallStateChanged(v3_2);
            }
            com.elvishew.xlog.XLog$Log.d("PackageChangedMonitor", new StringBuilder("updateState: ").append(v3_2).append(" packageName: ").append(this.sPackageName).toString());
        }
        return;
    }

    public void onReceive(android.content.Context p3, com.yunke.enterprise.service.common.constant.ReceiverConst$Type p4, String p5, android.content.Intent p6)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            com.elvishew.xlog.XLog$Log.d("PackageChangedMonitor", new StringBuilder("onReceive: ").append(p5).toString());
            p5.hashCode();
            int v1 = -1;
            switch (p5.hashCode()) {
                case 525384130:
                    if (p5.equals("android.intent.action.PACKAGE_REMOVED")) {
                        v1 = 0;
                    } else {
                    }
                    break;
                case 823795052:
                    if (p5.equals("android.intent.action.USER_PRESENT")) {
                        v1 = 1;
                    } else {
                    }
                    break;
                case 1544582882:
                    if (p5.equals("android.intent.action.PACKAGE_ADDED")) {
                        v1 = 2;
                    } else {
                    }
                    break;
                default:
            }
            switch (v1) {
                case 0:
                    boolean v4_12;
                    boolean v4_11 = p6.getData();
                    if (v4_11) {
                        v4_12 = v4_11.getSchemeSpecificPart();
                    } else {
                        v4_12 = "";
                    }
                    boolean v5_2 = p6.getBooleanExtra("android.intent.extra.REPLACING", 0);
                    this.updateState(p3);
                    if ((!v5_2) || (!android.text.TextUtils.equals(v4_12, this.sPackageName))) {
                    } else {
                        com.yunke.enterprise.service.common.manager.PackageChangedMonitor$PackageChangedCallback v3_4 = this.sPackageChangedCallback;
                        if (v3_4 == null) {
                        } else {
                            v3_4.onPackageReplaced();
                        }
                    }
                    break;
                case 1:
                    com.yunke.enterprise.service.common.manager.PackageChangedMonitor$PackageChangedCallback v3_1 = this.sPackageChangedCallback;
                    if (v3_1 == null) {
                    } else {
                        v3_1.onUserPresent(this.sInstalled.booleanValue());
                    }
                    break;
                case 2:
                    this.updateState(p3);
                    break;
                default:
            }
            return;
        } else {
            return;
        }
    }

    public void setPackageChangedCallback(com.yunke.enterprise.service.common.manager.PackageChangedMonitor$PackageChangedCallback p1)
    {
        this.sPackageChangedCallback = p1;
        return;
    }

    public void start(android.content.Context p3, String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            if (!this.sRegister.get()) {
                this.sRegister.set(1);
                this.sPackageName = p4;
                this.updateState(p3);
                com.yunke.enterprise.service.common.manager.ReceiverManager.get().register(com.yunke.enterprise.service.common.AppEnv.getContext(), com.yunke.enterprise.service.common.constant.ReceiverConst$Type.PackageChange, this);
                com.yunke.enterprise.service.common.manager.ReceiverManager.get().register(com.yunke.enterprise.service.common.AppEnv.getContext(), com.yunke.enterprise.service.common.constant.ReceiverConst$Type.UserPresent, this);
                com.yunke.enterprise.service.common.YLog.i("PackageChangedMonitor", new StringBuilder("is reg, packageName: ").append(p4).toString());
            }
            return;
        } else {
            return;
        }
    }

    public void stop()
    {
        if (this.sRegister.get()) {
            this.sPackageChangedCallback = 0;
            com.yunke.enterprise.service.common.manager.ReceiverManager.get().unregister(this);
            this.sRegister.set(0);
            com.yunke.enterprise.service.common.YLog.i("PackageChangedMonitor", new StringBuilder("is stop, packageName: ").append(this.sPackageName).toString());
        }
        return;
    }
}
