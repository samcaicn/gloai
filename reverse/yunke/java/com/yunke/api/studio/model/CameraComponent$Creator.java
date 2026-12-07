package com.yunke.api.studio.model;
public final class CameraComponent$Creator implements android.os.Parcelable$Creator {

    public CameraComponent$Creator()
    {
        return;
    }

    public final com.yunke.api.studio.model.CameraComponent createFromParcel(android.os.Parcel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "parcel");
        com.yunke.api.studio.model.CameraComponent v2_1 = new com.yunke.api.studio.model.CameraComponent;
        v2_1(p3.readString(), p3.readString(), p3.readInt());
        return v2_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.api.studio.model.CameraComponent[] newArray(int p1)
    {
        this = new com.yunke.api.studio.model.CameraComponent[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
