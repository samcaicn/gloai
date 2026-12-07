package com.yunke.enterprise.service.common.manager;
public class PackageChangedMonitor extends android.content.BroadcastReceiver {
    private static final String TAG = "PackageChangedMonitor";
    private Boolean sInstalled;
    private final com.yunke.enterprise.service.common.manager.PackageChangedMonitor$PackageChangedCallback sPackageChangedCallback;
    private String sPackageName;
    private final java.util.concurrent.atomic.AtomicBoolean sRegister;

    public PackageChangedMonitor(com.yunke.enterprise.service.common.manager.PackageChangedMonitor$PackageChangedCallback p3)
    {
        this.sRegister = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.sInstalled = 0;
        this.sPackageChangedCallback = p3;
        return;
    }

    private void start(android.content.Context p4, boolean p5, String p6)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            if (p5 != this.sRegister.get()) {
                this.sPackageName = p6;
                this.sRegister.set(p5);
                this.updateState(p4);
                if (p5 == null) {
                    p4.unregisterReceiver(this);
                } else {
                    String v0_2 = new android.content.IntentFilter();
                    v0_2.addAction("android.intent.action.PACKAGE_ADDED");
                    v0_2.addAction("android.intent.action.PACKAGE_REPLACED");
                    v0_2.addAction("android.intent.action.PACKAGE_REMOVED");
                    v0_2.addDataScheme("package");
                    android.content.IntentFilter v1_5 = new android.content.IntentFilter();
                    v1_5.addAction("android.intent.action.USER_PRESENT");
                    p4.registerReceiver(this, v0_2);
                    p4.registerReceiver(this, v1_5);
                }
                String v4_2 = new StringBuilder("reg: ");
                v4_2.append(p5);
                v4_2.append(" packageName: ");
                v4_2.append(p6);
                com.elvishew.xlog.XLog$Log.d("PackageChangedMonitor", v4_2.toString());
            }
            return;
        } else {
            return;
        }
    }

    private void updateState(android.content.Context p3)
    {
        String v3_2 = com.yunke.enterprise.service.common.AppUtils.isAppInstalled(p3, this.sPackageName);
        String v0_5 = this.sInstalled;
        if ((v0_5 == null) || (v3_2 != v0_5.booleanValue())) {
            this.sInstalled = Boolean.valueOf(v3_2);
            String v0_1 = this.sPackageChangedCallback;
            if (v0_1 != null) {
                v0_1.onPackageInstallStateChanged(v3_2);
            }
            String v0_3 = new StringBuilder("updateState: ");
            v0_3.append(v3_2);
            v0_3.append(" packageName: ");
            v0_3.append(this.sPackageName);
            com.elvishew.xlog.XLog$Log.d("PackageChangedMonitor", v0_3.toString());
        }
        return;
    }

    public void onReceive(android.content.Context p5, android.content.Intent p6)
    {
        String v0_0 = p6.getAction();
        if (!android.text.TextUtils.isEmpty(v0_0)) {
            String v1_8 = new StringBuilder("onReceive: ");
            v1_8.append(v0_0);
            com.elvishew.xlog.XLog$Log.d("PackageChangedMonitor", v1_8.toString());
            v0_0.getClass();
            int v3 = -1;
            switch (v0_0.hashCode()) {
                case 525384130:
                    if (v0_0.equals("android.intent.action.PACKAGE_REMOVED")) {
                        v3 = 0;
                    } else {
                    }
                    break;
                case 823795052:
                    if (v0_0.equals("android.intent.action.USER_PRESENT")) {
                        v3 = 1;
                    } else {
                    }
                    break;
                case 1544582882:
                    if (v0_0.equals("android.intent.action.PACKAGE_ADDED")) {
                        v3 = 2;
                    } else {
                    }
                    break;
                default:
            }
            switch (v3) {
                case 0:
                    String v0_5;
                    String v0_4 = p6.getData();
                    if (v0_4 != null) {
                        v0_5 = v0_4.getSchemeSpecificPart();
                    } else {
                        v0_5 = "";
                    }
                    boolean v6_3 = p6.getBooleanExtra("android.intent.extra.REPLACING", 0);
                    this.updateState(p5);
                    if ((!v6_3) || (!android.text.TextUtils.equals(v0_5, this.sPackageName))) {
                    } else {
                        com.yunke.enterprise.service.common.manager.PackageChangedMonitor$PackageChangedCallback v5_4 = this.sPackageChangedCallback;
                        if (v5_4 == null) {
                        } else {
                            v5_4.onPackageReplaced();
                        }
                    }
                    break;
                case 1:
                    com.yunke.enterprise.service.common.manager.PackageChangedMonitor$PackageChangedCallback v5_1 = this.sPackageChangedCallback;
                    if (v5_1 == null) {
                    } else {
                        v5_1.onUserPresent(this.sInstalled.booleanValue());
                    }
                    break;
                case 2:
                    this.updateState(p5);
                    break;
                default:
            }
            return;
        } else {
            return;
        }
    }

    public void start(android.content.Context p2, String p3)
    {
        this.start(p2, 1, p3);
        return;
    }
}
