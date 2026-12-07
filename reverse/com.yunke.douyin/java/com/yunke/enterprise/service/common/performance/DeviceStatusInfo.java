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
        int v0 = 0;
        if ((p4 != null) && ((this.getClass() == p4.getClass()) && ((this.screenStatus == ((com.yunke.enterprise.service.common.performance.DeviceStatusInfo) p4).screenStatus) && ((this.callStatus == ((com.yunke.enterprise.service.common.performance.DeviceStatusInfo) p4).callStatus) && ((this.networkStatus == ((com.yunke.enterprise.service.common.performance.DeviceStatusInfo) p4).networkStatus) && ((this.batteryStatus == ((com.yunke.enterprise.service.common.performance.DeviceStatusInfo) p4).batteryStatus) && (this.packageStatus == ((com.yunke.enterprise.service.common.performance.DeviceStatusInfo) p4).packageStatus))))))) {
            v0 = 1;
        }
        return v0;
    }

    public int hashCode()
    {
        return java.util.Objects.hash(new Object[] {this.screenStatus, this.callStatus, this.networkStatus, this.batteryStatus, this.packageStatus}));
    }

    public String toString()
    {
        com.yunke.enterprise.service.common.performance.DeviceStatus v2_1;
        StringBuilder vtmp8 = new StringBuilder("DeviceStatusInfo{screenStatus=").append(this.screenStatus).append(", callStatus=").append(this.callStatus).append(", networkStatus=").append(this.networkStatus).append(", batteryStatus=").append(this.batteryStatus).append("(");
        com.yunke.enterprise.service.common.performance.DeviceStatus v2_0 = this.batteryStatus;
        if (v2_0 != null) {
            v2_1 = v2_0.level;
        } else {
            v2_1 = -1;
        }
        String v1_8;
        String v0_11 = vtmp8.append(v2_1).append("), packageStatus=").append(this.packageStatus).append("(");
        String v1_7 = this.packageStatus;
        if (v1_7 != null) {
            v1_8 = v1_7.packageName;
        } else {
            v1_8 = 0;
        }
        return v0_11.append(v1_8).append(")}").toString();
    }
}
