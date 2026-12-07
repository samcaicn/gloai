package com.yunke.lib_call.remote;
public final class RemoteSessionManager$TakeoverState$Error extends mu3 {
    public final String a;

    public RemoteSessionManager$TakeoverState$Error(String p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Error)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Error) p4).a)) {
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
        return ee.i("Error(message=", this.a, ")");
    }
}
