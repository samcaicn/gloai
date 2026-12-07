package com.yunke.earphonehub;
public final class RecordOptions$Companion$CREATOR$1 implements android.os.Parcelable$Creator {

    public RecordOptions$Companion$CREATOR$1()
    {
        return;
    }

    public com.yunke.earphonehub.RecordOptions createFromParcel(android.os.Parcel p6)
    {
        p6.getClass();
        com.yunke.earphonehub.RecordOptions v5_1 = p6.readInt();
        int v1_1 = (p6.dataPosition() + p6.readInt());
        com.yunke.earphonehub.RecordOptions v5_0 = new com.yunke.earphonehub.RecordOptions;
        v5_0(com.yunke.earphonehub.ParcelReader.int$default(new com.yunke.earphonehub.ParcelReader(p6, v5_1, v1_1), 0, 1, 0));
        p6.setDataPosition(v1_1);
        return v5_0;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public com.yunke.earphonehub.RecordOptions[] newArray(int p1)
    {
        this = new com.yunke.earphonehub.RecordOptions[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
