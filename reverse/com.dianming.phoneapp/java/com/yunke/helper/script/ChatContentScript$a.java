package com.yunke.helper.script;
final class ChatContentScript$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int a;
    int b;
    int c;
    Object d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.ChatContentScript f;
    int g;

    ChatContentScript$a(com.yunke.helper.script.ChatContentScript p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return this.f.a(0, 0, this);
    }
}
