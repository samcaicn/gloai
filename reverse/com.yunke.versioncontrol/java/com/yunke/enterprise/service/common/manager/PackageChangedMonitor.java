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
        String v0_6 = this.sInstalled;
        if ((v0_6 != null) && (v3_2 == v0_6.booleanValue())) {
            return;
        } else {
            this.sInstalled = Boolean.valueOf(v3_2);
            String v0_2 = this.sPackageChangedCallback;
            if (v0_2 != null) {
                v0_2.onPackageInstallStateChanged(v3_2);
            }
            String v0_4 = new StringBuilder("updateState: ");
            v0_4.append(v3_2);
            v0_4.append(" packageName: ");
            v0_4.append(this.sPackageName);
            com.elvishew.xlog.XLog$Log.d("PackageChangedMonitor", v0_4.toString());
            return;
        }
    }

    public void onReceive(android.content.Context p3, com.yunke.enterprise.service.common.constant.ReceiverConst$Type p4, String p5, android.content.Intent p6)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            String v0_4 = new StringBuilder("onReceive: ");
            v0_4.append(p5);
            com.elvishew.xlog.XLog$Log.d("PackageChangedMonitor", v0_4.toString());
            p5.getClass();
            String v0_0 = -1;
            switch (p5.hashCode()) {
                case 525384130:
                    if (p5.equals("android.intent.action.PACKAGE_REMOVED")) {
                        v0_0 = 0;
                    } else {
                    }
                    break;
                case 823795052:
                    if (p5.equals("android.intent.action.USER_PRESENT")) {
                        v0_0 = 1;
                    } else {
                    }
                    break;
                case 1544582882:
                    if (p5.equals("android.intent.action.PACKAGE_ADDED")) {
                        v0_0 = 2;
                    } else {
                    }
                    break;
                default:
            }
            switch (v0_0) {
                case 0:
                    String v5_5;
                    String v5_4 = p6.getData();
                    if (v5_4 != null) {
                        v5_5 = v5_4.getSchemeSpecificPart();
                    } else {
                        v5_5 = "";
                    }
                    boolean v4_3 = p6.getBooleanExtra("android.intent.extra.REPLACING", 0);
                    this.updateState(p3);
                    if ((v4_3) && (android.text.TextUtils.equals(v5_5, this.sPackageName))) {
                        com.yunke.enterprise.service.common.manager.PackageChangedMonitor$PackageChangedCallback v3_4 = this.sPackageChangedCallback;
                        if (v3_4 != null) {
                            v3_4.onPackageReplaced();
                        }
                    }
                    break;
                case 1:
                    com.yunke.enterprise.service.common.manager.PackageChangedMonitor$PackageChangedCallback v3_1 = this.sPackageChangedCallback;
                    if (v3_1 != null) {
                        v3_1.onUserPresent(this.sInstalled.booleanValue());
                        return;
                    }
                case 2:
                    this.updateState(p3);
                    return;
                default:
            }
        }
        return;
    }

    public void setPackageChangedCallback(com.yunke.enterprise.service.common.manager.PackageChangedMonitor$PackageChangedCallback p1)
    {
        this.sPackageChangedCallback = p1;
        return;
    }

    public void start(android.content.Context p3, String p4)
    {
        if ((!android.text.TextUtils.isEmpty(p4)) && (!this.sRegister.get())) {
            this.sRegister.set(1);
            this.sPackageName = p4;
            this.updateState(p3);
            com.yunke.enterprise.service.common.manager.ReceiverManager.get().register(com.yunke.enterprise.service.common.AppEnv.getContext(), com.yunke.enterprise.service.common.constant.ReceiverConst$Type.PackageChange, this);
            com.yunke.enterprise.service.common.manager.ReceiverManager.get().register(com.yunke.enterprise.service.common.AppEnv.getContext(), com.yunke.enterprise.service.common.constant.ReceiverConst$Type.UserPresent, this);
            String v3_4 = new StringBuilder("is reg, packageName: ");
            v3_4.append(p4);
            com.yunke.enterprise.service.common.YLog.i("PackageChangedMonitor", v3_4.toString());
        }
        return;
    }

    public void stop()
    {
        if (this.sRegister.get()) {
            this.sPackageChangedCallback = 0;
            com.yunke.enterprise.service.common.manager.ReceiverManager.get().unregister(this);
            this.sRegister.set(0);
            String v0_2 = new StringBuilder("is stop, packageName: ");
            v0_2.append(this.sPackageName);
            com.yunke.enterprise.service.common.YLog.i("PackageChangedMonitor", v0_2.toString());
        }
        return;
    }
}
