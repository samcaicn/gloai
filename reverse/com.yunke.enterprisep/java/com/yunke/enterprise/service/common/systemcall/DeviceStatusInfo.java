package com.yunke.enterprise.service.common.systemcall;
public class DeviceStatusInfo {
    public static final int CALL_IDLE = 0;
    public static final int CALL_IN_CALL = 1;
    public static final int SCREEN_SCREEN_OFF = 2;
    public static final int SCREEN_SCREEN_ON_LOCKED = 1;
    public static final int SCREEN_UNLOCK_STATUS;
    public final int callStatus;
    public final int screenStatus;

    public DeviceStatusInfo(int p1, int p2)
    {
        this.screenStatus = p1;
        this.callStatus = p2;
        return;
    }

    public boolean equals(Object p4)
    {
        int v0 = 0;
        if ((p4 != 0) && ((this.getClass() == p4.getClass()) && ((this.screenStatus == ((com.yunke.enterprise.service.common.systemcall.DeviceStatusInfo) p4).screenStatus) && (this.callStatus == ((com.yunke.enterprise.service.common.systemcall.DeviceStatusInfo) p4).callStatus)))) {
            v0 = 1;
        }
        return v0;
    }

    public int hashCode()
    {
        int v0_1 = new Object[2];
        v0_1[0] = Integer.valueOf(this.screenStatus);
        v0_1[1] = Integer.valueOf(this.callStatus);
        return java.util.Objects.hash(v0_1);
    }

    public String toString()
    {
        String v0_2 = new StringBuilder("DeviceStatusInfo{screenStatus=");
        v0_2.append(this.screenStatus);
        v0_2.append(", callStatus=");
        return androidx.constraintlayout.core.motion.utils.a.o(v0_2, this.callStatus, 125);
    }
}
