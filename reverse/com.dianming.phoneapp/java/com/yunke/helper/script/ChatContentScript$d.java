package com.yunke.helper.script;
final class ChatContentScript$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    int b;
    int c;
    int d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.ChatContentScript f;
    int g;

    ChatContentScript$d(com.yunke.helper.script.ChatContentScript p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return this.f.b(0, 0, this);
    }
}
