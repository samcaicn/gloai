package com.yunke.home.model.response;
public final class LiveScriptGoods$Creator implements android.os.Parcelable$Creator {

    public LiveScriptGoods$Creator()
    {
        return;
    }

    public final com.yunke.home.model.response.LiveScriptGoods createFromParcel(android.os.Parcel p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "parcel");
        return new com.yunke.home.model.response.LiveScriptGoods(p17.readLong(), p17.readString(), p17.readInt(), p17.readInt(), p17.createStringArrayList(), p17.createStringArrayList(), p17.readString(), p17.readString(), p17.readString(), p17.readString(), p17.readString(), p17.readString(), p17.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.response.LiveScriptGoods[] newArray(int p1)
    {
        this = new com.yunke.home.model.response.LiveScriptGoods[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
