package com.yunke.home.model.response;
public final class PasterLibrary$Creator implements android.os.Parcelable$Creator {

    public PasterLibrary$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.PasterLibrary createFromParcel(android.os.Parcel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "parcel");
        com.yunke.home.model.response.PasterLibrary v3_1 = new com.yunke.home.model.response.PasterLibrary;
        v3_1(p4.readString(), p4.readString(), p4.readString(), p4.readString());
        return v3_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.PasterLibrary[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.PasterLibrary[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
