package com.yunke.helper.script;
final class ChatContentScript$q extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.ChatContentScript b;
    int c;

    ChatContentScript$q(com.yunke.helper.script.ChatContentScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.a = p3;
        this.c = (this.c | -2147483648);
        return this.b.k(0, 0, this);
    }
}
