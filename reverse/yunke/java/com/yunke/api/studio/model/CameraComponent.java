package com.yunke.api.studio.model;
public final class CameraComponent extends com.yunke.api.studio.model.BaseComponent {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String _id;
    private String _name;
    private int cameraId;

    static CameraComponent()
    {
        com.yunke.api.studio.model.CameraComponent.CREATOR = new com.yunke.api.studio.model.CameraComponent$Creator();
        return;
    }

    public CameraComponent(String p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "_name");
        super(p2, p3, com.yunke.api.studio.model.ComponentType.CAMERA);
        super._id = p2;
        super._name = p3;
        super.cameraId = p4;
        return;
    }

    public synthetic CameraComponent(String p1, String p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public final int getCameraId()
    {
        return this.cameraId;
    }

    public final String get_id()
    {
        return this._id;
    }

    public final String get_name()
    {
        return this._name;
    }

    public final void setCameraId(int p1)
    {
        this.cameraId = p1;
        return;
    }

    public final void set_name(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this._name = p2;
        return;
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this._id);
        p1.writeString(this._name);
        p1.writeInt(this.cameraId);
        return;
    }
}
