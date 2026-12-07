package com.yunke.lib_common.livedata;
public final class KLiveData {
    public static final com.yunke.lib_common.livedata.KLiveData INSTANCE;
    private static final java.util.concurrent.ConcurrentHashMap eventMap;

    static KLiveData()
    {
        com.yunke.lib_common.livedata.KLiveData.INSTANCE = new com.yunke.lib_common.livedata.KLiveData();
        com.yunke.lib_common.livedata.KLiveData.eventMap = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    private KLiveData()
    {
        return;
    }

    public final void clearStickyData(String p1)
    {
        int v0_2;
        p1.getClass();
        int v0_1 = com.yunke.lib_common.livedata.KLiveData.eventMap.get(p1);
        if (!(v0_1 instanceof com.yunke.lib_common.livedata.KLiveData$StickyLiveData)) {
            v0_2 = 0;
        } else {
            v0_2 = ((com.yunke.lib_common.livedata.KLiveData$StickyLiveData) v0_1);
        }
        if (v0_2 != 0) {
            v0_2.clearSticky();
        }
        return;
    }

    public final void removeAllLiveData()
    {
        com.yunke.lib_common.livedata.KLiveData.eventMap.clear();
        return;
    }

    public final com.yunke.lib_common.livedata.KLiveData$StickyLiveData with(String p2)
    {
        p2.getClass();
        this = com.yunke.lib_common.livedata.KLiveData.eventMap;
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_1 = ((com.yunke.lib_common.livedata.KLiveData$StickyLiveData) this.get(p2));
        if (v0_1 == null) {
            v0_1 = new com.yunke.lib_common.livedata.KLiveData$StickyLiveData(p2);
            this.put(p2, v0_1);
        }
        return v0_1;
    }
}
