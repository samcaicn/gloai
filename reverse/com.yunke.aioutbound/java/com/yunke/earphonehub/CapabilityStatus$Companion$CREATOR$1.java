package com.yunke.earphonehub;
public final class CapabilityStatus$Companion$CREATOR$1 implements android.os.Parcelable$Creator {

    public CapabilityStatus$Companion$CREATOR$1()
    {
        return;
    }

    public com.yunke.earphonehub.CapabilityStatus createFromParcel(android.os.Parcel p10)
    {
        p10.getClass();
        int v9_3 = p10.readInt();
        int v1_1 = (p10.dataPosition() + p10.readInt());
        com.yunke.earphonehub.ParcelReader v0_2 = new com.yunke.earphonehub.ParcelReader(p10, v9_3, v1_1);
        com.yunke.earphonehub.CapabilityStatus v2_1 = new com.yunke.earphonehub.CapabilityStatus(v0_2.int(2), com.yunke.earphonehub.ParcelReader.int$default(v0_2, 0, 1, 0), com.yunke.earphonehub.ParcelReader.string$default(v0_2, 0, 1, 0), com.yunke.earphonehub.ParcelReader.long$default(v0_2, 0, 1, 0));
        p10.setDataPosition(v1_1);
        return v2_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public com.yunke.earphonehub.CapabilityStatus[] newArray(int p1)
    {
        this = new com.yunke.earphonehub.CapabilityStatus[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
