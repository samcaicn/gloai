package com.yunke.lib_call.ble;
public final class BlePreCallHealthChecker$Result$Recovering extends cw {
    public final String a;
    public final String b;

    public BlePreCallHealthChecker$Result$Recovering(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.a = p1;
        this.b = p2;
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Recovering)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Recovering) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.lib_call.ble.BlePreCallHealthChecker$Result$Recovering) p5).b)) {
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
            return 1;
        }
    }

    public final int hashCode()
    {
        return (this.b.hashCode() + (this.a.hashCode() * 31));
    }

    public final String toString()
    {
        return s12.k("Recovering(shortReason=", this.a, ", detail=", this.b, ")");
    }
}
