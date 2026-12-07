package com.yunke.lib_common.livedata;
public final class StickyObserver implements androidx.lifecycle.Observer {
    private int lastVersion;
    private final androidx.lifecycle.Observer observer;
    private final boolean sticky;
    private final com.yunke.lib_common.livedata.KLiveData$StickyLiveData stickyLiveData;

    public StickyObserver(com.yunke.lib_common.livedata.KLiveData$StickyLiveData p1, boolean p2, androidx.lifecycle.Observer p3)
    {
        p1.getClass();
        p3.getClass();
        this.stickyLiveData = p1;
        this.sticky = p2;
        this.observer = p3;
        this.lastVersion = p1.getMVersion();
        return;
    }

    public void onChanged(Object p4)
    {
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v2 = this.stickyLiveData;
        if (this.lastVersion < this.stickyLiveData.getMVersion()) {
            this.lastVersion = v2.getMVersion();
            this.observer.onChanged(p4);
            return;
        } else {
            Object v4_1 = v2.getMStickyData();
            if ((v4_1 != null) && (this.sticky)) {
                this.observer.onChanged(v4_1);
            }
            return;
        }
    }
}
