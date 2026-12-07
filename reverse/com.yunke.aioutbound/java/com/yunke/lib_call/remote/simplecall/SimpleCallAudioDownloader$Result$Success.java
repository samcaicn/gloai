package com.yunke.lib_call.remote.simplecall;
public final class SimpleCallAudioDownloader$Result$Success extends r22 {
    public final java.io.File L;

    public SimpleCallAudioDownloader$Result$Success(java.io.File p1)
    {
        p1.getClass();
        this.L = p1;
        return;
    }

    public final boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_call.remote.simplecall.SimpleCallAudioDownloader$Result$Success)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.L, ((com.yunke.lib_call.remote.simplecall.SimpleCallAudioDownloader$Result$Success) p4).L)) {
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
        return this.L.hashCode();
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("Success(file=");
        v0_1.append(this.L);
        v0_1.append(")");
        return v0_1.toString();
    }
}
