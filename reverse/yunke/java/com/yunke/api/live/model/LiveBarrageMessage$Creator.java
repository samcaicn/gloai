package com.yunke.api.live.model;
public final class LiveBarrageMessage$Creator implements android.os.Parcelable$Creator {

    public LiveBarrageMessage$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.LiveBarrageMessage createFromParcel(android.os.Parcel p9)
    {
        Integer v8_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "parcel");
        Integer v1_0 = 0;
        if (p9.readInt() != 0) {
            v8_1 = Integer.valueOf(p9.readInt());
        } else {
            v8_1 = 0;
        }
        String v2 = p9.readString();
        String v3 = p9.readString();
        String v4 = p9.readString();
        String v5 = p9.readString();
        String v6 = p9.readString();
        if (p9.readInt() != 0) {
            v1_0 = Integer.valueOf(p9.readInt());
        }
        return new com.yunke.api.live.model.LiveBarrageMessage(v8_1, v2, v3, v4, v5, v6, v1_0);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.LiveBarrageMessage[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.LiveBarrageMessage[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
