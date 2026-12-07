package com.yunke.tingwuasr.sdk;
public final class TingwuConfig {
    private final String phraseId;

    public TingwuConfig()
    {
        this(0, 1, 0);
        return;
    }

    public TingwuConfig(String p1)
    {
        this.phraseId = p1;
        return;
    }

    public synthetic TingwuConfig(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.tingwuasr.sdk.TingwuConfig copy$default(com.yunke.tingwuasr.sdk.TingwuConfig p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.phraseId;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.phraseId;
    }

    public final com.yunke.tingwuasr.sdk.TingwuConfig copy(String p2)
    {
        return new com.yunke.tingwuasr.sdk.TingwuConfig(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.tingwuasr.sdk.TingwuConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phraseId, ((com.yunke.tingwuasr.sdk.TingwuConfig) p4).phraseId)) {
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

    public final String getPhraseId()
    {
        return this.phraseId;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.phraseId;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return v0_1;
    }

    public String toString()
    {
        return g.k("TingwuConfig(phraseId=", this.phraseId, ")");
    }
}
