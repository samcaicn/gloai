package com.yunke.lib_call.bridge;
public final class BridgeDialResult$Failed extends cy {
    public final String a;

    public BridgeDialResult$Failed(String p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_call.bridge.BridgeDialResult$Failed)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.lib_call.bridge.BridgeDialResult$Failed) p4).a)) {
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
        return ee.i("Failed(message=", this.a, ")");
    }
}
