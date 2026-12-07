package com.yunke.rpa.windows;
public final class z0 implements android.os.Parcelable$Creator {

    public z0()
    {
        return;
    }

    public final Object createFromParcel(android.os.Parcel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "parcel");
        com.yunke.rpa.windows.TaskExecuteLogModel v2_1 = new com.yunke.rpa.windows.TaskExecuteLogModel;
        v2_1(p3.readInt(), p3.readString(), p3.readInt());
        return v2_1;
    }

    public final Object[] newArray(int p1)
    {
        this = new com.yunke.rpa.windows.TaskExecuteLogModel[p1];
        return this;
    }
}
