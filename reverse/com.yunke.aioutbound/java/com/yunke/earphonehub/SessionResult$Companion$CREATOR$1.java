package com.yunke.earphonehub;
public final class SessionResult$Companion$CREATOR$1 implements android.os.Parcelable$Creator {

    public SessionResult$Companion$CREATOR$1()
    {
        return;
    }

    public com.yunke.earphonehub.SessionResult createFromParcel(android.os.Parcel p10)
    {
        p10.getClass();
        int v9_2 = p10.readInt();
        int v1_1 = (p10.dataPosition() + p10.readInt());
        com.yunke.earphonehub.ParcelReader v0_2 = new com.yunke.earphonehub.ParcelReader(p10, v9_2, v1_1);
        com.yunke.earphonehub.SessionResult v2_1 = new com.yunke.earphonehub.SessionResult(v0_2.int(3), com.yunke.earphonehub.ParcelReader.int$default(v0_2, 0, 1, 0), v0_2.stringOrNull(), v0_2.stringList(), com.yunke.earphonehub.ParcelReader.int$default(v0_2, 0, 1, 0));
        p10.setDataPosition(v1_1);
        return v2_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public com.yunke.earphonehub.SessionResult[] newArray(int p1)
    {
        this = new com.yunke.earphonehub.SessionResult[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
