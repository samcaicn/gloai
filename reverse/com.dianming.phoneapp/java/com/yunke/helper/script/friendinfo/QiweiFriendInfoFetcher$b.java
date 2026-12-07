package com.yunke.helper.script.friendinfo;
final class QiweiFriendInfoFetcher$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    int g;
    synthetic Object h;
    final synthetic com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher i;
    int j;

    QiweiFriendInfoFetcher$b(com.yunke.helper.script.friendinfo.QiweiFriendInfoFetcher p1, kotlin.coroutines.Continuation p2)
    {
        this.i = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.h = p2;
        this.j = (this.j | -2147483648);
        return this.i.b(0, this);
    }
}
