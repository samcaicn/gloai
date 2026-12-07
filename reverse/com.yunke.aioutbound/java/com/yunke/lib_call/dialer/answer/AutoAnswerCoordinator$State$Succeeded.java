package com.yunke.lib_call.dialer.answer;
public final class AutoAnswerCoordinator$State$Succeeded extends xi {
    public final wi a;

    public AutoAnswerCoordinator$State$Succeeded(wi p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_call.dialer.answer.AutoAnswerCoordinator$State$Succeeded)) {
                if (this.a == ((com.yunke.lib_call.dialer.answer.AutoAnswerCoordinator$State$Succeeded) p4).a) {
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
        StringBuilder v0_1 = new StringBuilder("Succeeded(channel=");
        v0_1.append(this.a);
        v0_1.append(")");
        return v0_1.toString();
    }
}
