package com.yunke.auxiliary.livedata;
public final class KLiveData$StickyLiveData extends androidx.lifecycle.LiveData {
    private final String eventName;
    private Object mStickyData;
    private int mVersion;

    public static synthetic void $r8$lambda$UJvTNo5045uCKTFj9DIa5ZnYXp4(androidx.lifecycle.LifecycleOwner p0, androidx.lifecycle.Lifecycle$Event p1)
    {
        com.yunke.auxiliary.livedata.KLiveData$StickyLiveData.observerSticky$lambda$0(p0, p1);
        return;
    }

    public KLiveData$StickyLiveData(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "eventName");
        this.eventName = p2;
        return;
    }

    private static final void observerSticky$lambda$0(androidx.lifecycle.LifecycleOwner p1, androidx.lifecycle.Lifecycle$Event p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<unused var>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "event");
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
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "observer");
        super.observe(p3, ((androidx.lifecycle.Observer) new com.yunke.auxiliary.livedata.StickyObserver(this, 0, p4)));
        return;
    }

    public final void observerSticky(androidx.lifecycle.LifecycleOwner p3, androidx.lifecycle.Observer p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "observer");
        super.observe(p3, ((androidx.lifecycle.Observer) new com.yunke.auxiliary.livedata.StickyObserver(this, 1, p4)));
        return;
    }

    public final void observerSticky(androidx.lifecycle.LifecycleOwner p3, boolean p4, androidx.lifecycle.Observer p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "observer");
        p3.getLifecycle().addObserver(((androidx.lifecycle.LifecycleObserver) new com.yunke.auxiliary.livedata.KLiveData$StickyLiveData$$ExternalSyntheticLambda0()));
        super.observe(p3, ((androidx.lifecycle.Observer) new com.yunke.auxiliary.livedata.StickyObserver(this, p4, p5)));
        return;
    }

    public final void postLiveData(Object p1)
    {
        this.mStickyData = p1;
        this.postValue(p1);
        return;
    }

    protected void postValue(Object p2)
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

    protected void setValue(Object p2)
    {
        this.mVersion = (this.mVersion + 1);
        super.setValue(p2);
        return;
    }
}
