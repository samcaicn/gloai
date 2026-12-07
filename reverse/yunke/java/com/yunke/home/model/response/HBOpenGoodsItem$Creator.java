package com.yunke.home.model.response;
public final class HBOpenGoodsItem$Creator implements android.os.Parcelable$Creator {

    public HBOpenGoodsItem$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.HBOpenGoodsItem createFromParcel(android.os.Parcel p9)
    {
        Long v8_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "parcel");
        Long v1_0 = 0;
        if (p9.readInt() != 0) {
            v8_1 = Long.valueOf(p9.readLong());
        } else {
            v8_1 = 0;
        }
        Long v5_2;
        String v2_0 = p9.readString();
        String v3 = p9.readString();
        String v4 = p9.readString();
        if (p9.readInt() != 0) {
            v5_2 = Long.valueOf(p9.readLong());
        } else {
            v5_2 = 0;
        }
        if (p9.readInt() != 0) {
            v1_0 = Long.valueOf(p9.readLong());
        }
        return new com.yunke.home.model.response.HBOpenGoodsItem(v8_1, v2_0, v3, v4, v5_2, v1_0);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.HBOpenGoodsItem[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.HBOpenGoodsItem[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
