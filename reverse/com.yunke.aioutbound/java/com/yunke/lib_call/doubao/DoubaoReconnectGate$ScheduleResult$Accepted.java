package com.yunke.lib_call.doubao;
public final class DoubaoReconnectGate$ScheduleResult$Accepted extends uk1 {
    public final int D;
    public final long E;

    public DoubaoReconnectGate$ScheduleResult$Accepted(int p1, long p2)
    {
        this.D = p1;
        this.E = p2;
        return;
    }

    public final boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.lib_call.doubao.DoubaoReconnectGate$ScheduleResult$Accepted)) {
                if (this.D == ((com.yunke.lib_call.doubao.DoubaoReconnectGate$ScheduleResult$Accepted) p6).D) {
                    if (this.E == ((com.yunke.lib_call.doubao.DoubaoReconnectGate$ScheduleResult$Accepted) p6).E) {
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
        return (Long.hashCode(this.E) + (Integer.hashCode(this.D) * 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("Accepted(attempt=");
        v0_1.append(this.D);
        v0_1.append(", delayMs=");
        v0_1.append(this.E);
        v0_1.append(")");
        return v0_1.toString();
    }
}
