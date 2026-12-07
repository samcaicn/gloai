package com.yunke.module_auxiliary.livedata;
public final class KLiveData {
    public static final com.yunke.module_auxiliary.livedata.KLiveData INSTANCE;
    private static final java.util.concurrent.ConcurrentHashMap eventMap;

    public static KLiveData()
    {
        com.yunke.module_auxiliary.livedata.KLiveData.INSTANCE = new com.yunke.module_auxiliary.livedata.KLiveData();
        com.yunke.module_auxiliary.livedata.KLiveData.eventMap = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    private KLiveData()
    {
        return;
    }

    public final void removeAllLiveData()
    {
        com.yunke.module_auxiliary.livedata.KLiveData.eventMap.clear();
        return;
    }

    public final com.yunke.module_auxiliary.livedata.KLiveData$StickyLiveData with(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "eventName");
        java.util.concurrent.ConcurrentHashMap v0_1 = com.yunke.module_auxiliary.livedata.KLiveData.eventMap;
        com.yunke.module_auxiliary.livedata.KLiveData$StickyLiveData v1_1 = ((com.yunke.module_auxiliary.livedata.KLiveData$StickyLiveData) v0_1.get(p3));
        if (v1_1 == null) {
            v1_1 = new com.yunke.module_auxiliary.livedata.KLiveData$StickyLiveData(p3);
            v0_1.put(p3, v1_1);
        }
        return v1_1;
    }
}
