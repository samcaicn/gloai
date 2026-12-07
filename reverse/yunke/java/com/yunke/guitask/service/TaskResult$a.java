package com.yunke.guitask.service;
public final class TaskResult$a implements android.os.Parcelable$Creator {

    private TaskResult$a()
    {
        return;
    }

    public synthetic TaskResult$a(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public com.yunke.guitask.service.TaskResult a(android.os.Parcel p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parcel");
        com.yunke.guitask.service.TaskResult v0_1 = new com.yunke.guitask.service.TaskResult;
        v0_1(p1);
        return v0_1;
    }

    public com.yunke.guitask.service.TaskResult[] b(int p1)
    {
        this = new com.yunke.guitask.service.TaskResult[p1];
        return this;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.a(p1);
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.b(p1);
    }
}
