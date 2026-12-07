package com.yunke.home.model.db.table;
public final class VoiceMaterialGroupEntity$Creator implements android.os.Parcelable$Creator {

    public VoiceMaterialGroupEntity$Creator()
    {
        return;
    }

    public final com.yunke.home.model.db.table.VoiceMaterialGroupEntity createFromParcel(android.os.Parcel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "parcel");
        return new com.yunke.home.model.db.table.VoiceMaterialGroupEntity(p10.readLong(), p10.readString(), ((java.util.Date) p10.readSerializable()), ((java.util.Date) p10.readSerializable()), p10.readInt(), p10.readLong());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.db.table.VoiceMaterialGroupEntity[] newArray(int p1)
    {
        this = new com.yunke.home.model.db.table.VoiceMaterialGroupEntity[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
