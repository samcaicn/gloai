package com.yunke.helper.script;
final class ChatContentScript$i extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.ChatContentScript d;
    int e;

    ChatContentScript$i(com.yunke.helper.script.ChatContentScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.e(0, this);
    }
}
