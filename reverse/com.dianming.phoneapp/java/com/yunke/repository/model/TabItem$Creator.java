package com.yunke.repository.model;
public final class TabItem$Creator implements android.os.Parcelable$Creator {

    public TabItem$Creator()
    {
        return;
    }

    public final com.yunke.repository.model.TabItem createFromParcel(android.os.Parcel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "parcel");
        return new com.yunke.repository.model.TabItem(p10.readInt(), p10.readString(), p10.readString(), p10.readString(), p10.readString(), p10.readInt(), p10.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.repository.model.TabItem[] newArray(int p1)
    {
        com.yunke.repository.model.TabItem[] v1_1 = new com.yunke.repository.model.TabItem[p1];
        return v1_1;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
