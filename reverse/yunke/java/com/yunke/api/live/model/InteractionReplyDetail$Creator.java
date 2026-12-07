package com.yunke.api.live.model;
public final class InteractionReplyDetail$Creator implements android.os.Parcelable$Creator {

    public InteractionReplyDetail$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.InteractionReplyDetail createFromParcel(android.os.Parcel p4)
    {
        Integer v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parcel");
        com.yunke.api.live.model.InteractionReplyDetail v3_1 = new com.yunke.api.live.model.InteractionReplyDetail;
        String v0 = p4.readString();
        String v1 = p4.readString();
        if (p4.readInt() != 0) {
            v2_1 = Integer.valueOf(p4.readInt());
        } else {
            v2_1 = 0;
        }
        v3_1(v0, v1, v2_1, p4.readString());
        return v3_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.InteractionReplyDetail[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.InteractionReplyDetail[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
