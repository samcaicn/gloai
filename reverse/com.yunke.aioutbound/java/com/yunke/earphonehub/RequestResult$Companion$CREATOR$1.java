package com.yunke.earphonehub;
public final class RequestResult$Companion$CREATOR$1 implements android.os.Parcelable$Creator {

    public RequestResult$Companion$CREATOR$1()
    {
        return;
    }

    public com.yunke.earphonehub.RequestResult createFromParcel(android.os.Parcel p7)
    {
        p7.getClass();
        com.yunke.earphonehub.RequestResult v6_1 = p7.readInt();
        int v1_1 = (p7.dataPosition() + p7.readInt());
        com.yunke.earphonehub.HubAvailability v0_5 = new com.yunke.earphonehub.ParcelReader(p7, v6_1, v1_1);
        com.yunke.earphonehub.RequestResult v6_0 = new com.yunke.earphonehub.RequestResult;
        int v2_1 = v0_5.int(3);
        int v3_1 = com.yunke.earphonehub.ParcelReader.int$default(v0_5, 0, 1, 0);
        String v4_1 = com.yunke.earphonehub.ParcelReader.string$default(v0_5, 0, 1, 0);
        com.yunke.earphonehub.HubAvailability v0_1 = com.yunke.earphonehub.HubAvailability.CREATOR.createFromParcel(v0_5.getParcel());
        v0_1.getClass();
        v6_0(v2_1, v3_1, v4_1, ((com.yunke.earphonehub.HubAvailability) v0_1));
        p7.setDataPosition(v1_1);
        return v6_0;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public com.yunke.earphonehub.RequestResult[] newArray(int p1)
    {
        this = new com.yunke.earphonehub.RequestResult[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
