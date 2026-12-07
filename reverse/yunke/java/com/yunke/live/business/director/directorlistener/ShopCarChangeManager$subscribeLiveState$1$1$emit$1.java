package com.yunke.live.business.director.directorlistener;
final class ShopCarChangeManager$subscribeLiveState$1$1$emit$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$1$1 this$0;

    public ShopCarChangeManager$subscribeLiveState$1$1$emit$1(com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$1$1 p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.emit(0, this);
    }
}
