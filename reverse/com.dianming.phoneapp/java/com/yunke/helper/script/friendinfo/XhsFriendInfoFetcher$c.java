package com.yunke.helper.script.friendinfo;
final class XhsFriendInfoFetcher$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher e;
    int f;

    XhsFriendInfoFetcher$c(com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return com.yunke.helper.script.friendinfo.XhsFriendInfoFetcher.d(this.e, this);
    }
}
