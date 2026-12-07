package com.yunke.earphonehub;
public final class StreamSpec$Companion$CREATOR$1 implements android.os.Parcelable$Creator {

    public StreamSpec$Companion$CREATOR$1()
    {
        return;
    }

    public com.yunke.earphonehub.StreamSpec createFromParcel(android.os.Parcel p7)
    {
        p7.getClass();
        com.yunke.earphonehub.StreamSpec v6_1 = p7.readInt();
        int v1_1 = (p7.dataPosition() + p7.readInt());
        int v0_3 = new com.yunke.earphonehub.ParcelReader(p7, v6_1, v1_1);
        com.yunke.earphonehub.StreamSpec v6_0 = new com.yunke.earphonehub.StreamSpec;
        v6_0(com.yunke.earphonehub.ParcelReader.int$default(v0_3, 0, 1, 0), com.yunke.earphonehub.ParcelReader.int$default(v0_3, 0, 1, 0), v0_3.int(1));
        p7.setDataPosition(v1_1);
        return v6_0;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public com.yunke.earphonehub.StreamSpec[] newArray(int p1)
    {
        this = new com.yunke.earphonehub.StreamSpec[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
