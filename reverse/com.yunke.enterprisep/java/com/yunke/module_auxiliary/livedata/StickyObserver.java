package com.yunke.module_auxiliary.livedata;
public final class StickyObserver implements androidx.lifecycle.Observer {
    private int lastVersion;
    private final androidx.lifecycle.Observer observer;
    private final boolean sticky;
    private final com.yunke.module_auxiliary.livedata.KLiveData$StickyLiveData stickyLiveData;

    public StickyObserver(com.yunke.module_auxiliary.livedata.KLiveData$StickyLiveData p2, boolean p3, androidx.lifecycle.Observer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "stickyLiveData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "observer");
        this.stickyLiveData = p2;
        this.sticky = p3;
        this.observer = p4;
        this.lastVersion = p2.getMVersion();
        return;
    }

    public void onChanged(Object p3)
    {
        if (this.lastVersion < this.stickyLiveData.getMVersion()) {
            this.lastVersion = this.stickyLiveData.getMVersion();
            this.observer.onChanged(p3);
            return;
        } else {
            Object v3_2 = this.stickyLiveData.getMStickyData();
            if ((v3_2 != null) && (this.sticky)) {
                this.observer.onChanged(v3_2);
            }
            return;
        }
    }
}
