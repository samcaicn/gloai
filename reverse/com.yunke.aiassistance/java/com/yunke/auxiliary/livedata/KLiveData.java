package com.yunke.auxiliary.livedata;
public final class KLiveData {
    public static final com.yunke.auxiliary.livedata.KLiveData INSTANCE;
    private static final java.util.concurrent.ConcurrentHashMap eventMap;

    static KLiveData()
    {
        com.yunke.auxiliary.livedata.KLiveData.INSTANCE = new com.yunke.auxiliary.livedata.KLiveData();
        com.yunke.auxiliary.livedata.KLiveData.eventMap = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    private KLiveData()
    {
        return;
    }

    public final void removeAllLiveData()
    {
        com.yunke.auxiliary.livedata.KLiveData.eventMap.clear();
        return;
    }

    public final com.yunke.auxiliary.livedata.KLiveData$StickyLiveData with(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "eventName");
        java.util.Map v0_1 = com.yunke.auxiliary.livedata.KLiveData.eventMap;
        com.yunke.auxiliary.livedata.KLiveData$StickyLiveData v1_1 = ((com.yunke.auxiliary.livedata.KLiveData$StickyLiveData) v0_1.get(p3));
        if (v1_1 == null) {
            v1_1 = new com.yunke.auxiliary.livedata.KLiveData$StickyLiveData(p3);
            ((java.util.Map) v0_1).put(p3, v1_1);
        }
        return v1_1;
    }
}
