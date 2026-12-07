package com.yunke.rpa.model;
public final class KSWebSocketInfo$Creator implements android.os.Parcelable$Creator {

    public KSWebSocketInfo$Creator()
    {
        return;
    }

    public final com.yunke.rpa.model.KSWebSocketInfo createFromParcel(android.os.Parcel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parcel");
        com.yunke.rpa.model.KSWebSocketInfo v3_1 = new com.yunke.rpa.model.KSWebSocketInfo;
        v3_1(p4.readString(), p4.readInt(), p4.readString(), p4.createStringArrayList());
        return v3_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.rpa.model.KSWebSocketInfo[] newArray(int p1)
    {
        this = new com.yunke.rpa.model.KSWebSocketInfo[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
