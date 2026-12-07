package com.yunke.enterprise.service.common.performance;
public class DeviceStatusInfo {
    public final com.yunke.enterprise.service.common.performance.DeviceStatus batteryStatus;
    public final com.yunke.enterprise.service.common.performance.DeviceStatus callStatus;
    public final com.yunke.enterprise.service.common.performance.DeviceStatus networkStatus;
    public final com.yunke.enterprise.service.common.performance.DeviceStatus packageStatus;
    public final com.yunke.enterprise.service.common.performance.DeviceStatus screenStatus;

    public DeviceStatusInfo(com.yunke.enterprise.service.common.performance.DeviceStatus p1, com.yunke.enterprise.service.common.performance.DeviceStatus p2, com.yunke.enterprise.service.common.performance.DeviceStatus p3, com.yunke.enterprise.service.common.performance.DeviceStatus p4, com.yunke.enterprise.service.common.performance.DeviceStatus p5)
    {
        this.screenStatus = p1;
        this.callStatus = p2;
        this.networkStatus = p3;
        this.batteryStatus = p4;
        this.packageStatus = p5;
        return;
    }

    public boolean equals(Object p4)
    {
        if ((p4 == 0) || ((this.getClass() != p4.getClass()) || ((this.screenStatus != ((com.yunke.enterprise.service.common.performance.DeviceStatusInfo) p4).screenStatus) || ((this.callStatus != ((com.yunke.enterprise.service.common.performance.DeviceStatusInfo) p4).callStatus) || ((this.networkStatus != ((com.yunke.enterprise.service.common.performance.DeviceStatusInfo) p4).networkStatus) || ((this.batteryStatus != ((com.yunke.enterprise.service.common.performance.DeviceStatusInfo) p4).batteryStatus) || (this.packageStatus != ((com.yunke.enterprise.service.common.performance.DeviceStatusInfo) p4).packageStatus))))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public int hashCode()
    {
        return java.util.Objects.hash(new Object[] {this.screenStatus, this.callStatus, this.networkStatus, this.batteryStatus, this.packageStatus}));
    }

    public String toString()
    {
        String v2_1;
        String v0_1 = new StringBuilder("DeviceStatusInfo{screenStatus=");
        v0_1.append(this.screenStatus);
        v0_1.append(", callStatus=");
        v0_1.append(this.callStatus);
        v0_1.append(", networkStatus=");
        v0_1.append(this.networkStatus);
        v0_1.append(", batteryStatus=");
        v0_1.append(this.batteryStatus);
        v0_1.append("(");
        String v2_0 = this.batteryStatus;
        if (v2_0 != null) {
            v2_1 = v2_0.level;
        } else {
            v2_1 = -1;
        }
        String v1_7;
        v0_1.append(v2_1);
        v0_1.append("), packageStatus=");
        v0_1.append(this.packageStatus);
        v0_1.append("(");
        String v1_5 = this.packageStatus;
        if (v1_5 != null) {
            v1_7 = v1_5.packageName;
        } else {
            v1_7 = 0;
        }
        return org.bouncycastle.asn1.cmc.a.e(v1_7, ")}", v0_1);
    }
}
