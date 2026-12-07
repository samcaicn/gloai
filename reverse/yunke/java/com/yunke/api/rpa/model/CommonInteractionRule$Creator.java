package com.yunke.api.rpa.model;
public final class CommonInteractionRule$Creator implements android.os.Parcelable$Creator {

    public CommonInteractionRule$Creator()
    {
        return;
    }

    public final com.yunke.api.rpa.model.CommonInteractionRule createFromParcel(android.os.Parcel p7)
    {
        Object v6_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "parcel");
        int v1 = p7.readInt();
        int v2 = p7.readInt();
        int v3 = p7.readInt();
        String v4 = p7.readString();
        if (p7.readInt() != 0) {
            v6_3 = com.yunke.api.rpa.model.ReplyDetail.CREATOR.createFromParcel(p7);
        } else {
            v6_3 = 0;
        }
        return new com.yunke.api.rpa.model.CommonInteractionRule(v1, v2, v3, v4, ((com.yunke.api.rpa.model.ReplyDetail) v6_3));
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.rpa.model.CommonInteractionRule[] newArray(int p1)
    {
        this = new com.yunke.api.rpa.model.CommonInteractionRule[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
