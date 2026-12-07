package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMessageUploadManager$uploadMessages$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    synthetic Object d;
    final synthetic com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager e;
    int f;

    WeworkMessageUploadManager$uploadMessages$1(com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager.e(this.e, this);
    }
}
