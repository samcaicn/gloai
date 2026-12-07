package com.yunke.home.model.db.table;
public final class InteractionMaterialOldEntity$Creator implements android.os.Parcelable$Creator {

    public InteractionMaterialOldEntity$Creator()
    {
        return;
    }

    public final com.yunke.home.model.db.table.InteractionMaterialOldEntity createFromParcel(android.os.Parcel p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "parcel");
        return new com.yunke.home.model.db.table.InteractionMaterialOldEntity(p17.readInt(), p17.readInt(), p17.readInt(), p17.readInt(), p17.readString(), p17.readString(), ((java.util.Date) p17.readSerializable()), ((java.util.Date) p17.readSerializable()), p17.readLong(), p17.readString(), p17.readString(), p17.readInt(), p17.readString());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.db.table.InteractionMaterialOldEntity[] newArray(int p1)
    {
        this = new com.yunke.home.model.db.table.InteractionMaterialOldEntity[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
