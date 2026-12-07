package com.yunke.home.model.response;
public final class PasterMaterial$Creator implements android.os.Parcelable$Creator {

    public PasterMaterial$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.PasterMaterial createFromParcel(android.os.Parcel p13)
    {
        Integer v12_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "parcel");
        String v1 = p13.readString();
        String v2 = p13.readString();
        String v3 = p13.readString();
        Integer v4_0 = 0;
        if (p13.readInt() != 0) {
            v12_3 = Integer.valueOf(p13.readInt());
        } else {
            v12_3 = 0;
        }
        Integer v5_2;
        if (p13.readInt() != 0) {
            v5_2 = Integer.valueOf(p13.readInt());
        } else {
            v5_2 = 0;
        }
        Integer v8_2;
        String v6 = p13.readString();
        String v7 = p13.readString();
        if (p13.readInt() != 0) {
            v8_2 = Integer.valueOf(p13.readInt());
        } else {
            v8_2 = 0;
        }
        Integer v9_2;
        if (p13.readInt() != 0) {
            v9_2 = Integer.valueOf(p13.readInt());
        } else {
            v9_2 = 0;
        }
        if (p13.readInt() != 0) {
            v4_0 = Integer.valueOf(p13.readInt());
        }
        return new com.yunke.home.model.response.PasterMaterial(v1, v2, v3, v12_3, v5_2, v6, v7, v8_2, v9_2, v4_0, p13.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.PasterMaterial[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.PasterMaterial[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
