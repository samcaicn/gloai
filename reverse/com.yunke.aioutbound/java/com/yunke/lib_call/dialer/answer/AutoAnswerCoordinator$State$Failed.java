package com.yunke.lib_call.dialer.answer;
public final class AutoAnswerCoordinator$State$Failed extends xi {
    public final String a;

    public AutoAnswerCoordinator$State$Failed(String p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_call.dialer.answer.AutoAnswerCoordinator$State$Failed)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.lib_call.dialer.answer.AutoAnswerCoordinator$State$Failed) p4).a)) {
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
        return ee.i("Failed(reason=", this.a, ")");
    }
}
