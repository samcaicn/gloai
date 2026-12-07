package com.yunke.repository.net.util;
final class ResultBuilder$onError$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.repository.net.util.ResultBuilder$onError$1 INSTANCE;

    static ResultBuilder$onError$1()
    {
        com.yunke.repository.net.util.ResultBuilder$onError$1.INSTANCE = new com.yunke.repository.net.util.ResultBuilder$onError$1();
        return;
    }

    ResultBuilder$onError$1()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Throwable) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(Throwable p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "e");
        p2.getMessage();
        return;
    }
}
