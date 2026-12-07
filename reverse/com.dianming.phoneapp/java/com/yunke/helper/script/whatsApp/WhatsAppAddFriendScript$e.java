package com.yunke.helper.script.whatsApp;
final class WhatsAppAddFriendScript$e extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    int d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript f;
    int g;

    WhatsAppAddFriendScript$e(com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return this.f.g(0, this);
    }
}
