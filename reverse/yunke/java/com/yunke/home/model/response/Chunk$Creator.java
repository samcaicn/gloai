package com.yunke.home.model.response;
public final class Chunk$Creator implements android.os.Parcelable$Creator {

    public Chunk$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.Chunk createFromParcel(android.os.Parcel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parcel");
        com.yunke.home.model.response.Chunk v1_1 = new com.yunke.home.model.response.Chunk;
        v1_1(p2.readString(), p2.readString());
        return v1_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.Chunk[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.Chunk[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
