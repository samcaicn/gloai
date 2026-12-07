package com.yunke.enterprisep.service.impl;
public class ExportProvider extends android.content.ContentProvider {
    public static final String TAG = "ExportProvider";
    private static final com.yunke.enterprise.service.common.Singleton sBinder;
    private static String sCallPackage;

    static ExportProvider()
    {
        com.yunke.enterprisep.service.impl.ExportProvider.sBinder = new com.yunke.enterprisep.service.impl.ExportProvider$1();
        return;
    }

    public ExportProvider()
    {
        return;
    }

    public android.os.Bundle call(String p9, String p10, android.os.Bundle p11)
    {
        if (this.isAllowAccess()) {
            android.os.Bundle v0_2 = new android.os.Bundle();
            String v1_0 = com.yunke.enterprisep.service.impl.PluginEnv.getGlobalBridgeCallback();
            com.yunke.enterprisep.service.CustomLog.e("ExportProvider", new StringBuilder("call method: ").append(p9).append(" package: ").append(com.yunke.enterprisep.service.impl.ExportProvider.sCallPackage).toString());
            p9.hashCode();
            int v4 = 0;
            int v5 = 1;
            int v6 = -1;
            switch (p9.hashCode()) {
                case -1446175096:
                    if (p9.equals("method_register_comp_observer")) {
                        v6 = 0;
                    } else {
                    }
                    break;
                case -1354501566:
                    if (p9.equals("method_alive_status")) {
                        v6 = 1;
                    } else {
                    }
                    break;
                case -245706433:
                    if (p9.equals("method_install_enabled")) {
                        v6 = 2;
                    } else {
                    }
                    break;
                case 1213099508:
                    if (p9.equals("method_unregister_package_observer")) {
                        v6 = 3;
                    } else {
                    }
                    break;
                case 1865420525:
                    if (p9.equals("method_register_package_observer")) {
                        v6 = 4;
                    } else {
                    }
                    break;
                case 1957655777:
                    if (p9.equals("method_unregister_comp_observer")) {
                        v6 = 5;
                    } else {
                    }
                    break;
                default:
            }
            switch (v6) {
                case 0:
                    com.yunke.enterprisep.service.impl.UsageObserverManager.registerComp(com.yunke.enterprisep.service.impl.ExportProvider.sCallPackage, ((android.os.Messenger) p11.getParcelable("extra_key_messenger")));
                    v0_2.putBinder("extra_parcelable_1", ((android.os.IBinder) com.yunke.enterprisep.service.impl.ExportProvider.sBinder.get()));
                    return v0_2;
                case 1:
                    break;
                case 2:
                    if (v1_0 == null) {
                        v4 = 1;
                        v5 = v4;
                    } else {
                        try {
                            String v9_16 = v1_0.isAppInstallEnabled();
                        } catch (Throwable v10_3) {
                            com.yunke.enterprisep.service.CustomLog.e("ExportProvider", new StringBuilder("call method ").append(v9_16).append(" cause error:").toString(), v10_3);
                        }
                        if (v9_16 == null) {
                        }
                    }
                    v0_2.putBoolean("extra_boolean", v5);
                    break;
                case 3:
                    com.yunke.enterprisep.service.impl.UsageObserverManager.unregisterPackage(com.yunke.enterprisep.service.impl.ExportProvider.sCallPackage);
                    return v0_2;
                case 4:
                    com.yunke.enterprisep.service.impl.UsageObserverManager.registerPackage(com.yunke.enterprisep.service.impl.ExportProvider.sCallPackage, ((android.os.Messenger) p11.getParcelable("extra_key_messenger")));
                    v0_2.putBinder("extra_parcelable_1", ((android.os.IBinder) com.yunke.enterprisep.service.impl.ExportProvider.sBinder.get()));
                    return v0_2;
                case 5:
                    com.yunke.enterprisep.service.impl.UsageObserverManager.unregisterComp(com.yunke.enterprisep.service.impl.ExportProvider.sCallPackage);
                    return v0_2;
                default:
                    return super.call(p9, p10, p11);
            }
            return v0_2;
        } else {
            return new android.os.Bundle();
        }
    }

    public int delete(android.net.Uri p1, String p2, String[] p3)
    {
        return 0;
    }

    public String getType(android.net.Uri p1)
    {
        return "";
    }

    public android.net.Uri insert(android.net.Uri p1, android.content.ContentValues p2)
    {
        return 0;
    }

    public boolean isAllowAccess()
    {
        try {
            String v3_1 = android.os.Binder.getCallingUid();
        } catch (String v3_0) {
            try {
                com.yunke.enterprisep.service.CustomLog.e("ExportProvider", " isAllowAccess ", v3_0);
            } catch (Throwable v0_1) {
                com.yunke.enterprisep.service.impl.ExportProvider.sCallPackage = 0;
                throw v0_1;
            }
            com.yunke.enterprisep.service.impl.ExportProvider.sCallPackage = 0;
            return 0;
        }
        if ((v3_1 <= null) || (v3_1 != android.os.Process.myUid())) {
            String[] v5_2 = this.getContext().getPackageManager().getPackagesForUid(v3_1);
            if (v5_2 != null) {
                int v6 = v5_2.length;
                int v7 = 0;
                while (v7 < v6) {
                    String v8 = v5_2[v7];
                    com.yunke.enterprisep.service.CustomLog.i("ExportProvider", new StringBuilder().append("pkg : ").append(v8).append(" , ").append(v3_1).toString());
                    if (!com.yunke.enterprisep.service.impl.CertManager.checkCert(v3_1, v8)) {
                        v7++;
                    } else {
                        com.yunke.enterprisep.service.impl.ExportProvider.sCallPackage = v8;
                        return 1;
                    }
                }
                com.yunke.enterprisep.service.impl.ExportProvider.sCallPackage = 0;
                return 0;
            } else {
                com.yunke.enterprisep.service.CustomLog.i("ExportProvider", " pkgArray is null");
                com.yunke.enterprisep.service.impl.ExportProvider.sCallPackage = 0;
                return 0;
            }
        } else {
            com.yunke.enterprisep.service.impl.ExportProvider.sCallPackage = com.yunke.enterprisep.service.impl.PluginEnv.getPackageName();
            return 1;
        }
    }

    public boolean onCreate()
    {
        com.yunke.enterprisep.service.impl.PluginEnv.setContext(this.getContext());
        return 0;
    }

    public android.database.Cursor query(android.net.Uri p1, String[] p2, String p3, String[] p4, String p5)
    {
        return 0;
    }

    public int update(android.net.Uri p1, android.content.ContentValues p2, String p3, String[] p4)
    {
        return 0;
    }
}
