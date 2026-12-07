package com.yunke.earphonehub;
public final class HubAvailability$Companion$CREATOR$1 implements android.os.Parcelable$Creator {

    public HubAvailability$Companion$CREATOR$1()
    {
        return;
    }

    public com.yunke.earphonehub.HubAvailability createFromParcel(android.os.Parcel p12)
    {
        p12.getClass();
        int v11_1 = p12.readInt();
        int v1_1 = (p12.dataPosition() + p12.readInt());
        com.yunke.earphonehub.ParcelReader v0_2 = new com.yunke.earphonehub.ParcelReader(p12, v11_1, v1_1);
        int v11_0 = com.yunke.earphonehub.CapabilityStatus.CREATOR;
        com.yunke.earphonehub.CapabilityStatus v3_1 = v11_0.createFromParcel(v0_2.getParcel());
        v3_1.getClass();
        com.yunke.earphonehub.CapabilityStatus v3_2 = ((com.yunke.earphonehub.CapabilityStatus) v3_1);
        com.yunke.earphonehub.CapabilityStatus v4_1 = v11_0.createFromParcel(v0_2.getParcel());
        v4_1.getClass();
        com.yunke.earphonehub.CapabilityStatus v4_2 = ((com.yunke.earphonehub.CapabilityStatus) v4_1);
        com.yunke.earphonehub.CapabilityStatus v5_1 = v11_0.createFromParcel(v0_2.getParcel());
        v5_1.getClass();
        com.yunke.earphonehub.CapabilityStatus v5_2 = ((com.yunke.earphonehub.CapabilityStatus) v5_1);
        com.yunke.earphonehub.CapabilityStatus v6_1 = v11_0.createFromParcel(v0_2.getParcel());
        v6_1.getClass();
        com.yunke.earphonehub.CapabilityStatus v6_2 = ((com.yunke.earphonehub.CapabilityStatus) v6_1);
        int v11_2 = v11_0.createFromParcel(v0_2.getParcel());
        v11_2.getClass();
        com.yunke.earphonehub.HubAvailability v2_1 = new com.yunke.earphonehub.HubAvailability(v3_2, v4_2, v5_2, v6_2, ((com.yunke.earphonehub.CapabilityStatus) v11_2), com.yunke.earphonehub.ParcelReader.bool$default(v0_2, 0, 1, 0), com.yunke.earphonehub.ParcelReader.bool$default(v0_2, 0, 1, 0));
        p12.setDataPosition(v1_1);
        return v2_1;
    }

    public bridge synthetic Object createFromParcel(android.os.Parcel p1)
    {
        return this.createFromParcel(p1);
    }

    public com.yunke.earphonehub.HubAvailability[] newArray(int p1)
    {
        this = new com.yunke.earphonehub.HubAvailability[p1];
        return this;
    }

    public bridge synthetic Object[] newArray(int p1)
    {
        return this.newArray(p1);
    }
}
