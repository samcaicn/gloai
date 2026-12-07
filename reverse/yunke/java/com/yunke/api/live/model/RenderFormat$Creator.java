package com.yunke.api.live.model;
public final class RenderFormat$Creator implements android.os.Parcelable$Creator {

    public RenderFormat$Creator()
    {
        return;
    }

    public final com.yunke.api.live.model.RenderFormat createFromParcel(android.os.Parcel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parcel");
        com.yunke.api.live.model.RenderFormat v3_1 = new com.yunke.api.live.model.RenderFormat;
        v3_1(com.yunke.api.live.model.FrameDataFormatType.valueOf(p4.readString()), com.yunke.api.live.model.DataSizeType.valueOf(p4.readString()), p4.readInt(), p4.readInt());
        return v3_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.live.model.RenderFormat[] newArray(int p1)
    {
        this = new com.yunke.api.live.model.RenderFormat[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
