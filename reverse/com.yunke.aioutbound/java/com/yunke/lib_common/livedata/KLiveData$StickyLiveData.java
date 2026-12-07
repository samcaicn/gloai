package com.yunke.lib_common.livedata;
public final class KLiveData$StickyLiveData extends androidx.lifecycle.LiveData {
    private final String eventName;
    private Object mStickyData;
    private int mVersion;

    public KLiveData$StickyLiveData(String p1)
    {
        p1.getClass();
        this.eventName = p1;
        return;
    }

    public static synthetic void a(androidx.lifecycle.LifecycleOwner p0, androidx.lifecycle.Lifecycle$Event p1)
    {
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData.observerSticky$lambda$0(p0, p1);
        return;
    }

    private static final void observerSticky$lambda$0(androidx.lifecycle.LifecycleOwner p0, androidx.lifecycle.Lifecycle$Event p1)
    {
        p0.getClass();
        p1.getClass();
        return;
    }

    public final void clearSticky()
    {
        this.mStickyData = 0;
        this.mVersion = (this.mVersion + 1);
        return;
    }

    public final Object getMStickyData()
    {
        return this.mStickyData;
    }

    public final int getMVersion()
    {
        return this.mVersion;
    }

    public void observe(androidx.lifecycle.LifecycleOwner p3, androidx.lifecycle.Observer p4)
    {
        p3.getClass();
        p4.getClass();
        super.observe(p3, new com.yunke.lib_common.livedata.StickyObserver(this, 0, p4));
        return;
    }

    public final void observerSticky(androidx.lifecycle.LifecycleOwner p3, androidx.lifecycle.Observer p4)
    {
        p3.getClass();
        p4.getClass();
        super.observe(p3, new com.yunke.lib_common.livedata.StickyObserver(this, 1, p4));
        return;
    }

    public final void observerSticky(androidx.lifecycle.LifecycleOwner p3, boolean p4, androidx.lifecycle.Observer p5)
    {
        p3.getClass();
        p5.getClass();
        p3.getLifecycle().addObserver(new t12());
        super.observe(p3, new com.yunke.lib_common.livedata.StickyObserver(this, p4, p5));
        return;
    }

    public final void postLiveData(Object p1)
    {
        this.mStickyData = p1;
        this.postValue(p1);
        return;
    }

    public void postValue(Object p2)
    {
        this.mVersion = (this.mVersion + 1);
        super.postValue(p2);
        return;
    }

    public final void setLiveData(Object p1)
    {
        this.mStickyData = p1;
        this.setValue(p1);
        return;
    }

    public final void setMStickyData(Object p1)
    {
        this.mStickyData = p1;
        return;
    }

    public final void setMVersion(int p1)
    {
        this.mVersion = p1;
        return;
    }

    public void setValue(Object p2)
    {
        this.mVersion = (this.mVersion + 1);
        super.setValue(p2);
        return;
    }
}
