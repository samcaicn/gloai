package com.yunke.guitask.service;
public final class TaskStatus$a implements android.os.Parcelable$Creator {

    private TaskStatus$a()
    {
        return;
    }

    public synthetic TaskStatus$a(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public com.yunke.guitask.service.TaskStatus a(android.os.Parcel p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parcel");
        com.yunke.guitask.service.TaskStatus v0_1 = new com.yunke.guitask.service.TaskStatus;
        v0_1(p1);
        return v0_1;
    }

    public com.yunke.guitask.service.TaskStatus[] b(int p1)
    {
        this = new com.yunke.guitask.service.TaskStatus[p1];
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
