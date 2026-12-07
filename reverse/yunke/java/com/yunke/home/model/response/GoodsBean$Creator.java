package com.yunke.home.model.response;
public final class GoodsBean$Creator implements android.os.Parcelable$Creator {

    public GoodsBean$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.GoodsBean createFromParcel(android.os.Parcel p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "parcel");
        return new com.yunke.home.model.response.GoodsBean(p18.readLong(), p18.readString(), p18.readString(), p18.readInt(), p18.readInt(), p18.createStringArrayList(), p18.createStringArrayList(), p18.readString(), p18.readString(), p18.readString(), p18.readString(), p18.readString(), p18.readString(), p18.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.GoodsBean[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.GoodsBean[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
