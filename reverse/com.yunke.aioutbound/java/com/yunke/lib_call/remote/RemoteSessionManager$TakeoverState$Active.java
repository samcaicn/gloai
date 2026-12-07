package com.yunke.lib_call.remote;
public final class RemoteSessionManager$TakeoverState$Active extends mu3 {
    public final String a;
    public final lu3 b;

    public RemoteSessionManager$TakeoverState$Active(String p1, lu3 p2)
    {
        p1.getClass();
        p2.getClass();
        this.a = p1;
        this.b = p2;
        return;
    }

    public synthetic RemoteSessionManager$TakeoverState$Active(String p1, lu3 p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = lu3.a;
        }
        this(p1, p2);
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Active)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Active) p5).a)) {
                    if (this.b == ((com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Active) p5).b) {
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
        return (this.b.hashCode() + (this.a.hashCode() * 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("Active(pcId=");
        v0_1.append(this.a);
        v0_1.append(", mode=");
        v0_1.append(this.b);
        v0_1.append(")");
        return v0_1.toString();
    }
}
