package com.yunke.earphonehub;
public final class ButtonEvent$Companion$CREATOR$1 implements android.os.Parcelable$Creator {

    public ButtonEvent$Companion$CREATOR$1()
    {
        return;
    }

    public com.yunke.earphonehub.ButtonEvent createFromParcel(android.os.Parcel p11)
    {
        p11.getClass();
        int v10_2 = p11.readInt();
        int v1_1 = (p11.dataPosition() + p11.readInt());
        com.yunke.earphonehub.ParcelReader v0_2 = new com.yunke.earphonehub.ParcelReader(p11, v10_2, v1_1);
        com.yunke.earphonehub.ButtonEvent v2_1 = new com.yunke.earphonehub.ButtonEvent(v0_2.int(0), v0_2.int(0), com.yunke.earphonehub.ParcelReader.long$default(v0_2, 0, 1, 0), com.yunke.earphonehub.ParcelReader.long$default(v0_2, 0, 1, 0));
        p11.setDataPosition(v1_1);
        return v2_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public com.yunke.earphonehub.ButtonEvent[] newArray(int p1)
    {
        this = new com.yunke.earphonehub.ButtonEvent[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
