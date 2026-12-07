package com.yunke.lib_call.earphone;
public final class EarphoneWearGuide$Kind$SingleEar extends g75 {
    public final String z;

    public EarphoneWearGuide$Kind$SingleEar(String p1)
    {
        p1.getClass();
        this.z = p1;
        return;
    }

    public final boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_call.earphone.EarphoneWearGuide$Kind$SingleEar)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.z, ((com.yunke.lib_call.earphone.EarphoneWearGuide$Kind$SingleEar) p4).z)) {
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
        return this.z.hashCode();
    }

    public final String toString()
    {
        return ee.i("SingleEar(missing=", this.z, ")");
    }
}
