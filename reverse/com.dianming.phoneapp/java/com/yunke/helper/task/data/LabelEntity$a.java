package com.yunke.helper.task.data;
 class LabelEntity$a implements android.os.Parcelable$Creator {

    LabelEntity$a()
    {
        return;
    }

    public com.yunke.helper.task.data.LabelEntity a(android.os.Parcel p2)
    {
        return new com.yunke.helper.task.data.LabelEntity(p2);
    }

    public com.yunke.helper.task.data.LabelEntity[] b(int p1)
    {
        com.yunke.helper.task.data.LabelEntity[] v1_1 = new com.yunke.helper.task.data.LabelEntity[p1];
        return v1_1;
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
