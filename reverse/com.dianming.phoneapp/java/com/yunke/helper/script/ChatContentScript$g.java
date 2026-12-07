package com.yunke.helper.script;
final class ChatContentScript$g extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int a;
    int b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.ChatContentScript d;
    int e;

    ChatContentScript$g(com.yunke.helper.script.ChatContentScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.c(this);
    }
}
