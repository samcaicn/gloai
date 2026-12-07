package com.yunke.lib_call.util;
public final class WavToM4aConverter$ConvertResult$Failure extends wz4 {
    public final String a;
    public final Throwable b;

    public WavToM4aConverter$ConvertResult$Failure(String p1, Throwable p2)
    {
        p1.getClass();
        this.a = p1;
        this.b = p2;
        return;
    }

    public synthetic WavToM4aConverter$ConvertResult$Failure(String p1, Throwable p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_call.util.WavToM4aConverter$ConvertResult$Failure)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.lib_call.util.WavToM4aConverter$ConvertResult$Failure) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.lib_call.util.WavToM4aConverter$ConvertResult$Failure) p5).b)) {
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
        int v1_2;
        int v0_2 = (this.a.hashCode() * 31);
        int v1_1 = this.b;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("Failure(error=");
        v0_1.append(this.a);
        v0_1.append(", exception=");
        v0_1.append(this.b);
        v0_1.append(")");
        return v0_1.toString();
    }
}
