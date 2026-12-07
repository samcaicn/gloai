package com.yunke.home.model.db.table;
public final class InteractionMaterialVoiceEntity$Creator implements android.os.Parcelable$Creator {

    public InteractionMaterialVoiceEntity$Creator()
    {
        return;
    }

    public final com.yunke.home.model.db.table.InteractionMaterialVoiceEntity createFromParcel(android.os.Parcel p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "parcel");
        return new com.yunke.home.model.db.table.InteractionMaterialVoiceEntity(p14.readInt(), p14.readInt(), p14.readLong(), p14.readLong(), p14.readString(), p14.readLong(), p14.readString(), ((java.util.Date) p14.readSerializable()), p14.readInt());
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public final com.yunke.home.model.db.table.InteractionMaterialVoiceEntity[] newArray(int p1)
    {
        this = new com.yunke.home.model.db.table.InteractionMaterialVoiceEntity[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
