package com.yunke.repository.model;
public final class TaskExecuteLogModel$Creator implements android.os.Parcelable$Creator {

    public TaskExecuteLogModel$Creator()
    {
        return;
    }

    public final com.yunke.repository.model.TaskExecuteLogModel createFromParcel(android.os.Parcel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parcel");
        return new com.yunke.repository.model.TaskExecuteLogModel(p4.readInt(), p4.readString(), p4.readInt());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.repository.model.TaskExecuteLogModel[] newArray(int p1)
    {
        com.yunke.repository.model.TaskExecuteLogModel[] v1_1 = new com.yunke.repository.model.TaskExecuteLogModel[p1];
        return v1_1;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
