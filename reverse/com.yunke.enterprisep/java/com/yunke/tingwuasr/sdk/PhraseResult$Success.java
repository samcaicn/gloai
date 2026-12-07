package com.yunke.tingwuasr.sdk;
public final class PhraseResult$Success extends com.yunke.tingwuasr.sdk.PhraseResult {
    private final Object data;

    public PhraseResult$Success(Object p2)
    {
        super(0);
        super.data = p2;
        return;
    }

    public static synthetic com.yunke.tingwuasr.sdk.PhraseResult$Success copy$default(com.yunke.tingwuasr.sdk.PhraseResult$Success p0, Object p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.data;
        }
        return p0.copy(p1);
    }

    public final Object component1()
    {
        return this.data;
    }

    public final com.yunke.tingwuasr.sdk.PhraseResult$Success copy(Object p2)
    {
        return new com.yunke.tingwuasr.sdk.PhraseResult$Success(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.tingwuasr.sdk.PhraseResult$Success)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.tingwuasr.sdk.PhraseResult$Success) p4).data)) {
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

    public final Object getData()
    {
        return this.data;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.data;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return v0_1;
    }

    public String toString()
    {
        String v0_0 = this.data;
        StringBuilder v1_1 = new StringBuilder("Success(data=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
