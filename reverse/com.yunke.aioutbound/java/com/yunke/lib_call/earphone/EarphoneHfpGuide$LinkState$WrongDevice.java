package com.yunke.lib_call.earphone;
public final class EarphoneHfpGuide$LinkState$WrongDevice extends dd1 {
    public final java.util.List a;

    public EarphoneHfpGuide$LinkState$WrongDevice(java.util.List p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_call.earphone.EarphoneHfpGuide$LinkState$WrongDevice)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.lib_call.earphone.EarphoneHfpGuide$LinkState$WrongDevice) p4).a)) {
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
        StringBuilder v0_1 = new StringBuilder("WrongDevice(names=");
        v0_1.append(this.a);
        v0_1.append(")");
        return v0_1.toString();
    }
}
