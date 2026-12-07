package com.yunke.material;
public final class MaterialMutableLiveDataStatus extends androidx.lifecycle.MutableLiveData {
    private final androidx.lifecycle.MutableLiveData a;

    public MaterialMutableLiveDataStatus()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.setReset();
        return;
    }

    private final void a(com.yunke.material.MaterialLiveDataStatus p2)
    {
        this.a.setValue(p2);
        return;
    }

    private final void b(com.yunke.material.MaterialLiveDataStatus p2)
    {
        this.a.postValue(p2);
        return;
    }

    private final void postValueState(Object p1)
    {
        super.postValue(p1);
        this.b(com.yunke.material.MaterialLiveDataStatus.c);
        this.b(com.yunke.material.MaterialLiveDataStatus.e);
        return;
    }

    private final void setReset()
    {
        this.a(com.yunke.material.MaterialLiveDataStatus.f);
        return;
    }

    public final void observeStatus(androidx.lifecycle.LifecycleOwner p2, androidx.lifecycle.Observer p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "observer");
        this.a.observe(p2, p3);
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
        this.a(com.yunke.material.MaterialLiveDataStatus.d.c(p2));
        return;
    }

    public final void setStart()
    {
        this.a(com.yunke.material.MaterialLiveDataStatus.b);
        return;
    }

    public final void setValueState(Object p1)
    {
        super.setValue(p1);
        this.a(com.yunke.material.MaterialLiveDataStatus.c);
        this.a(com.yunke.material.MaterialLiveDataStatus.e);
        return;
    }
}
