package com.yunke.lib_call.dialer.answer;
public final class AutoAnswerCoordinator$State$CountingDown extends xi {
    public final int a;
    public final int b;

    public AutoAnswerCoordinator$State$CountingDown(int p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_call.dialer.answer.AutoAnswerCoordinator$State$CountingDown)) {
                if (this.a == ((com.yunke.lib_call.dialer.answer.AutoAnswerCoordinator$State$CountingDown) p5).a) {
                    if (this.b == ((com.yunke.lib_call.dialer.answer.AutoAnswerCoordinator$State$CountingDown) p5).b) {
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
        return (Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31));
    }

    public final String toString()
    {
        return s12.i("CountingDown(remainingSec=", this.a, this.b, ", totalSec=", ")");
    }
}
