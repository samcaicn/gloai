package com.yunke.api.live.model;
public final class InteractionNewResponse$Creator implements android.os.Parcelable$Creator {

    public InteractionNewResponse$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.InteractionNewResponse createFromParcel(android.os.Parcel p10)
    {
        com.yunke.api.live.model.InteractionNewResponse v7_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "parcel");
        String v1 = p10.readString();
        String v2 = p10.readString();
        int v3 = p10.readInt();
        int v4 = p10.readInt();
        String v5 = p10.readString();
        int v6 = p10.readInt();
        if (p10.readInt() != 0) {
            int v9_2 = p10.readInt();
            com.yunke.api.live.model.InteractionNewResponse v0_1 = new java.util.ArrayList(v9_2);
            com.yunke.api.live.model.InteractionNewResponse v7_0 = 0;
            while (v7_0 != v9_2) {
                v0_1.add(com.yunke.api.live.model.InteractionAction.CREATOR.createFromParcel(p10));
                v7_0++;
            }
            v7_1 = v0_1;
        } else {
            v7_1 = 0;
        }
        return new com.yunke.api.live.model.InteractionNewResponse(v1, v2, v3, v4, v5, v6, v7_1);
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.InteractionNewResponse[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.InteractionNewResponse[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
