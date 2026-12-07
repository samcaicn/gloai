package com.yunke.lib_call.earphone;
public final class EarphoneWearGuide$Kind$WrongMaster extends g75 {
    public final String z;

    public EarphoneWearGuide$Kind$WrongMaster(String p1)
    {
        this.z = p1;
        return;
    }

    public final boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_call.earphone.EarphoneWearGuide$Kind$WrongMaster)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.z, ((com.yunke.lib_call.earphone.EarphoneWearGuide$Kind$WrongMaster) p4).z)) {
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
        int v0_1 = this.z;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public final String toString()
    {
        return ee.i("WrongMaster(master=", this.z, ")");
    }
}
