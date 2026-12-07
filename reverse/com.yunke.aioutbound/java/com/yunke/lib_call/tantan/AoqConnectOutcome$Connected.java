package com.yunke.lib_call.tantan;
public final class AoqConnectOutcome$Connected extends h75 {
    public final int y;

    public AoqConnectOutcome$Connected(int p1)
    {
        this.y = p1;
        return;
    }

    public final boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_call.tantan.AoqConnectOutcome$Connected)) {
                if (this.y == ((com.yunke.lib_call.tantan.AoqConnectOutcome$Connected) p4).y) {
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
        return Integer.hashCode(this.y);
    }

    public final String toString()
    {
        return qq0.f(this.y, "Connected(attempt=", ")");
    }
}
