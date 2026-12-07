package com.yunke.home.model.db.table;
public final class VideoMaterialGroupEntity$Creator implements android.os.Parcelable$Creator {

    public VideoMaterialGroupEntity$Creator()
    {
        return;
    }

    public final com.yunke.home.model.db.table.VideoMaterialGroupEntity createFromParcel(android.os.Parcel p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "parcel");
        return new com.yunke.home.model.db.table.VideoMaterialGroupEntity(p9.readInt(), p9.readString(), ((java.util.Date) p9.readSerializable()), ((java.util.Date) p9.readSerializable()), p9.readLong(), p9.readInt());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.db.table.VideoMaterialGroupEntity[] newArray(int p1)
    {
        this = new com.yunke.home.model.db.table.VideoMaterialGroupEntity[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
