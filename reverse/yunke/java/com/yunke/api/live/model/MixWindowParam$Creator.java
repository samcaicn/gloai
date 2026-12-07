package com.yunke.api.live.model;
public final class MixWindowParam$Creator implements android.os.Parcelable$Creator {

    public MixWindowParam$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.MixWindowParam createFromParcel(android.os.Parcel p10)
    {
        int v9_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "parcel");
        float v1 = p10.readFloat();
        float v2 = p10.readFloat();
        float v3 = p10.readFloat();
        float v4 = p10.readFloat();
        float v5 = p10.readFloat();
        com.yunke.api.live.model.GreenMattingType v6 = com.yunke.api.live.model.GreenMattingType.valueOf(p10.readString());
        int v7 = 0;
        int v8 = 1;
        if (p10.readInt() == 0) {
            v9_3 = 0;
        } else {
            v9_3 = 0;
            v7 = 1;
        }
        if (p10.readInt() == 0) {
            v8 = v9_3;
        }
        return new com.yunke.api.live.model.MixWindowParam(v1, v2, v3, v4, v5, v6, v7, v8);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.MixWindowParam[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.MixWindowParam[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
