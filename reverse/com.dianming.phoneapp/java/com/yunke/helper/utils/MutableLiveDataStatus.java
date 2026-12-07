package com.yunke.helper.utils;
public final class MutableLiveDataStatus extends androidx.lifecycle.MutableLiveData {
    public static final int $stable = 8;
    private final androidx.lifecycle.MutableLiveData mLiveDataStatus;

    static MutableLiveDataStatus()
    {
        return;
    }

    public MutableLiveDataStatus()
    {
        this.mLiveDataStatus = new androidx.lifecycle.MutableLiveData();
        this.setReset();
        return;
    }

    private final void changeStatus(com.yunke.helper.utils.LiveDataStatus p2)
    {
        this.mLiveDataStatus.setValue(p2);
        return;
    }

    private final void postChangeStatus(com.yunke.helper.utils.LiveDataStatus p2)
    {
        this.mLiveDataStatus.postValue(p2);
        return;
    }

    private final void postValueState(Object p1)
    {
        super.postValue(p1);
        this.postChangeStatus(com.yunke.helper.utils.LiveDataStatus.c);
        this.postChangeStatus(com.yunke.helper.utils.LiveDataStatus.e);
        return;
    }

    private final void setReset()
    {
        this.changeStatus(com.yunke.helper.utils.LiveDataStatus.f);
        return;
    }

    public final void observeStatus(androidx.lifecycle.LifecycleOwner p2, androidx.lifecycle.Observer p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "observer");
        this.mLiveDataStatus.observe(p2, p3);
        return;
    }

    public void postValue(Object p1)
    {
        this.postValue(p1);
        return;
    }

    public final void setError(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "msg");
        this.changeStatus(com.yunke.helper.utils.LiveDataStatus.d.c(p2));
        return;
    }

    public final void setStart()
    {
        this.changeStatus(com.yunke.helper.utils.LiveDataStatus.b);
        return;
    }

    public final void setValueState(Object p1)
    {
        super.setValue(p1);
        this.changeStatus(com.yunke.helper.utils.LiveDataStatus.c);
        this.changeStatus(com.yunke.helper.utils.LiveDataStatus.e);
        return;
    }
}
