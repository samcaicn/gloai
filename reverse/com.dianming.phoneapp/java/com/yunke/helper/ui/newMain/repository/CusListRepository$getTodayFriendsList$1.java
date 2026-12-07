package com.yunke.helper.ui.newMain.repository;
final class CusListRepository$getTodayFriendsList$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.ui.newMain.repository.CusListRepository b;
    int c;

    CusListRepository$getTodayFriendsList$1(com.yunke.helper.ui.newMain.repository.CusListRepository p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p7)
    {
        this.a = p7;
        this.c = (this.c | -2147483648);
        return this.b.c(0, 0, 0, 0, this);
    }
}
