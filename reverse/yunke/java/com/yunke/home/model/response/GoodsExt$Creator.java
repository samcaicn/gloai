package com.yunke.home.model.response;
public final class GoodsExt$Creator implements android.os.Parcelable$Creator {

    public GoodsExt$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.GoodsExt createFromParcel(android.os.Parcel p14)
    {
        int v13_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "parcel");
        String v1 = p14.readString();
        String v2 = p14.readString();
        String v3 = p14.readString();
        String v4 = p14.readString();
        String v5 = p14.readString();
        String v6 = p14.readString();
        int v7 = p14.readInt();
        if (p14.readInt() == 0) {
            v13_2 = 0;
        } else {
            v13_2 = 1;
        }
        return new com.yunke.home.model.response.GoodsExt(v1, v2, v3, v4, v5, v6, v7, v13_2, p14.readString(), p14.readString(), p14.readString(), p14.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.GoodsExt[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.GoodsExt[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
