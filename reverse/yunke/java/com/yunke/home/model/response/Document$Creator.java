package com.yunke.home.model.response;
public final class Document$Creator implements android.os.Parcelable$Creator {

    public Document$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.Document createFromParcel(android.os.Parcel p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "parcel");
        return new com.yunke.home.model.response.Document(p11.readString(), p11.readString(), p11.readString(), p11.readString(), p11.readString(), p11.readString(), p11.readString(), p11.readString(), p11.createStringArrayList());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.Document[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.Document[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
