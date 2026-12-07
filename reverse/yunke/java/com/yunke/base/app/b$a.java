package com.yunke.base.app;
public final class b$a implements j.b {

    public b$a()
    {
        return;
    }

    public boolean a(Throwable p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "throwable");
        if ((!(p1 instanceof com.android.sdk.net.core.exception.NetworkErrorException)) && (!(p1 instanceof java.net.UnknownHostException))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean b(Throwable p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "throwable");
        return (p1 instanceof com.android.sdk.net.core.exception.ServerErrorException);
    }
}
