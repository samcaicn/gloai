package com.yunke.base.app;
public final class b$b implements j.c {

    public b$b()
    {
        return;
    }

    public CharSequence a(Throwable p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "throwable");
        return com.android.sdk.net.NetContext.Companion.get().createMessage(p1);
    }
}
