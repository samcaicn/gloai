package com.yunke.repository.net.util;
public final class ResultBuilder {
    private kotlin.jvm.functions.Function0 onDataEmpty;
    private kotlin.jvm.functions.Function1 onError;
    private kotlin.jvm.functions.Function2 onFailed;
    private kotlin.jvm.functions.Function1 onSuccess;

    public ResultBuilder()
    {
        this.onSuccess = com.yunke.repository.net.util.ResultBuilder$onSuccess$1.INSTANCE;
        this.onDataEmpty = com.yunke.repository.net.util.ResultBuilder$onDataEmpty$1.INSTANCE;
        this.onFailed = com.yunke.repository.net.util.ResultBuilder$onFailed$1.INSTANCE;
        this.onError = com.yunke.repository.net.util.ResultBuilder$onError$1.INSTANCE;
        return;
    }

    public final kotlin.jvm.functions.Function0 getOnDataEmpty()
    {
        return this.onDataEmpty;
    }

    public final kotlin.jvm.functions.Function1 getOnError()
    {
        return this.onError;
    }

    public final kotlin.jvm.functions.Function2 getOnFailed()
    {
        return this.onFailed;
    }

    public final kotlin.jvm.functions.Function1 getOnSuccess()
    {
        return this.onSuccess;
    }

    public final void setOnDataEmpty(kotlin.jvm.functions.Function0 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.onDataEmpty = p2;
        return;
    }

    public final void setOnError(kotlin.jvm.functions.Function1 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.onError = p2;
        return;
    }

    public final void setOnFailed(kotlin.jvm.functions.Function2 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.onFailed = p2;
        return;
    }

    public final void setOnSuccess(kotlin.jvm.functions.Function1 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.onSuccess = p2;
        return;
    }
}
