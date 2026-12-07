package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMessageUploadManager$uploadMessagesToServer$2$1$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic retrofit2.Call a;

    WeworkMessageUploadManager$uploadMessagesToServer$2$1$1$2(retrofit2.Call p1)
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
