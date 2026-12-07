package com.yunke.api.studio.model;
public final class ImageComponent$Creator implements android.os.Parcelable$Creator {

    public ImageComponent$Creator()
    {
        return;
    }

    public final com.yunke.api.studio.model.ImageComponent createFromParcel(android.os.Parcel p14)
    {
        int v13_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "parcel");
        String v1 = p14.readString();
        String v2 = p14.readString();
        int v3 = 0;
        int v4 = 1;
        if (p14.readInt() == 0) {
            v13_1 = 0;
        } else {
            v13_1 = 0;
            v3 = 1;
        }
        java.util.ArrayList v5_1;
        if (p14.readInt() == 0) {
            v5_1 = 1;
            v4 = v13_1;
        } else {
            v5_1 = 1;
        }
        int v8 = v5_1;
        java.util.ArrayList v5_2 = p14.createStringArrayList();
        long v6_1 = p14.readLong();
        if (p14.readInt() == 0) {
            v8 = v13_1;
        }
        return new com.yunke.api.studio.model.ImageComponent(v1, v2, v3, v4, v5_2, v6_1, v8, p14.readFloat(), p14.readFloat(), p14.readFloat(), p14.readFloat());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.studio.model.ImageComponent[] newArray(int p1)
    {
        this = new com.yunke.api.studio.model.ImageComponent[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
