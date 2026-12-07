package com.yunke.tingwuasr.sdk;
public final class PhraseResult$Error extends com.yunke.tingwuasr.sdk.PhraseResult {
    private final String code;
    private final String message;

    public PhraseResult$Error(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(0);
        super.code = p2;
        super.message = p3;
        return;
    }

    public static synthetic com.yunke.tingwuasr.sdk.PhraseResult$Error copy$default(com.yunke.tingwuasr.sdk.PhraseResult$Error p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.code;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.message;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.code;
    }

    public final String component2()
    {
        return this.message;
    }

    public final com.yunke.tingwuasr.sdk.PhraseResult$Error copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        return new com.yunke.tingwuasr.sdk.PhraseResult$Error(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.tingwuasr.sdk.PhraseResult$Error)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.tingwuasr.sdk.PhraseResult$Error) p5).code)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.tingwuasr.sdk.PhraseResult$Error) p5).message)) {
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

    public final String getCode()
    {
        return this.code;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public int hashCode()
    {
        return (this.message.hashCode() + (this.code.hashCode() * 31));
    }

    public String toString()
    {
        return g.m("Error(code=", this.code, ", message=", this.message, ")");
    }
}
