package com.yunke.home.data;
public final class NewAiRepository$businessChatStream$1$1$a implements kotlinx.coroutines.flow.d {
    final synthetic kotlinx.coroutines.channels.p $$this$callbackFlow;

    public NewAiRepository$businessChatStream$1$1$a(kotlinx.coroutines.channels.p p1)
    {
        this.$$this$callbackFlow = p1;
        return;
    }

    public final Object emit(com.yunke.home.data.b p1, kotlin.coroutines.c p2)
    {
        kotlin.l v0_2 = this.$$this$callbackFlow.send(p1, p2);
        if (v0_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v0_2;
        }
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((com.yunke.home.data.b) p1), p2);
    }
}
