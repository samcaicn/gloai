package com.yunke.helper.script.whatsApp;
final class WhatsAppAddFriendScript$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript e;
    int f;

    WhatsAppAddFriendScript$a(com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return this.e.c(0, this);
    }
}
