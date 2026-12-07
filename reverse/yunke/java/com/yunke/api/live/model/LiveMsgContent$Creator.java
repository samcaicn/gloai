package com.yunke.api.live.model;
public final class LiveMsgContent$Creator implements android.os.Parcelable$Creator {

    public LiveMsgContent$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.LiveMsgContent createFromParcel(android.os.Parcel p3)
    {
        Integer v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "parcel");
        com.yunke.api.live.model.LiveMsgContent v2_1 = new com.yunke.api.live.model.LiveMsgContent;
        String v0 = p3.readString();
        if (p3.readInt() != 0) {
            v3_1 = Integer.valueOf(p3.readInt());
        } else {
            v3_1 = 0;
        }
        v2_1(v0, v3_1);
        return v2_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.LiveMsgContent[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.LiveMsgContent[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
