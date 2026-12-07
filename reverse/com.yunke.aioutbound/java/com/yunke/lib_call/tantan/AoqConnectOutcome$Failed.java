package com.yunke.lib_call.tantan;
public final class AoqConnectOutcome$Failed extends h75 {
    public final int y;
    public final String z;

    public AoqConnectOutcome$Failed(int p1, String p2)
    {
        this.y = p1;
        this.z = p2;
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_call.tantan.AoqConnectOutcome$Failed)) {
                if (this.y == ((com.yunke.lib_call.tantan.AoqConnectOutcome$Failed) p5).y) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.z, ((com.yunke.lib_call.tantan.AoqConnectOutcome$Failed) p5).z)) {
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
        int v0_2 = (Integer.hashCode(this.y) * 31);
        int v1_1 = this.z;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("Failed(attempts=");
        v0_1.append(this.y);
        v0_1.append(", lastError=");
        v0_1.append(this.z);
        v0_1.append(")");
        return v0_1.toString();
    }
}
