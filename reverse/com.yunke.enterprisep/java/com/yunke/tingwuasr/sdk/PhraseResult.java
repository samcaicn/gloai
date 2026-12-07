package com.yunke.tingwuasr.sdk;
public abstract class PhraseResult {

    private PhraseResult()
    {
        return;
    }

    public synthetic PhraseResult(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final kotlin.Pair errorOrNull()
    {
        kotlin.NoWhenBranchMatchedException v0_2;
        if (!(this instanceof com.yunke.tingwuasr.sdk.PhraseResult$Success)) {
            if (!(this instanceof com.yunke.tingwuasr.sdk.PhraseResult$Error)) {
                throw new kotlin.NoWhenBranchMatchedException();
            } else {
                v0_2 = kotlin.TuplesKt.to(((com.yunke.tingwuasr.sdk.PhraseResult$Error) this).getCode(), ((com.yunke.tingwuasr.sdk.PhraseResult$Error) this).getMessage());
            }
        } else {
            v0_2 = 0;
        }
        return v0_2;
    }

    public final Object fold(kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function2 p3)
    {
        kotlin.NoWhenBranchMatchedException v2_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "onSuccess");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onError");
        if (!(this instanceof com.yunke.tingwuasr.sdk.PhraseResult$Success)) {
            if (!(this instanceof com.yunke.tingwuasr.sdk.PhraseResult$Error)) {
                throw new kotlin.NoWhenBranchMatchedException();
            } else {
                v2_4 = p3.invoke(((com.yunke.tingwuasr.sdk.PhraseResult$Error) this).getCode(), ((com.yunke.tingwuasr.sdk.PhraseResult$Error) this).getMessage());
            }
        } else {
            v2_4 = p2.invoke(((com.yunke.tingwuasr.sdk.PhraseResult$Success) this).getData());
        }
        return v2_4;
    }

    public final Object getOrElse(kotlin.jvm.functions.Function0 p2)
    {
        kotlin.NoWhenBranchMatchedException v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "defaultValue");
        if (!(this instanceof com.yunke.tingwuasr.sdk.PhraseResult$Success)) {
            if (!(this instanceof com.yunke.tingwuasr.sdk.PhraseResult$Error)) {
                throw new kotlin.NoWhenBranchMatchedException();
            } else {
                v2_1 = p2.invoke();
            }
        } else {
            v2_1 = ((com.yunke.tingwuasr.sdk.PhraseResult$Success) this).getData();
        }
        return v2_1;
    }

    public final Object getOrNull()
    {
        kotlin.NoWhenBranchMatchedException v0_1;
        if (!(this instanceof com.yunke.tingwuasr.sdk.PhraseResult$Success)) {
            if (!(this instanceof com.yunke.tingwuasr.sdk.PhraseResult$Error)) {
                throw new kotlin.NoWhenBranchMatchedException();
            } else {
                v0_1 = 0;
            }
        } else {
            v0_1 = ((com.yunke.tingwuasr.sdk.PhraseResult$Success) this).getData();
        }
        return v0_1;
    }

    public final Object getOrThrow()
    {
        if (!(this instanceof com.yunke.tingwuasr.sdk.PhraseResult$Success)) {
            if (!(this instanceof com.yunke.tingwuasr.sdk.PhraseResult$Error)) {
                throw new kotlin.NoWhenBranchMatchedException();
            } else {
                throw new com.yunke.tingwuasr.sdk.PhraseException(((com.yunke.tingwuasr.sdk.PhraseResult$Error) this).getCode(), ((com.yunke.tingwuasr.sdk.PhraseResult$Error) this).getMessage());
            }
        } else {
            return ((com.yunke.tingwuasr.sdk.PhraseResult$Success) this).getData();
        }
    }

    public final boolean isError()
    {
        return (this instanceof com.yunke.tingwuasr.sdk.PhraseResult$Error);
    }

    public final boolean isSuccess()
    {
        return (this instanceof com.yunke.tingwuasr.sdk.PhraseResult$Success);
    }
}
