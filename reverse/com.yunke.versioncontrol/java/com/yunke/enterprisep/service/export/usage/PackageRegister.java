package com.yunke.enterprisep.service.export.usage;
public class PackageRegister {
    public static final String TAG = "YkExportApi:PackageRegister";
    private static final java.util.List mInnerPackageObserverList;
    private static String sCurrentPackageNameCache;
    private static String sLastPackageNameCache;
    private static android.os.IBinder sPackageBinder;
    private static android.os.IBinder$DeathRecipient sPackageDeathRecipient;

    static PackageRegister()
    {
        com.yunke.enterprisep.service.export.usage.PackageRegister.mInnerPackageObserverList = new java.util.ArrayList();
        return;
    }

    public PackageRegister()
    {
        return;
    }

    public static bridge synthetic java.util.List a()
    {
        return com.yunke.enterprisep.service.export.usage.PackageRegister.mInnerPackageObserverList;
    }

    public static bridge synthetic String b()
    {
        return com.yunke.enterprisep.service.export.usage.PackageRegister.sCurrentPackageNameCache;
    }

    public static bridge synthetic String c()
    {
        return com.yunke.enterprisep.service.export.usage.PackageRegister.sLastPackageNameCache;
    }

    private static boolean callRegisterPackageNameObserver(android.content.Context p4)
    {
        int v0_1 = new com.yunke.enterprisep.service.export.usage.PackageRegister$1();
        android.os.IBinder v1_3 = new android.os.Bundle();
        v1_3.putParcelable("extra_key_messenger", v0_1.getContentObserver());
        int v4_2 = p4.getContentResolver().call(com.yunke.enterprisep.service.export.YkExportApi.getEnterpriseUri(p4), "method_register_package_observer", 0, v1_3);
        if (v4_2 != 0) {
            int v4_3 = v4_2.getBinder("extra_parcelable_1");
            com.yunke.enterprisep.service.export.usage.PackageRegister.sPackageBinder = v4_3;
            if (v4_3 != 0) {
                int v4_5 = new com.yunke.enterprisep.service.export.usage.PackageRegister$2();
                com.yunke.enterprisep.service.export.usage.PackageRegister.sPackageDeathRecipient = v4_5;
                com.yunke.enterprisep.service.export.usage.PackageRegister.sPackageBinder.linkToDeath(v4_5, 0);
                return 1;
            }
        }
        return 0;
    }

    public static bridge synthetic android.os.IBinder d()
    {
        return com.yunke.enterprisep.service.export.usage.PackageRegister.sPackageBinder;
    }

    public static bridge synthetic void e(String p0)
    {
        com.yunke.enterprisep.service.export.usage.PackageRegister.sCurrentPackageNameCache = p0;
        return;
    }

    public static bridge synthetic void f(String p0)
    {
        com.yunke.enterprisep.service.export.usage.PackageRegister.sLastPackageNameCache = p0;
        return;
    }

    public static bridge synthetic boolean g(android.content.Context p0)
    {
        return com.yunke.enterprisep.service.export.usage.PackageRegister.callRegisterPackageNameObserver(p0);
    }

    public static boolean registerPackageNameObserver(android.content.Context p5, com.yunke.enterprisep.service.export.YkCompObserver$InnerPackageObserver p6)
    {
        StringBuilder v2_2 = com.yunke.enterprisep.service.export.usage.PackageRegister.mInnerPackageObserverList;
        if (!v2_2.contains(p6)) {
            v2_2.add(p6);
            if (v2_2.size() <= 1) {
                return com.yunke.enterprisep.service.export.usage.PackageRegister.callRegisterPackageNameObserver(p5);
            } else {
                int v5_6 = com.yunke.enterprisep.service.export.usage.PackageRegister.sCurrentPackageNameCache;
                if (v5_6 != 0) {
                    p6.onChange(com.yunke.enterprisep.service.export.usage.PackageRegister.sLastPackageNameCache, v5_6);
                }
                return 1;
            }
        } else {
            return 1;
        }
    }

    public static void unregisterPackageNameObserver(android.content.Context p4, com.yunke.enterprisep.service.export.YkCompObserver$InnerPackageObserver p5)
    {
        try {
            int v2_1 = com.yunke.enterprisep.service.export.usage.PackageRegister.mInnerPackageObserverList;
        } catch (String v4_6) {
            throw v4_6;
        }
        if (v2_1.contains(p5)) {
            v2_1.remove(p5);
            if (v2_1.isEmpty()) {
                com.yunke.enterprisep.service.export.usage.PackageRegister.sLastPackageNameCache = 0;
                com.yunke.enterprisep.service.export.usage.PackageRegister.sCurrentPackageNameCache = 0;
                try {
                    p4.getContentResolver().call(com.yunke.enterprisep.service.export.YkExportApi.getEnterpriseUri(p4), "method_unregister_package_observer", 0, 0);
                } catch (String v4_2) {
                    StringBuilder v3_2 = new StringBuilder("call cause exception: ");
                    v3_2.append(v4_2.getMessage());
                    com.elvishew.xlog.XLog$Log.e("YkExportApi:PackageRegister", v3_2.toString());
                }
                String v4_5 = com.yunke.enterprisep.service.export.usage.PackageRegister.sPackageBinder;
                if (v4_5 != null) {
                    v4_5.unlinkToDeath(com.yunke.enterprisep.service.export.usage.PackageRegister.sPackageDeathRecipient, 0);
                    com.yunke.enterprisep.service.export.usage.PackageRegister.sPackageBinder = 0;
                    com.yunke.enterprisep.service.export.usage.PackageRegister.sPackageDeathRecipient = 0;
                }
            }
        }
        return;
    }
}
