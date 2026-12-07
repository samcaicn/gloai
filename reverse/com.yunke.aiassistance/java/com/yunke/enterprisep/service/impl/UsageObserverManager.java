package com.yunke.enterprisep.service.impl;
public class UsageObserverManager {
    private static final String TAG = "ExportProvider:Usage";
    private static final java.util.HashMap sUsageMap;

    static UsageObserverManager()
    {
        com.yunke.enterprisep.service.impl.UsageObserverManager.sUsageMap = new java.util.HashMap();
        return;
    }

    public UsageObserverManager()
    {
        return;
    }

    public static com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager get(String p2)
    {
        java.util.HashMap v0 = com.yunke.enterprisep.service.impl.UsageObserverManager.sUsageMap;
        if (!v0.containsKey(p2)) {
            v0.put(p2, new com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager());
        }
        return ((com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager) v0.get(p2));
    }

    public static void registerComp(String p1, android.os.Messenger p2)
    {
        com.yunke.enterprisep.service.impl.UsageObserverManager.get(p1).registerComp(p2);
        com.elvishew.xlog.XLog$Log.e("ExportProvider:Usage", new StringBuilder("registerComp: ").append(p1).toString());
        return;
    }

    public static void registerPackage(String p1, android.os.Messenger p2)
    {
        com.yunke.enterprisep.service.impl.UsageObserverManager.get(p1).registerPackage(p2);
        com.elvishew.xlog.XLog$Log.e("ExportProvider:Usage", new StringBuilder("registerPackage: ").append(p1).toString());
        return;
    }

    public static void unregisterComp(String p2)
    {
        com.yunke.enterprisep.service.impl.UsageObserverManager.get(p2).unregisterComp();
        com.elvishew.xlog.XLog$Log.e("ExportProvider:Usage", new StringBuilder("unregisterComp: ").append(p2).toString());
        return;
    }

    public static void unregisterPackage(String p2)
    {
        com.yunke.enterprisep.service.impl.UsageObserverManager.get(p2).unregisterPackage();
        com.elvishew.xlog.XLog$Log.e("ExportProvider:Usage", new StringBuilder("unregisterPackage: ").append(p2).toString());
        return;
    }
}
