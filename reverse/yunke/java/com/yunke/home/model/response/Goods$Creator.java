package com.yunke.home.model.response;
public final class Goods$Creator implements android.os.Parcelable$Creator {

    public Goods$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.Goods createFromParcel(android.os.Parcel p21)
    {
        Object v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "parcel");
        long v3 = p21.readLong();
        String v5 = p21.readString();
        int v6 = p21.readInt();
        int v7 = p21.readInt();
        String v8 = p21.readString();
        String v9 = p21.readString();
        String v10 = p21.readString();
        int v11 = p21.readInt();
        int v12 = p21.readInt();
        int v13 = p21.readInt();
        int v14 = p21.readInt();
        int v15 = p21.readInt();
        String v16 = p21.readString();
        String v17 = p21.readString();
        String v18 = p21.readString();
        if (p21.readInt() != 0) {
            v0_1 = com.yunke.home.model.response.GoodsExt.CREATOR.createFromParcel(p21);
        } else {
            v0_1 = 0;
        }
        return new com.yunke.home.model.response.Goods(v3, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, ((com.yunke.home.model.response.GoodsExt) v0_1));
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.Goods[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.Goods[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
