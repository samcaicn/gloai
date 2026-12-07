package com.yunke.lib_call.remote.simplecall;
public final class SimpleCallAudioDownloader$Result$Failure extends r22 {
    public final String L;
    public final Throwable M;

    public SimpleCallAudioDownloader$Result$Failure(String p1, Throwable p2)
    {
        p1.getClass();
        this.L = p1;
        this.M = p2;
        return;
    }

    public synthetic SimpleCallAudioDownloader$Result$Failure(String p1, Throwable p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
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
            if ((p5 instanceof com.yunke.lib_call.remote.simplecall.SimpleCallAudioDownloader$Result$Failure)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.L, ((com.yunke.lib_call.remote.simplecall.SimpleCallAudioDownloader$Result$Failure) p5).L)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.M, ((com.yunke.lib_call.remote.simplecall.SimpleCallAudioDownloader$Result$Failure) p5).M)) {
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
        int v0_2 = (this.L.hashCode() * 31);
        int v1_1 = this.M;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("Failure(reason=");
        v0_1.append(this.L);
        v0_1.append(", cause=");
        v0_1.append(this.M);
        v0_1.append(")");
        return v0_1.toString();
    }
}
