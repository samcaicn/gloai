package com.yunke.enterprisep.service.export.usage;
public class CompRegister {
    public static final String TAG = "YkExportApi:CompRegister";
    private static final java.util.List mInnerCompObserverList;
    private static android.os.IBinder sCompBinder;
    private static android.os.IBinder$DeathRecipient sCompDeathRecipient;
    private static android.content.ComponentName sCurrentCompCache;
    private static android.content.ComponentName sLastCompCache;

    static CompRegister()
    {
        com.yunke.enterprisep.service.export.usage.CompRegister.mInnerCompObserverList = new java.util.ArrayList();
        return;
    }

    public CompRegister()
    {
        return;
    }

    public static bridge synthetic java.util.List a()
    {
        return com.yunke.enterprisep.service.export.usage.CompRegister.mInnerCompObserverList;
    }

    public static bridge synthetic android.os.IBinder b()
    {
        return com.yunke.enterprisep.service.export.usage.CompRegister.sCompBinder;
    }

    public static bridge synthetic android.content.ComponentName c()
    {
        return com.yunke.enterprisep.service.export.usage.CompRegister.sCurrentCompCache;
    }

    private static boolean callRegisterCompObserver(android.content.Context p4)
    {
        int v0_1 = new com.yunke.enterprisep.service.export.usage.CompRegister$1();
        android.os.IBinder v1_3 = new android.os.Bundle();
        v1_3.putParcelable("extra_key_messenger", v0_1.getContentObserver());
        int v4_2 = p4.getContentResolver().call(com.yunke.enterprisep.service.export.YkExportApi.getEnterpriseUri(p4), "method_register_comp_observer", 0, v1_3);
        if (v4_2 != 0) {
            int v4_3 = v4_2.getBinder("extra_parcelable_1");
            com.yunke.enterprisep.service.export.usage.CompRegister.sCompBinder = v4_3;
            if (v4_3 != 0) {
                int v4_5 = new com.yunke.enterprisep.service.export.usage.CompRegister$2();
                com.yunke.enterprisep.service.export.usage.CompRegister.sCompDeathRecipient = v4_5;
                com.yunke.enterprisep.service.export.usage.CompRegister.sCompBinder.linkToDeath(v4_5, 0);
                return 1;
            }
        }
        return 0;
    }

    public static bridge synthetic android.content.ComponentName d()
    {
        return com.yunke.enterprisep.service.export.usage.CompRegister.sLastCompCache;
    }

    public static bridge synthetic void e(android.content.ComponentName p0)
    {
        com.yunke.enterprisep.service.export.usage.CompRegister.sCurrentCompCache = p0;
        return;
    }

    public static bridge synthetic void f(android.content.ComponentName p0)
    {
        com.yunke.enterprisep.service.export.usage.CompRegister.sLastCompCache = p0;
        return;
    }

    public static bridge synthetic boolean g(android.content.Context p0)
    {
        return com.yunke.enterprisep.service.export.usage.CompRegister.callRegisterCompObserver(p0);
    }

    public static boolean registerCompObserver(android.content.Context p5, com.yunke.enterprisep.service.export.YkCompObserver$InnerCompObserver p6)
    {
        StringBuilder v2_2 = com.yunke.enterprisep.service.export.usage.CompRegister.mInnerCompObserverList;
        if (!v2_2.contains(p6)) {
            v2_2.add(p6);
            if (v2_2.size() <= 1) {
                return com.yunke.enterprisep.service.export.usage.CompRegister.callRegisterCompObserver(p5);
            } else {
                int v5_6 = com.yunke.enterprisep.service.export.usage.CompRegister.sCurrentCompCache;
                if (v5_6 != 0) {
                    p6.onChange(com.yunke.enterprisep.service.export.usage.CompRegister.sLastCompCache, v5_6);
                }
                return 1;
            }
        } else {
            return 1;
        }
    }

    public static void unregisterCompObserver(android.content.Context p4, com.yunke.enterprisep.service.export.YkCompObserver$InnerCompObserver p5)
    {
        try {
            int v2_1 = com.yunke.enterprisep.service.export.usage.CompRegister.mInnerCompObserverList;
        } catch (String v4_6) {
            throw v4_6;
        }
        if (v2_1.contains(p5)) {
            v2_1.remove(p5);
            if (v2_1.isEmpty()) {
                com.yunke.enterprisep.service.export.usage.CompRegister.sLastCompCache = 0;
                com.yunke.enterprisep.service.export.usage.CompRegister.sCurrentCompCache = 0;
                try {
                    p4.getContentResolver().call(com.yunke.enterprisep.service.export.YkExportApi.getEnterpriseUri(p4), "method_unregister_comp_observer", 0, 0);
                } catch (String v4_2) {
                    StringBuilder v3_2 = new StringBuilder("call cause exception: ");
                    v3_2.append(v4_2.getMessage());
                    com.elvishew.xlog.XLog$Log.e("YkExportApi:CompRegister", v3_2.toString());
                }
                String v4_5 = com.yunke.enterprisep.service.export.usage.CompRegister.sCompBinder;
                if (v4_5 != null) {
                    v4_5.unlinkToDeath(com.yunke.enterprisep.service.export.usage.CompRegister.sCompDeathRecipient, 0);
                    com.yunke.enterprisep.service.export.usage.CompRegister.sCompBinder = 0;
                    com.yunke.enterprisep.service.export.usage.CompRegister.sCompDeathRecipient = 0;
                }
            }
        }
        return;
    }
}
