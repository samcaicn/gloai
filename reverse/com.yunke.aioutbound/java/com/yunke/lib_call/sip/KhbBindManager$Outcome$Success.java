package com.yunke.lib_call.sip;
public final class KhbBindManager$Outcome$Success extends x22 {
    public final String a;

    public KhbBindManager$Outcome$Success(String p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_call.sip.KhbBindManager$Outcome$Success)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.lib_call.sip.KhbBindManager$Outcome$Success) p4).a)) {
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
        return ee.i("Success(deviceLabel=", this.a, ")");
    }
}
