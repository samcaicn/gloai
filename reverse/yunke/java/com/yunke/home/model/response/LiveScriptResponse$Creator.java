package com.yunke.home.model.response;
public final class LiveScriptResponse$Creator implements android.os.Parcelable$Creator {

    public LiveScriptResponse$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.LiveScriptResponse createFromParcel(android.os.Parcel p10)
    {
        Long v9_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "parcel");
        int v1 = p10.readInt();
        String v2 = p10.readString();
        int v3 = p10.readInt();
        String v4 = p10.readString();
        String v5 = p10.readString();
        Long v6_0 = 0;
        if (p10.readInt() != 0) {
            v9_2 = Long.valueOf(p10.readLong());
        } else {
            v9_2 = 0;
        }
        if (p10.readInt() != 0) {
            v6_0 = com.yunke.home.model.response.LiveScriptGoods.CREATOR.createFromParcel(p10);
        }
        return new com.yunke.home.model.response.LiveScriptResponse(v1, v2, v3, v4, v5, v9_2, ((com.yunke.home.model.response.LiveScriptGoods) v6_0), p10.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.LiveScriptResponse[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.LiveScriptResponse[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
