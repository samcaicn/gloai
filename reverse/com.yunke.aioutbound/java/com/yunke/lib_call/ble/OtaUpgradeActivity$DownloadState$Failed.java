package com.yunke.lib_call.ble;
public final class OtaUpgradeActivity$DownloadState$Failed extends c63 {
    public final String a;

    public OtaUpgradeActivity$DownloadState$Failed(String p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Failed)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.lib_call.ble.OtaUpgradeActivity$DownloadState$Failed) p4).a)) {
                    return 1;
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
        return this.a.hashCode();
    }

    public final String toString()
    {
        return ee.i("Failed(reason=", this.a, ")");
    }
}
