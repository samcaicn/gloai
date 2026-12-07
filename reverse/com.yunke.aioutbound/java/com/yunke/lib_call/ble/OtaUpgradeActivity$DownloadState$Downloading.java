package com.yunke.lib_call.ble;
public final class OtaUpgradeActivity$DownloadState$Downloading extends c63 {
    public final int a;
    public final long b;
    public final long c;

    public OtaUpgradeActivity$DownloadState$Downloading(int p1, long p2, long p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p4;
        return;
    }

    public final boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Downloading)) {
                if (this.a == ((com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Downloading) p8).a) {
                    if (this.b == ((com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Downloading) p8).b) {
                        if (this.c == ((com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Downloading) p8).c) {
                            return 1;
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int hashCode()
    {
        return (Long.hashCode(this.c) + ee.b((Integer.hashCode(this.a) * 31), 31, this.b));
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("Downloading(percent=");
        v0_1.append(this.a);
        v0_1.append(", downloaded=");
        v0_1.append(this.b);
        v0_1.append(", total=");
        v0_1.append(this.c);
        v0_1.append(")");
        return v0_1.toString();
    }
}
