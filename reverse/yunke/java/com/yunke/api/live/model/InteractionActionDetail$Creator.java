package com.yunke.api.live.model;
public final class InteractionActionDetail$Creator implements android.os.Parcelable$Creator {

    public InteractionActionDetail$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.InteractionActionDetail createFromParcel(android.os.Parcel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "parcel");
        com.yunke.api.live.model.InteractionActionDetail v2_1 = new com.yunke.api.live.model.InteractionActionDetail;
        v2_1(p3.createStringArrayList(), ((com.yunke.api.rpa.model.ReplyDetail) com.yunke.api.rpa.model.ReplyDetail.CREATOR.createFromParcel(p3)));
        return v2_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.InteractionActionDetail[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.InteractionActionDetail[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
