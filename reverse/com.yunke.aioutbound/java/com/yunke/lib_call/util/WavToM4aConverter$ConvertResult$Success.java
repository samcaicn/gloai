package com.yunke.lib_call.util;
public final class WavToM4aConverter$ConvertResult$Success extends wz4 {
    public final String a;

    public WavToM4aConverter$ConvertResult$Success(String p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_call.util.WavToM4aConverter$ConvertResult$Success)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.lib_call.util.WavToM4aConverter$ConvertResult$Success) p4).a)) {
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
        return ee.i("Success(outputPath=", this.a, ")");
    }
}
