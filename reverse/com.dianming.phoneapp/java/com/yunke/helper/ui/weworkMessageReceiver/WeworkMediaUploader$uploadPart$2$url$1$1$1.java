package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMediaUploader$uploadPart$2$url$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic retrofit2.Call a;

    WeworkMediaUploader$uploadPart$2$url$1$1$1(retrofit2.Call p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Throwable) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(Throwable p1)
    {
        this.a.cancel();
        return;
    }
}
